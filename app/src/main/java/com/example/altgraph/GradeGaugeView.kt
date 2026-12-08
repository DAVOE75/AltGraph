package com.example.altgraph

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.view.View
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/** Clinómetro: velocímetro de pendiente (-20 % a +20 %) con la aguja en tiempo real y hasta tres campos debajo. */
class GradeGaugeView(context: Context) : View(context) {

    class Slot(val key: String, val label: String, val value: String, val unit: String)

    private var grade = 0.0
    private var slots: List<Slot> = emptyList()
    private var textScale = 1f
    private var style = STYLE_ARC
    private var showDial = true
    private var showValue = true
    private var scaleMode = SCALE_FULL
    private var allNumbers = true
    private var avgGrade = Double.NaN
    private var maxGrade = Double.NaN
    private var minGrade = Double.NaN
    private var underMode = UNDER_MINMAX
    private var history: List<Float> = emptyList()
    private var customMin = -20.0
    private var customMax = 20.0
    private val scaleMin get() = when (scaleMode) { SCALE_POSITIVE -> 0.0; SCALE_MIXED -> -10.0; SCALE_CUSTOM -> customMin; else -> -20.0 }
    private val scaleMax get() = when (scaleMode) { SCALE_POSITIVE -> 30.0; SCALE_MIXED -> 25.0; SCALE_CUSTOM -> customMax; else -> 20.0 }

    private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.BUTT }
    private val tickPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Color.WHITE; strokeCap = Paint.Cap.ROUND }
    private val needlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL; color = Color.WHITE }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#55FFFFFF"); strokeWidth = 2f }
    private val oval = RectF()
    private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val brandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val outlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeJoin = Paint.Join.ROUND }

    // Aguja blanca con un borde fino del color de la pendiente actual (outline = null: sin borde)
    private fun drawNeedleOutlined(canvas: Canvas, outline: Int? = ringColor(grade.coerceIn(scaleMin, scaleMax))) {
        canvas.drawPath(needle, needlePaint)
        if (outline != null) {
            outlinePaint.color = outline
            outlinePaint.strokeWidth = maxOf(1.5f, height * 0.006f)
            canvas.drawPath(needle, outlinePaint)
        }
    }
    private val needle = Path()

    // Doble arco: dato del arco interior (configurable) y su escala/colores
    private var dualKind = DUAL_AVG
    private var dualValue = Double.NaN
    private var dualNeedles = false
    private var dualImperial = false
    private var dualMaxHr = 185
    private var dualFtp = 250

    private var glowWhole = false
    // Modo puerto: color de categoría, insignia, destello de entrada y aviso de cima
    private var climb: ClimbVisual? = null
    fun setClimb(c: ClimbVisual?) { climb = c }
    private val climbOn: Boolean get() = (climb?.progress ?: -1f) >= 0f
    // Escalas: 0 = ninguna, 1 = solo marcas, 2 = marcas y números (centro/inclinómetro y arcos secundarios por separado)
    private var scaleMainMode = 2
    private var scaleSideMode = 2

    fun setScales(main: Boolean, side: Boolean) { scaleMainMode = if (main) 2 else 0; scaleSideMode = if (side) 2 else 0 }

    // Paso de las marcas menores y mayores de cada dato
    private fun tickSteps(kind: Int): Pair<Double, Double> = when (kind) {
        DUAL_SPEED -> 5.0 to 10.0
        DUAL_POWER -> (dualFtp * 0.1).coerceAtLeast(1.0) to (dualFtp * 0.5).coerceAtLeast(1.0)
        DUAL_HR -> 5.0 to 10.0
        DUAL_CADENCE -> 10.0 to 20.0
        else -> 1.0 to 5.0
    }
    private var glowPeak = 153f
    private var glowDepth = 0.4f

    // Intensidad (0-100 %) y radio (0-100 % del radio del arco; 100 llena el círculo hasta el centro) del destello
    fun setGlow(intensityPct: Int, radiusPct: Int) {
        glowPeak = 255f * intensityPct.coerceIn(0, 100) / 100f
        glowDepth = radiusPct.coerceIn(0, 100) / 100f
    }
    private var sideLeftKind = -1
    private var sideRightKind = -1
    private var sideLeftValue = Double.NaN
    private var sideRightValue = Double.NaN

    // Arcos laterales del círculo casi cerrado: dato (DUAL_*) o -1 para ninguno
    fun setSides(leftKind: Int, leftValue: Double, rightKind: Int, rightValue: Double) {
        sideLeftKind = leftKind; sideLeftValue = leftValue; sideRightKind = rightKind; sideRightValue = rightValue
    }

    fun setDual(kind: Int, value: Double, needles: Boolean, imperial: Boolean, maxHr: Int, ftp: Int, wholeGlow: Boolean = false) {
        glowWhole = wholeGlow
        dualKind = kind; dualValue = value; dualNeedles = needles
        dualImperial = imperial; dualMaxHr = maxHr; dualFtp = ftp
    }

    // Rango de la escala del arco interior según el dato elegido
    private fun dualMin(kind: Int = dualKind): Double = when (kind) { DUAL_HR -> dualMaxHr * 0.5; DUAL_AVG -> scaleMin; else -> 0.0 }
    private fun dualMax(kind: Int = dualKind): Double = when (kind) {
        DUAL_SPEED -> if (dualImperial) 50.0 else 80.0
        DUAL_POWER -> dualFtp * 1.8
        DUAL_HR -> dualMaxHr.toDouble()
        DUAL_CADENCE -> 120.0
        else -> scaleMax
    }

    // Zonas: pulso en 5 (% de la FC máxima) y potencia en 7 (% del FTP, modelo Coggan); 0 si el dato no tiene zonas
    private fun dualZoneBounds(kind: Int = dualKind): DoubleArray = when (kind) {
        DUAL_HR -> doubleArrayOf(0.6, 0.7, 0.8, 0.9).map { it * dualMaxHr }.toDoubleArray()
        DUAL_POWER -> doubleArrayOf(0.55, 0.75, 0.90, 1.05, 1.20, 1.50).map { it * dualFtp }.toDoubleArray()
        else -> DoubleArray(0)
    }

    private fun dualZone(v: Double, kind: Int = dualKind): Int {
        val b = dualZoneBounds(kind)
        if (b.isEmpty()) return 0
        return b.count { v >= it } + 1
    }

    private val hrZoneColors = intArrayOf(Color.parseColor("#3B82F6"), Color.parseColor("#22C55E"), Color.parseColor("#FACC15"), Color.parseColor("#F97316"), Color.parseColor("#EF4444"))
    // Potencia: degradado azul → violeta → magenta → rojo, una tonalidad por zona
    private val powerZoneColors = intArrayOf(Color.parseColor("#2F5BFF"), Color.parseColor("#5B3BFF"), Color.parseColor("#8B34F5"), Color.parseColor("#B52FE0"), Color.parseColor("#E02DB8"), Color.parseColor("#F2305F"), Color.parseColor("#FF2A2A"))

    // Color del arco interior en el valor v: pendiente = esquema; velocidad = blanco y rojo; pulso y potencia = zonas
    private fun dualColor(v: Double, kind: Int = dualKind): Int = when (kind) {
        DUAL_SPEED -> {
            // Estilo cuentarrevoluciones: azul hasta el 70 % de la escala y luego naranja que vira a rojo
            val f = v / dualMax(kind)
            if (f < 0.7) Color.parseColor("#2F7BFF")
            else {
                val t = ((f - 0.7) / 0.3).toFloat().coerceIn(0f, 1f)
                Color.rgb(255, (160 - 120 * t).toInt(), (20 + 20 * t).toInt())
            }
        }
        DUAL_POWER -> powerZoneColors[dualZone(v, kind) - 1]
        DUAL_HR -> hrZoneColors[dualZone(v, kind) - 1]
        DUAL_CADENCE -> Color.parseColor(if (v < 60) "#3B82F6" else if (v <= 100) "#22C55E" else "#F97316")
        else -> ringColor(v)
    }

    private fun dualUnit(kind: Int = dualKind): String = when (kind) {
        DUAL_SPEED -> if (dualImperial) "mph" else "km/h"
        DUAL_POWER -> "W"; DUAL_HR -> "bpm"; DUAL_CADENCE -> "rpm"; else -> "%"
    }

    fun update(newGrade: Double, newSlots: List<Slot>, scale: Float, newStyle: Int, dial: Boolean, centerValue: Boolean, newScaleMode: Int, from: Int = -20, to: Int = 20, numbers: Boolean = true, avg: Double = Double.NaN, recent: List<Float> = emptyList(), maxG: Double = Double.NaN,     minG: Double = Double.NaN, under: Int = UNDER_MINMAX) {
            underMode = under
        minGrade = minG
        history = recent
        maxGrade = maxG
        avgGrade = avg
        allNumbers = numbers
        // En un puerto la escala pasa sola a la de subida (0 a 30 %)
        scaleMode = if (climbOn) SCALE_POSITIVE else newScaleMode.coerceIn(0, 3)
        customMin = from.toDouble()
        customMax = maxOf(to, from + 5).toDouble()
        grade = newGrade
        slots = newSlots
        textScale = scale
        style = newStyle.coerceIn(0, STYLE_COUNT - 1)
        showDial = dial
        showValue = centerValue
        val ap = AppPreferences.getInstance(context)
        wordKey = ap.fontFamilyKey
        FontHelper.applyFontToPaint(textPaint, ap.numberFontKey.ifBlank { ap.fontFamilyKey }, Typeface.BOLD)
        invalidate()
    }

    // Las cifras y unidades usan el tipo de letra de números; las palabras (etiquetas, zonas) el del texto
    private var wordKey = "sans-serif-condensed"
    private inline fun <T> withWordFont(block: () -> T): T {
        val tf = textPaint.typeface; val sx = textPaint.textScaleX; val ff = textPaint.fontFeatureSettings
        FontHelper.applyFontToPaint(textPaint, wordKey, Typeface.BOLD)
        try { return block() } finally { textPaint.typeface = tf; textPaint.textScaleX = sx; textPaint.fontFeatureSettings = ff }
    }

    private val startAngle get() = when (style) { STYLE_HALF, STYLE_DUAL -> 180.0; STYLE_RING -> 135.0; STYLE_CIRCLE -> 120.0; else -> 200.0 }
    private val sweep get() = when (style) { STYLE_HALF, STYLE_DUAL -> 180.0; STYLE_RING -> 270.0; STYLE_CIRCLE -> 300.0; else -> 140.0 }

    // Ángulo en pantalla (grados, sentido horario desde +x) de una pendiente: -20 % a un lado, +20 % al otro
    // Escala en dos tramos: hasta el punto de corte (las pendientes habituales) ocupa la mayor parte del recorrido y el resto se comprime
    private var compressOn = true
    private var kneePct = 15.0
    private var kneeShare = 0.75

    fun setCompress(on: Boolean, knee: Int, sharePct: Int) {
        compressOn = on; kneePct = knee.toDouble(); kneeShare = sharePct.coerceIn(50, 90) / 100.0
    }

    private fun compressed(): Boolean = compressOn && scaleMax > kneePct + 1.0 && scaleMin < kneePct - 1.0

    // Las bajadas ocupan un tramo fijo (10 % del recorrido); a partir del 0 hasta el punto de corte va la parte principal y el resto queda comprimido
    private fun negShare(): Double = if (compressed() && scaleMin < 0.0) 0.10 else 0.0
    private fun mainShare(): Double = minOf(kneeShare, 0.95 - negShare())

    // Posición (0..1) de una pendiente a lo largo del recorrido de la escala
    private fun frac(g: Double): Double {
        val v = g.coerceIn(scaleMin, scaleMax)
        if (!compressed()) return (v - scaleMin) / (scaleMax - scaleMin)
        val neg = negShare(); val main = mainShare()
        if (neg > 0.0 && v < 0.0) return neg * (v - scaleMin) / (0.0 - scaleMin)
        val lo = if (neg > 0.0) 0.0 else scaleMin
        return if (v <= kneePct) neg + main * (v - lo) / (kneePct - lo)
        else neg + main + (1.0 - neg - main) * (v - kneePct) / (scaleMax - kneePct)
    }

    // Pendiente que corresponde a una posición (0..1) del recorrido
    private fun gradeAt(f: Double): Double {
        if (!compressed()) return scaleMin + f * (scaleMax - scaleMin)
        val neg = negShare(); val main = mainShare()
        if (neg > 0.0 && f < neg) return scaleMin + f / neg * (0.0 - scaleMin)
        val lo = if (neg > 0.0) 0.0 else scaleMin
        return if (f <= neg + main) lo + (f - neg) / main * (kneePct - lo)
        else kneePct + (f - neg - main) / (1.0 - neg - main) * (scaleMax - kneePct)
    }
    private fun angleOf(g: Double): Double = startAngle + frac(g) * sweep

    // Escalas con tramo largo de subida: del 17 al 25 % rojo cada vez más intenso y del 25 en adelante negro
    private fun ringColor(g: Double): Int {
        if (scaleMode != SCALE_FULL && g > 25.0) return Color.parseColor("#0B0B0B")
        if (scaleMode != SCALE_FULL && g > 17.0) {
            val f = ((g - 17.0) / 8.0).toFloat().coerceIn(0f, 1f)
            return Color.rgb((211 + (110 - 211) * f).toInt(), (47 + (0 - 47) * f).toInt(), (47 + (10 - 47) * f).toInt())
        }
        return Color.parseColor(GradeColorScale.getColorHex(g))
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return
        // Sombra paralela opcional detrás de cifras y textos (ajuste del panel)
        if (AppPreferences.getInstance(context).textShadow) textPaint.setShadowLayer(h * 0.012f, h * 0.008f, h * 0.012f, Color.argb(230, 0, 0, 0)) else textPaint.clearShadowLayer()
        val hasSlots = slots.isNotEmpty()
        val gaugeH = when {
            !showDial -> 0f
            hasSlots -> h * 0.64f
            else -> h
        }
        if (showDial) drawDial(canvas, w, gaugeH, h)
        if (hasSlots) {
            val top = if (showDial) gaugeH + h * 0.04f else 0f
            if (showDial) canvas.drawLine(w * 0.04f, top, w * 0.96f, top, linePaint)
            drawSlots(canvas, w, top, h - top)
        }
        climb?.let { drawClimbOverlay(canvas, it, w, h) }
    }

    // Insignia de categoría y lo que falta de puerto en las esquinas superiores; destello de entrada y aviso de cima encima de todo
    private fun drawClimbOverlay(canvas: Canvas, cv: ClimbVisual, w: Float, h: Float) {
        val now = System.currentTimeMillis()
        if (cv.progress >= 0f) {
            val ts = h * 0.06f
            textPaint.textSize = ts
            textPaint.textAlign = Paint.Align.LEFT
            textPaint.color = cv.accent
            withWordFont { canvas.drawText("▲ " + cv.label, w * 0.03f, ts * 1.05f, textPaint) }
            if (cv.remainingText.isNotBlank()) {
                textPaint.textAlign = Paint.Align.RIGHT
                textPaint.color = Color.WHITE
                textPaint.textSize = ts * 0.8f
                canvas.drawText(cv.remainingText, w * 0.95f, ts * 1.05f, textPaint)
            }
            textPaint.textAlign = Paint.Align.CENTER
        }
        if (cv.flashUntilMs > now) {
            val a = (140f * ((cv.flashUntilMs - now).coerceAtMost(3500L) / 3500f)).toInt().coerceIn(0, 255)
            ringPaint.style = Paint.Style.FILL
            ringPaint.color = Color.argb(a, Color.red(cv.accent), Color.green(cv.accent), Color.blue(cv.accent))
            canvas.drawRect(0f, 0f, w, h, ringPaint)
            ringPaint.style = Paint.Style.STROKE
        }
        if (cv.summitUntilMs > now) {
            ringPaint.style = Paint.Style.FILL
            ringPaint.color = Color.argb(225, 13, 15, 18)
            canvas.drawRoundRect(w * 0.12f, h * 0.22f, w * 0.88f, h * 0.62f, h * 0.04f, h * 0.04f, ringPaint)
            ringPaint.style = Paint.Style.STROKE
            ringPaint.strokeWidth = h * 0.012f
            ringPaint.color = cv.accent
            canvas.drawRoundRect(w * 0.12f, h * 0.22f, w * 0.88f, h * 0.62f, h * 0.04f, h * 0.04f, ringPaint)
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.color = cv.accent
            textPaint.textSize = h * 0.2f
            withWordFont { canvas.drawText(context.getString(R.string.climb_summit_word), w / 2f, h * 0.42f, textPaint) }
            val s = cv.summitSeconds
            val time = if (s >= 3600) String.format(java.util.Locale.getDefault(), "%d:%02d:%02d", s / 3600, (s % 3600) / 60, s % 60) else String.format(java.util.Locale.getDefault(), "%02d:%02d", s / 60, s % 60)
            textPaint.color = Color.WHITE
            textPaint.textSize = h * 0.13f
            canvas.drawText(time, w / 2f, h * 0.56f, textPaint)
        }
    }

    private fun drawDial(canvas: Canvas, w: Float, gaugeH: Float, h: Float) {
        if (style == STYLE_COMPASS || style == STYLE_THERMO || style == STYLE_PROFILE || style == STYLE_BAR || style == STYLE_LEVEL) {
            drawSpecial(canvas, w, gaugeH)
            return
        }
        val pad = h * 0.02f
        val rad = Math.toRadians(startAngle)
        val lowerEnd = sin(rad).toFloat().coerceAtLeast(0f)
        val insideValue = style == STYLE_SWEEP || style == STYLE_CIRCLE || style == STYLE_DUAL || style == STYLE_ZONES || !showValue
        val sidesOn = (style == STYLE_CIRCLE || style == STYLE_RING) && (sideLeftKind >= 0 || sideRightKind >= 0)
        val below = when {
            style == STYLE_DUAL -> 0.33f
            insideValue -> lowerEnd + 0.05f
            else -> maxOf(0.34f, lowerEnd + 0.05f)
        }.let { if (sidesOn) maxOf(it, 0.98f) else it }
        // Semiancho del arco respecto al radio: un abanico de 140° no llega a los lados, 180° y 270° sí
        val halfWidth = if (sweep >= 180.0) 1f else Math.abs(cos(rad)).toFloat()
        val rByWidth = (w * 0.5f - w * 0.025f) / halfWidth
        val rOuter = min((gaugeH - pad) / (1f + below), rByWidth)
        // Con arcos laterales el círculo cede el 20 % del radio para que quepan alrededor
        val r = if (sidesOn) rOuter * 0.94f else rOuter
        val cx = w / 2f
        val cy = pad + rOuter
        if (sidesOn) drawSides(canvas, w, cx, cy, rOuter, r)
        val thick = r * when (style) { STYLE_THIN -> 0.07f; STYLE_RING -> 0.13f; STYLE_CIRCLE -> 0.15f; STYLE_DUAL -> 0.12f; else -> 0.17f }
        val mid = r - thick / 2f

        ringPaint.strokeWidth = thick
        val current = grade.coerceIn(scaleMin, scaleMax)
        val blocks = style == STYLE_BLOCKS
        val steps = if (blocks) 40 else 56
        val stepSweep = (sweep / steps).toFloat()
        val gap = if (blocks) stepSweep * 0.18f else 0f
        val span = scaleMax - scaleMin
        // Dibuja un anillo con su tramo encendido entre 0 y la pendiente g (o desde g hacia delante en el diseño sin aguja)
        fun ring(midR: Float, th: Float, g: Double) {
            oval.set(cx - midR, cy - midR, cx + midR, cy + midR)
            ringPaint.strokeWidth = th
            for (i in 0 until steps) {
                val gm = gradeAt((i + 0.5) / steps)
                val active = when (style) {
                    STYLE_SWEEP -> gm >= g
                    STYLE_ZONES -> zoneOf(gm) == zoneOf(g)
                    else -> if (g >= 0) gm in 0.0..g else gm in g..0.0
                }
                ringPaint.color = ringColor(gm)
                ringPaint.alpha = if (active) 255 else 70
                canvas.drawArc(oval, (startAngle + i * stepSweep).toFloat() + gap / 2f, stepSweep - gap + (if (blocks) 0f else 0.6f), false, ringPaint)
            }
        }
        // Capas de arco hacia el interior que se desvanecen: cada tramo brilla con el color de su zona (más fuerte donde está encendido)
        fun glowInside(edgeR: Float, th: Float, colorAt: (Int) -> Int, activeAt: (Int) -> Boolean) {
            val layers = 14
            // En un puerto el destello toma el color de la categoría y late despacio (3 pasos de 1 s)
            val cvAccent = if (climbOn) climb?.accent else null
            val pulse = if (cvAccent != null) 0.75f + 0.25f * Math.sin(2.0 * Math.PI * (System.currentTimeMillis() % 3000L) / 3000.0).toFloat() else 1f
            // Línea fina interior del color de cada tramo, translúcida
            run {
                val lr = edgeR - th * 0.06f
                oval.set(cx - lr, cy - lr, cx + lr, cy + lr)
                ringPaint.strokeWidth = maxOf(1.5f, th * 0.07f)
                for (i in 0 until steps) {
                    ringPaint.color = cvAccent ?: colorAt(i)
                    ringPaint.alpha = if (activeAt(i)) 150 else 50
                    canvas.drawArc(oval, (startAngle + i * stepSweep).toFloat(), stepSweep + 0.6f, false, ringPaint)
                }
            }
            val stepR = (glowDepth * (edgeR + th)).coerceAtMost(edgeR * 0.98f) / layers
            if (stepR <= 0f || glowPeak <= 0f) { ringPaint.alpha = 255; return }
            ringPaint.strokeWidth = stepR * 1.25f
            for (k in 0 until layers) {
                val rr = edgeR - stepR * (k + 0.5f)
                oval.set(cx - rr, cy - rr, cx + rr, cy + rr)
                val f = 1f - k / layers.toFloat()
                // Cada capa se pinta opaca en un grupo y se mezcla con una sola transparencia: sin costuras entre tramos
                canvas.saveLayerAlpha(null, (glowPeak * pulse * f * f).toInt().coerceIn(0, 255))
                for (i in 0 until steps) {
                    ringPaint.color = cvAccent ?: colorAt(i)
                    ringPaint.alpha = if (activeAt(i)) 255 else 77
                    canvas.drawArc(oval, (startAngle + i * stepSweep).toFloat(), stepSweep + 1.2f, false, ringPaint)
                }
                canvas.restore()
            }
            ringPaint.alpha = 255
        }
        if (style == STYLE_DUAL) {
            // Anillo exterior: pendiente actual (fijo); interior: dato elegido (pendiente media por defecto)
            // Destello interior sutil del arco exterior: capas de arco hacia dentro con el color de cada zona
            glowInside(r - thick, thick, { i -> if (glowWhole) ringColor(current) else ringColor(gradeAt((i + 0.5) / steps)) }) { i ->
                val gm = gradeAt((i + 0.5) / steps)
                if (current >= 0) gm in 0.0..current else gm in current..0.0
            }
            ring(mid, thick, current)
            val dMin = dualMin(); val dMax = dualMax()
            val dv = (if (dualValue.isNaN()) (if (dualKind == DUAL_AVG) 0.0 else dMin) else dualValue).coerceIn(dMin, dMax)
            val innerMid = r * 0.50f
            glowInside(innerMid - thick * 0.45f, thick * 0.9f, { i -> if (glowWhole) dualColor(dv) else dualColor(dMin + (i + 0.5) * (dMax - dMin) / steps) }) { i ->
                val vm = dMin + (i + 0.5) * (dMax - dMin) / steps
                if (dualKind == DUAL_AVG) { if (dv >= 0) vm in 0.0..dv else vm in dv..0.0 } else vm <= dv
            }
            oval.set(cx - innerMid, cy - innerMid, cx + innerMid, cy + innerMid)
            ringPaint.strokeWidth = thick * 0.9f
            for (i in 0 until steps) {
                val vm = dMin + (i + 0.5) * (dMax - dMin) / steps
                // La pendiente se enciende desde el 0; el resto de datos, desde el mínimo de su escala
                val active = if (dualKind == DUAL_AVG) { if (dv >= 0) vm in 0.0..dv else vm in dv..0.0 } else vm <= dv
                ringPaint.color = dualColor(vm)
                ringPaint.alpha = if (active) 255 else 70
                canvas.drawArc(oval, (startAngle + i * stepSweep).toFloat() + gap / 2f, stepSweep - gap + (if (blocks) 0f else 0.6f), false, ringPaint)
            }
        } else {
            glowInside(r - thick, thick, { i -> if (glowWhole) ringColor(current) else ringColor(gradeAt((i + 0.5) / steps)) }) { i ->
                val gm = gradeAt((i + 0.5) / steps)
                when (style) {
                    STYLE_SWEEP -> gm >= current
                    STYLE_ZONES -> zoneOf(gm) == zoneOf(current)
                    else -> if (current >= 0) gm in 0.0..current else gm in current..0.0
                }
            }
            ring(mid, thick, current)
        }
        ringPaint.strokeWidth = thick
        oval.set(cx - mid, cy - mid, cx + mid, cy + mid)
        // Tramo negro (25 % en adelante): se perfila para que no se pierda sobre el fondo negro
        if (scaleMax > 25.0 && scaleMode != SCALE_FULL) {
            ringPaint.color = Color.parseColor("#8A8A8A"); ringPaint.alpha = 255
            ringPaint.strokeWidth = r * 0.012f
            val oR = r - ringPaint.strokeWidth / 2f
            oval.set(cx - oR, cy - oR, cx + oR, cy + oR)
            val a0 = angleOf(25.0).toFloat()
            canvas.drawArc(oval, a0, (startAngle + sweep).toFloat() - a0, false, ringPaint)
            ringPaint.strokeWidth = thick
        }

        textPaint.textAlign = Paint.Align.CENTER
        textPaint.color = Color.WHITE
        // Marcas de 1 en 1 (finas, sin número), de 5 en 5 (número pequeño) y de 10 en 10 (más largas, número mayor)
        val outer = r - thick * 1.05f
        // Con la escala comprimida los números del tramo alto quedarían pegados: solo se dibuja uno si deja espacio al anterior y al del final
        var lastLabelDeg = -1000.0
        val endLabelDeg = angleOf(scaleMax)
        if (scaleMainMode > 0) for (t in Math.ceil(scaleMin).toInt()..Math.floor(scaleMax).toInt()) {
            val major = t % 10 == 0
            val mid5 = !major && t % 5 == 0
            val a = Math.toRadians(angleOf(t.toDouble()))
            val len = when { major -> thick * 0.60f; mid5 -> thick * 0.45f; else -> thick * 0.25f }
            tickPaint.strokeWidth = when { major -> r * 0.024f; mid5 -> r * 0.018f; else -> r * 0.01f }
            canvas.drawLine(
                cx + outer * cos(a).toFloat(), cy + outer * sin(a).toFloat(),
                cx + (outer - len) * cos(a).toFloat(), cy + (outer - len) * sin(a).toFloat(), tickPaint
            )
            if (major || mid5 || t == 0 || t.toDouble() == scaleMin || t.toDouble() == scaleMax) {
                val edge = t == 0 || t.toDouble() == scaleMin || t.toDouble() == scaleMax
                val degHere = angleOf(t.toDouble())
                val roomOk = edge || (Math.abs(degHere - lastLabelDeg) >= 14.0 && Math.abs(degHere - endLabelDeg) >= 14.0)
                if (scaleMainMode == 2 && (allNumbers || edge) && roomOk) {
                    lastLabelDeg = degHere
                    textPaint.textSize = if (major || edge) r * 0.15f else r * 0.11f
                    val lr = outer - thick * 1.1f
                    canvas.drawText(abs(t).toString(), cx + lr * cos(a).toFloat(), cy + lr * sin(a).toFloat() + textPaint.textSize * 0.35f, textPaint)
                }
            }
        }

        if (style == STYLE_DUAL) {
            // Marcas del arco interior según el dato elegido
            val dMin = dualMin(); val dMax = dualMax()
            val (minor, major) = when (dualKind) {
                DUAL_SPEED -> 5.0 to 10.0
                DUAL_POWER -> (dualFtp * 0.1).coerceAtLeast(1.0) to (dualFtp * 0.5).coerceAtLeast(1.0)
                DUAL_HR -> 5.0 to 10.0
                DUAL_CADENCE -> 10.0 to 20.0
                else -> 1.0 to 5.0
            }
            // Separadores entre zonas de pulso/potencia
            val ringMid = r * 0.50f
            tickPaint.color = Color.BLACK
            tickPaint.strokeWidth = r * 0.02f
            for (zb in dualZoneBounds()) {
                val a = Math.toRadians(startAngle + (zb - dMin) / (dMax - dMin) * sweep)
                if (zb <= dMin || zb >= dMax) continue
                canvas.drawLine(
                    cx + (ringMid - thick * 0.5f) * cos(a).toFloat(), cy + (ringMid - thick * 0.5f) * sin(a).toFloat(),
                    cx + (ringMid + thick * 0.5f) * cos(a).toFloat(), cy + (ringMid + thick * 0.5f) * sin(a).toFloat(), tickPaint
                )
            }
            tickPaint.color = Color.WHITE
            val innerEdge = r * 0.50f - thick * 0.45f
            var v = Math.ceil(dMin / minor) * minor
            while (scaleSideMode > 0 && v <= dMax + 1e-6) {
                val isMajor = Math.abs(v / major - Math.round(v / major)) < 1e-6
                val a = Math.toRadians(startAngle + (v - dMin) / (dMax - dMin) * sweep)
                val len = thick * if (isMajor) 0.55f else 0.28f
                tickPaint.strokeWidth = r * if (isMajor) 0.022f else 0.01f
                tickPaint.color = if (dualKind == DUAL_SPEED) (if (v >= dMax * 0.7) Color.parseColor("#FF5252") else Color.parseColor("#5EEAD4")) else Color.WHITE
                canvas.drawLine(
                    cx + innerEdge * cos(a).toFloat(), cy + innerEdge * sin(a).toFloat(),
                    cx + (innerEdge - len) * cos(a).toFloat(), cy + (innerEdge - len) * sin(a).toFloat(), tickPaint
                )
                v += minor
            }
            tickPaint.color = Color.WHITE
            // Valores mínimo, medio y máximo del arco interior
            textPaint.color = MUTED_TEXT
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = r * 0.08f
            val lr = innerEdge - thick * 0.55f - textPaint.textSize * 0.9f
            if (scaleSideMode == 2) for (f in doubleArrayOf(0.0, 0.5, 1.0)) {
                val a = Math.toRadians(startAngle + f * sweep)
                val value = dMin + f * (dMax - dMin)
                canvas.drawText(Math.round(value).toString(), cx + lr * cos(a).toFloat(), cy + lr * sin(a).toFloat() + textPaint.textSize * 0.35f, textPaint)
            }
            textPaint.color = Color.WHITE
        }

        val na = Math.toRadians(angleOf(grade))
        val ux = cos(na).toFloat(); val uy = sin(na).toFloat()
        val px = -uy; val py = ux
        val base = 0f
        val tip = r - thick * 0.15f
        val half = r * 0.035f
        needle.reset()
        needle.moveTo(cx + ux * tip, cy + uy * tip)
        needle.lineTo(cx + ux * base + px * half, cy + uy * base + py * half)
        needle.lineTo(cx + ux * base - px * half, cy + uy * base - py * half)
        needle.close()
        val hasNeedle = style != STYLE_SWEEP && style != STYLE_CIRCLE && style != STYLE_DUAL && style != STYLE_ZONES
        if (hasNeedle) {
            drawNeedleOutlined(canvas)
            canvas.drawCircle(cx, cy, r * 0.05f, needlePaint)
        } else if (style == STYLE_DUAL && dualNeedles) {
            // Dos agujas desde el mismo punto: la larga marca la pendiente (arco exterior) y la corta el dato del arco interior
            fun dualNeedle(angDeg: Double, length: Float, color: Int, outline: Int? = null) {
                val a = Math.toRadians(angDeg)
                val ax = cos(a).toFloat(); val ay = sin(a).toFloat()
                val hw = r * 0.03f
                needle.reset()
                needle.moveTo(cx + ax * length, cy + ay * length)
                needle.lineTo(cx - ay * hw, cy + ax * hw)
                needle.lineTo(cx + ay * hw, cy - ax * hw)
                needle.close()
                needlePaint.color = color
                drawNeedleOutlined(canvas, outline)
            }
            val dMin = dualMin(); val dMax = dualMax()
            val dv = (if (dualValue.isNaN()) dMin else dualValue).coerceIn(dMin, dMax)
            // Marca de relojería sobre el pivote: ALTGRAPH© en gris plata con semirrelieve, como una chapita de metal
            run {
                val bs = r * 0.075f
                brandPaint.textSize = bs
                brandPaint.letterSpacing = 0.18f
                brandPaint.typeface = Typeface.create(textPaint.typeface, Typeface.BOLD)
                val label = "ALTGRAPH\u00A9"
                val bx = cx
                val by = cy - r * 0.07f
                brandPaint.shader = null
                brandPaint.color = Color.argb(200, 0, 0, 0)
                canvas.drawText(label, bx + bs * 0.05f, by + bs * 0.07f, brandPaint)
                brandPaint.color = Color.argb(140, 255, 255, 255)
                canvas.drawText(label, bx - bs * 0.04f, by - bs * 0.05f, brandPaint)
                brandPaint.shader = android.graphics.LinearGradient(0f, by - bs, 0f, by, intArrayOf(Color.parseColor("#E5E9EE"), Color.parseColor("#9AA3AD"), Color.parseColor("#C9CFD6")), floatArrayOf(0f, 0.55f, 1f), android.graphics.Shader.TileMode.CLAMP)
                canvas.drawText(label, bx, by, brandPaint)
                brandPaint.shader = null
            }
            dualNeedle(startAngle + (dv - dMin) / (dMax - dMin) * sweep, r * 0.40f, dualColor(dv))
            // La aguja larga queda completamente por detrás del arco interior: se recorta todo el círculo del arco interior, así solo asoma por fuera
            canvas.save()
            val bandPath = Path().apply {
                addCircle(cx, cy, r * 0.50f + thick * 0.45f, Path.Direction.CW)
            }
            @Suppress("DEPRECATION")
            canvas.clipPath(bandPath, android.graphics.Region.Op.DIFFERENCE)
            dualNeedle(angleOf(grade), r * 0.92f, Color.WHITE, ringColor(grade.coerceIn(scaleMin, scaleMax)))
            canvas.restore()
            needlePaint.color = Color.WHITE
            canvas.drawCircle(cx, cy, r * 0.05f, needlePaint)
        } else if (style == STYLE_CIRCLE) {
            // Marcador corto sobre el anillo en la pendiente actual
            tickPaint.strokeWidth = r * 0.035f
            val ri = mid - thick * 0.75f
            val ro = mid + thick * 0.75f
            canvas.drawLine(cx + ri * ux, cy + ri * uy, cx + ro * ux, cy + ro * uy, tickPaint)
        }

        if (showValue) {
            val inside = !hasNeedle
            val gradeTxt = "%.1f".format(grade)
            textPaint.color = GradeColorScale.getTelemetryColor(grade)
            if (style == STYLE_CIRCLE) {
                // Cifra grande en el centro del círculo con el % pequeño y elevado
                drawNumberPct(canvas, gradeTxt, cx, cy + r * 0.20f, r * 0.60f * textScale, Paint.Align.CENTER)
            } else {
                val numSize = r * (if (style == STYLE_DUAL) (if (dualNeedles) 0.26f else 0.30f) else if (inside) 0.42f else 0.40f) * textScale
                val gradeBase = when {
                    style == STYLE_DUAL -> if (dualNeedles) cy + r * 0.31f else cy - r * 0.02f
                    inside -> cy - r * 0.22f
                    else -> cy + r * 0.32f
                }
                val gradeX = if (style == STYLE_DUAL && dualNeedles) cx - r * 0.52f else cx
                drawNumberPct(canvas, gradeTxt, gradeX, gradeBase, numSize, Paint.Align.CENTER)
                if (style == STYLE_DUAL) {
                    // Valor del arco interior bajo la pendiente, con el color de su zona
                    val dv = if (dualValue.isNaN()) null else dualValue
                    val txt = when {
                        dv == null -> "--"
                        dualKind == DUAL_AVG -> "%.1f%%".format(dv)
                        dualKind == DUAL_SPEED -> "%.1f".format(dv)
                        else -> Math.round(dv).toString()
                    } + (if (dualKind == DUAL_AVG) "" else " " + dualUnit())
                    textPaint.color = if (dv == null) MUTED_TEXT else dualColor(dv)
                    textPaint.textAlign = Paint.Align.CENTER
                    val zone = if (dv == null) 0 else dualZone(dv)
                    val shown = if (zone > 0) "Z$zone  $txt" else txt
                    val maxW = r * 0.95f
                    fun fit(size: Float): Float {
                        textPaint.textSize = size
                        val wd = textPaint.measureText(shown)
                        return if (wd > maxW) size * maxW / wd else size
                    }
                    if (dualNeedles) {
                        textPaint.textSize = fit(r * 0.20f)
                        canvas.drawText(shown, cx + r * 0.52f, cy + r * 0.31f, textPaint)
                    } else {
                        textPaint.textSize = fit(r * 0.15f)
                        canvas.drawText(shown, cx, gradeBase + r * 0.19f, textPaint)
                    }
                }
                textPaint.textSize = numSize
                val numW = textPaint.measureText(gradeTxt) + numSize * 0.5f
                if (style == STYLE_ZONES && underMode != UNDER_NONE) {
                    val showZone = underMode == UNDER_ZONE || underMode == UNDER_BOTH
                    val showMinMax = underMode == UNDER_MINMAX || underMode == UNDER_BOTH
                    textPaint.textAlign = Paint.Align.CENTER
                    val ly = gradeBase + r * 0.2f
                    if (showZone) {
                        // Zona de esfuerzo actual: su nombre y el rango de pendiente
                        val zone = GradeZone.fromGrade(grade)
                        textPaint.color = GradeColorScale.getTelemetryColor(grade)
                        textPaint.textSize = r * (if (showMinMax) 0.15f else 0.19f)
                        withWordFont { canvas.drawText(context.getString(zone.labelResId), cx, ly, textPaint) }
                        textPaint.color = MUTED_TEXT
                        textPaint.textSize = r * 0.12f
                        canvas.drawText(ZONE_NAMES[zoneOf(grade)] + " %", cx, ly + r * 0.15f, textPaint)
                    }
                    if (showMinMax) {
                        // Pendiente más baja y más alta de la ruta, a cada lado bajo la cifra, con el color de cada una
                        val lo = if (minGrade.isNaN()) 0.0 else minGrade
                        val hi = if (maxGrade.isNaN()) 0.0 else maxGrade
                        val off = if (showZone) 0.58f else 0.36f
                        textPaint.textSize = r * 0.17f
                        textPaint.color = GradeColorScale.getTelemetryColor(lo)
                        canvas.drawText("%.1f%%".format(lo), cx - r * off, ly, textPaint)
                        textPaint.color = GradeColorScale.getTelemetryColor(hi)
                        canvas.drawText("%.1f%%".format(hi), cx + r * off, ly, textPaint)
                        // Etiquetas pequeñas bajo cada dato
                        textPaint.color = MUTED_TEXT
                        textPaint.textSize = r * 0.11f
                        withWordFont { canvas.drawText(context.getString(R.string.gauge_min), cx - r * off, ly + r * 0.14f, textPaint) }
                        withWordFont { canvas.drawText(context.getString(R.string.gauge_max), cx + r * off, ly + r * 0.14f, textPaint) }
                    }
                }
                if (style == STYLE_TREND) drawTrend(canvas, cx + numW / 2f + r * 0.2f, gradeBase - r * 0.17f, r * 0.14f)
            }
        }
    }

    // Flecha de tendencia (sube, baja o estable) según lo que ha cambiado la pendiente en los últimos segundos
    // Dos arcos semiabiertos a los lados del círculo, cada uno con su dato y los colores de su escala
    private fun drawSides(canvas: Canvas, w: Float, cx: Float, cy: Float, rOut: Float, rc: Float) {
        val th = rOut * 0.11f
        val rs = rOut * 0.98f
        val midR = rs - th / 2f
        val edge = w * 0.02f
        val gap = w * 0.02f
        // Centro de cada arco: lo más cerca del borde de pantalla que permite, sin que sus extremos toquen el círculo
        val dxC = maxOf(cx - edge - rs, 0f)
        // El arco se estira hacia arriba (donde hay hueco) hasta donde el borde interior aún queda fuera del círculo central; por debajo queda corto para dejar sitio al texto
        val bottomDeg = 30.0
        var topDeg = bottomDeg
        var tdeg = bottomDeg
        while (tdeg <= 78.0) {
            val a = Math.toRadians(tdeg)
            val ix = (cx - dxC) - (rs - th) * cos(a).toFloat()
            val iy = cy - (rs - th) * sin(a).toFloat()
            if (Math.hypot((cx - ix).toDouble(), (cy - iy).toDouble()) >= rc + gap) topDeg = tdeg else break
            tdeg += 2.0
        }
        val spanDeg = bottomDeg + topDeg
        for (side in 0..1) {
            val kind = if (side == 0) sideLeftKind else sideRightKind
            if (kind < 0) continue
            val v = if (side == 0) sideLeftValue else sideRightValue
            val mn = dualMin(kind); val mx = dualMax(kind)
            val dv = (if (v.isNaN()) (if (kind == DUAL_AVG) 0.0 else mn) else v).coerceIn(mn, mx)
            val startA = if (side == 0) 180.0 - bottomDeg else bottomDeg
            val dir = if (side == 0) 1.0 else -1.0
            val steps = 28
            val stepDeg = spanDeg / steps
            val cxS = cx + (if (side == 0) -1f else 1f) * dxC
            // Destello interior, igual que en el resto de diseños
            run {
                val lr = rs - th * 1.06f
                oval.set(cxS - lr, cy - lr, cxS + lr, cy + lr)
                ringPaint.strokeWidth = maxOf(1.5f, th * 0.07f)
                for (i in 0 until steps) {
                    val vm = mn + (i + 0.5) * (mx - mn) / steps
                    val on = if (kind == DUAL_AVG) { if (dv >= 0) vm in 0.0..dv else vm in dv..0.0 } else vm <= dv
                    ringPaint.color = dualColor(vm, kind)
                    ringPaint.alpha = if (on) 150 else 50
                    val g0 = startA + dir * i * stepDeg
                    canvas.drawArc(oval, (if (dir > 0) g0 else g0 - stepDeg).toFloat(), (stepDeg + 0.6).toFloat(), false, ringPaint)
                }
            }
            val gLayers = 14
            val gStep = (glowDepth * rs).coerceAtMost((rs - th) * 0.98f) / gLayers
            if (gStep > 0f && glowPeak > 0f) {
                ringPaint.strokeWidth = gStep * 1.25f
                for (kk in 0 until gLayers) {
                    val rr = rs - th - gStep * (kk + 0.5f)
                    if (rr <= 0f) break
                    oval.set(cxS - rr, cy - rr, cxS + rr, cy + rr)
                    val fa = 1f - kk / gLayers.toFloat()
                    canvas.saveLayerAlpha(null, (glowPeak * fa * fa).toInt().coerceIn(0, 255))
                    for (i in 0 until steps) {
                        val vm = mn + (i + 0.5) * (mx - mn) / steps
                        val on = if (kind == DUAL_AVG) { if (dv >= 0) vm in 0.0..dv else vm in dv..0.0 } else vm <= dv
                        ringPaint.color = if (glowWhole) dualColor(dv, kind) else dualColor(vm, kind)
                        ringPaint.alpha = if (on) 255 else 77
                        val g0 = startA + dir * i * stepDeg
                        canvas.drawArc(oval, (if (dir > 0) g0 else g0 - stepDeg).toFloat(), (stepDeg + 1.2).toFloat(), false, ringPaint)
                    }
                    canvas.restore()
                }
            }
            oval.set(cxS - midR, cy - midR, cxS + midR, cy + midR)
            ringPaint.strokeWidth = th
            for (i in 0 until steps) {
                val vm = mn + (i + 0.5) * (mx - mn) / steps
                val active = if (kind == DUAL_AVG) { if (dv >= 0) vm in 0.0..dv else vm in dv..0.0 } else vm <= dv
                ringPaint.color = dualColor(vm, kind)
                ringPaint.alpha = if (active) 255 else 70
                val a0 = startA + dir * i * stepDeg
                canvas.drawArc(oval, (if (dir > 0) a0 else a0 - stepDeg).toFloat(), (stepDeg + 0.6).toFloat(), false, ringPaint)
            }
            ringPaint.alpha = 255
            // Marcas y valores mínimo, medio y máximo del arco, según su dato
            if (scaleSideMode > 0) {
                val (minorS, majorS) = tickSteps(kind)
                val edgeR = rs - th
                var sv = Math.ceil(mn / minorS) * minorS
                while (sv <= mx + 1e-6) {
                    val isMajor = Math.abs(sv / majorS - Math.round(sv / majorS)) < 1e-6
                    val sa = Math.toRadians(startA + dir * ((sv - mn) / (mx - mn)) * spanDeg)
                    val slen = th * if (isMajor) 0.55f else 0.28f
                    tickPaint.strokeWidth = rs * if (isMajor) 0.016f else 0.008f
                    tickPaint.color = Color.argb(if (isMajor) 230 else 150, 255, 255, 255)
                    canvas.drawLine(cxS + edgeR * cos(sa).toFloat(), cy + edgeR * sin(sa).toFloat(), cxS + (edgeR - slen) * cos(sa).toFloat(), cy + (edgeR - slen) * sin(sa).toFloat(), tickPaint)
                    sv += minorS
                }
                tickPaint.color = Color.WHITE
                if (scaleSideMode == 2) {
                    textPaint.color = MUTED_TEXT
                    textPaint.textAlign = Paint.Align.CENTER
                    textPaint.textSize = rs * 0.07f
                    val nr = edgeR - th * 0.55f - textPaint.textSize * 0.9f
                    for (fr in doubleArrayOf(0.0, 0.5, 1.0)) {
                        val na2 = Math.toRadians(startA + dir * fr * spanDeg)
                        canvas.drawText(Math.round(mn + fr * (mx - mn)).toString(), cxS + nr * cos(na2).toFloat(), cy + nr * sin(na2).toFloat() + textPaint.textSize * 0.35f, textPaint)
                    }
                    textPaint.color = Color.WHITE
                }
            }
            // Aguja tipo báscula: bolita de pivote fija en el hueco entre el arco y el círculo; el palo, corto, gira hasta la flecha que toca el borde interior en el valor actual
            if (!v.isNaN()) {
                val frac = ((dv - mn) / (mx - mn)).coerceIn(0.0, 1.0)
                val ang = Math.toRadians(startA + dir * frac * spanDeg)
                val tipR = rs - th - rs * 0.01f
                val tipX = cxS + cos(ang).toFloat() * tipR
                val tipY = cy + sin(ang).toFloat() * tipR
                val pivX = cxS + (if (side == 0) -1f else 1f) * rs * 0.40f
                val pivY = cy
                // La punta sigue la dirección radial del arco (igual que el corte del relleno); el palo une el pivote con su base
                val ux = cos(ang).toFloat(); val uy = sin(ang).toFloat()
                val headL = rs * 0.12f
                val hw = rs * 0.045f
                val bx = tipX - ux * headL; val by = tipY - uy * headL
                tickPaint.color = Color.argb(150, 255, 255, 255)
                tickPaint.strokeWidth = maxOf(1.5f, rs * 0.012f)
                canvas.drawLine(pivX, pivY, bx, by, tickPaint)
                tickPaint.color = Color.WHITE
                needle.reset()
                needle.moveTo(tipX, tipY)
                needle.lineTo(bx - uy * hw, by + ux * hw)
                needle.lineTo(bx + uy * hw, by - ux * hw)
                needle.close()
                needlePaint.color = Color.WHITE
                drawNeedleOutlined(canvas, dualColor(dv, kind))
                canvas.drawCircle(pivX, pivY, rs * 0.035f, needlePaint)
            }            // Valor, unidad y zona bajo cada arco, como en el doble arco, con el color de su zona
            val zone = if (v.isNaN()) 0 else dualZone(dv, kind)
            val num = when {
                v.isNaN() -> "--"
                kind == DUAL_AVG || kind == DUAL_SPEED -> "%.1f".format(v)
                else -> Math.round(v).toString()
            }
            val unit = " " + (if (kind == DUAL_AVG) "%" else dualUnit(kind)) + (if (zone > 0) " Z$zone" else "")
            val tx = cxS + (if (side == 0) -1f else 1f) * rs * 0.82f
            // Cifra grande y unidad pequeña en la misma línea; se reduce solo si no cabe en el ancho del lateral
            var size = rOut * 0.34f
            textPaint.textSize = size
            var numW = textPaint.measureText(num)
            textPaint.textSize = size * 0.5f
            var unitW = textPaint.measureText(unit)
            val maxW = w * 0.46f
            if (numW + unitW > maxW) { val f = maxW / (numW + unitW); size *= f; numW *= f; unitW *= f }
            val total = numW + unitW
            val startX = (tx - total / 2f).coerceIn(edge, w - edge - total)
            textPaint.textAlign = Paint.Align.LEFT
            textPaint.textSize = size
            textPaint.color = if (v.isNaN()) MUTED_TEXT else dualColor(dv, kind)
            val baseY = cy + rOut * 0.97f
            canvas.drawText(num, startX, baseY, textPaint)
            textPaint.textSize = size * 0.5f
            canvas.drawText(unit, startX + numW, baseY, textPaint)
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.color = Color.WHITE
        }
    }

    private fun drawTrend(canvas: Canvas, x: Float, y: Float, s: Float) {
        val n = history.size
        val delta = if (n >= 9) history[n - 1] - history[n - 9] else 0f
        needle.reset()
        when {
            delta > 0.5f -> { needlePaint.color = Color.parseColor("#F97316"); needle.moveTo(x, y - s); needle.lineTo(x + s, y + s * 0.7f); needle.lineTo(x - s, y + s * 0.7f) }
            delta < -0.5f -> { needlePaint.color = Color.parseColor("#38BDF8"); needle.moveTo(x, y + s); needle.lineTo(x + s, y - s * 0.7f); needle.lineTo(x - s, y - s * 0.7f) }
            else -> { needlePaint.color = Color.parseColor("#9CA3AF"); needle.moveTo(x - s, y - s * 0.3f); needle.lineTo(x + s, y - s * 0.3f); needle.lineTo(x + s, y + s * 0.3f); needle.lineTo(x - s, y + s * 0.3f) }
        }
        needle.close()
        drawNeedleOutlined(canvas)
        needlePaint.color = Color.WHITE
    }

    private fun cx(w: Float) = w / 2f

    // Cifra con el "%" pequeño y elevado a la altura de la parte superior de los dígitos, como en la gráfica 3D
    private fun drawNumberPct(canvas: Canvas, text: String, x: Float, baseY: Float, size: Float, align: Paint.Align) {
        textPaint.textSize = size
        val nw = textPaint.measureText(text)
        val ps = size * 0.42f
        textPaint.textSize = ps
        val pw = textPaint.measureText("%")
        val gap = size * 0.05f
        // El signo menos queda fuera del centrado: las cifras son lo que debe estar en el eje
        textPaint.textSize = size
        val minusW = if (text.startsWith("-")) textPaint.measureText("-") else 0f
        val total = nw + gap + pw
        val startX = when (align) { Paint.Align.CENTER -> x - (nw + minusW) / 2f; Paint.Align.LEFT -> x; else -> x - total }
        textPaint.textAlign = Paint.Align.LEFT
        textPaint.textSize = size
        canvas.drawText(text, startX, baseY, textPaint)
        textPaint.textSize = ps
        canvas.drawText("%", startX + nw + gap, baseY - size * 0.72f + ps * 0.74f, textPaint)
        textPaint.textAlign = Paint.Align.CENTER
    }

    private fun valueText(canvas: Canvas, x: Float, baseY: Float, size: Float, align: Paint.Align = Paint.Align.CENTER) {
        textPaint.color = GradeColorScale.getTelemetryColor(grade)
        drawNumberPct(canvas, "%.1f".format(grade), x, baseY, size * textScale, align)
    }

    // Diseños con trazado propio: brújula, termómetro, perfil en vivo, barra horizontal y nivel de burbuja
    private fun drawSpecial(canvas: Canvas, w: Float, gaugeH: Float) {
        val pad = gaugeH * 0.05f
        val span = scaleMax - scaleMin
        val cur = grade.coerceIn(scaleMin, scaleMax)
        // Destello: el color de cada tramo o, con la opción activada, el de la pendiente actual
        fun glowColor(g: Double): Int = if (glowWhole) ringColor(cur) else ringColor(g)
        fun glowAlpha(k: Int, layers: Int, active: Boolean): Int {
            val f = 1f - k / layers.toFloat()
            return (glowPeak * f * f * (if (active) 1f else 0.3f)).toInt().coerceIn(0, 255)
        }
        when (style) {
            STYLE_COMPASS -> {
                val r = min(w * 0.5f - w * 0.025f, (gaugeH - 2 * pad) / 2f)
                val cy = gaugeH / 2f
                drawSides(canvas, w, cx(w), cy, r, r)
                val thick = r * 0.14f
                val mid = r - thick / 2f
                oval.set(cx(w) - mid, cy - mid, cx(w) + mid, cy + mid)
                ringPaint.strokeWidth = thick
                // Escala lineal sobre los 360°, con el cero arriba: las bajadas ocupan a su izquierda tanto como les toca por el rango
                val ringStart = 270.0 - frac(0.0) * 360.0
                fun angle(g: Double): Double = ringStart + frac(g) * 360.0
                val steps = 72
                run {
                    val lr = r - thick * 1.06f
                    oval.set(cx(w) - lr, cy - lr, cx(w) + lr, cy + lr)
                    ringPaint.strokeWidth = maxOf(1.5f, thick * 0.07f)
                    for (i in 0 until steps) {
                        val g = gradeAt((i + 0.5) / steps)
                        ringPaint.color = ringColor(g)
                        ringPaint.alpha = if (if (cur >= 0) g in 0.0..cur else g in cur..0.0) 150 else 50
                        canvas.drawArc(oval, (ringStart + i * 360.0 / steps).toFloat(), 360f / steps + 0.5f, false, ringPaint)
                    }
                }
                val glowLayers = 14
                val gStepC = (glowDepth * r).coerceAtMost((r - thick) * 0.98f) / glowLayers
                if (gStepC > 0f && glowPeak > 0f) {
                    ringPaint.strokeWidth = gStepC * 1.25f
                    for (k in 0 until glowLayers) {
                        val rr = r - thick - gStepC * (k + 0.5f)
                        oval.set(cx(w) - rr, cy - rr, cx(w) + rr, cy + rr)
                        val kf = 1f - k / glowLayers.toFloat()
                        canvas.saveLayerAlpha(null, (glowPeak * kf * kf).toInt().coerceIn(0, 255))
                        for (i in 0 until steps) {
                            val g = gradeAt((i + 0.5) / steps)
                            ringPaint.color = glowColor(g)
                            ringPaint.alpha = if (if (cur >= 0) g in 0.0..cur else g in cur..0.0) 255 else 77
                            canvas.drawArc(oval, (ringStart + i * 360.0 / steps).toFloat(), 360f / steps + 1.2f, false, ringPaint)
                        }
                        canvas.restore()
                    }
                }
                oval.set(cx(w) - mid, cy - mid, cx(w) + mid, cy + mid)
                ringPaint.strokeWidth = thick
                for (i in 0 until steps) {
                    val g = gradeAt((i + 0.5) / steps)
                    ringPaint.color = ringColor(g)
                    ringPaint.alpha = 120
                    canvas.drawArc(oval, (ringStart + i * 360.0 / steps).toFloat(), 360f / steps + 0.5f, false, ringPaint)
                }
                val a = Math.toRadians(angle(cur))
                val dotR = thick * 0.95f
                val px = cx(w) + mid * cos(a).toFloat()
                val py = cy + mid * sin(a).toFloat()
                needlePaint.color = Color.WHITE
                canvas.drawCircle(px, py, dotR + r * 0.015f, needlePaint)
                needlePaint.color = Color.parseColor(GradeColorScale.getColorHex(cur))
                canvas.drawCircle(px, py, dotR * 0.8f, needlePaint)
                needlePaint.color = Color.WHITE
                if (showValue) valueText(canvas, cx(w) - r * 0.05f, cy + r * 0.2f, r * 0.55f)
            }
            STYLE_THERMO -> {
                val barW = min(w * 0.16f, gaugeH * 0.2f)
                val x0 = w * 0.22f
                val top = pad
                val bottom = gaugeH - pad
                val steps = 60
                val stepH = (bottom - top) / steps
                ringPaint.style = Paint.Style.FILL
                for (k in 1..6) {
                    val e = k * barW * 0.09f * (glowDepth / 0.4f)
                    for (i in 0 until steps) {
                        val gm = gradeAt(1.0 - (i + 0.5) / steps)
                        ringPaint.color = glowColor(gm)
                        ringPaint.alpha = glowAlpha(k, 7, if (cur >= 0) gm in 0.0..cur else gm in cur..0.0)
                        canvas.drawRect(x0 - e, top + i * stepH, x0 + barW + e, top + (i + 1) * stepH + 0.6f, ringPaint)
                    }
                }
                ringPaint.style = Paint.Style.STROKE
                for (i in 0 until steps) {
                    val gm = gradeAt(1.0 - (i + 0.5) / steps)
                    val active = if (cur >= 0) gm in 0.0..cur else gm in cur..0.0
                    ringPaint.style = Paint.Style.FILL
                    ringPaint.color = ringColor(gm)
                    ringPaint.alpha = if (active) 255 else 70
                    canvas.drawRect(x0, top + i * stepH, x0 + barW, top + (i + 1) * stepH + 0.6f, ringPaint)
                    ringPaint.style = Paint.Style.STROKE
                }
                fun yOf(g: Double): Float = (top + (1.0 - frac(g)) * (bottom - top)).toFloat()
                for (t in Math.ceil(scaleMin).toInt()..Math.floor(scaleMax).toInt()) {
                    val major = t % 10 == 0
                    val mid5 = !major && t % 5 == 0
                    val len = when { major -> barW * 0.6f; mid5 -> barW * 0.4f; else -> barW * 0.22f }
                    tickPaint.strokeWidth = if (major) 3f else if (mid5) 2f else 1.2f
                    tickPaint.color = Color.WHITE
                    canvas.drawLine(x0 + barW, yOf(t.toDouble()), x0 + barW + len, yOf(t.toDouble()), tickPaint)
                    val edge = t == 0 || t.toDouble() == scaleMin || t.toDouble() == scaleMax
                    if ((major || mid5 || edge) && (allNumbers || edge)) {
                        textPaint.color = Color.WHITE
                        textPaint.textSize = gaugeH * (if (major || edge) 0.075f else 0.058f)
                        textPaint.textAlign = Paint.Align.LEFT
                        canvas.drawText(abs(t).toString(), x0 + barW + barW * 0.7f, yOf(t.toDouble()) + textPaint.textSize * 0.35f, textPaint)
                    }
                }
                // Marcador de la pendiente actual
                needlePaint.color = Color.WHITE
                val my = yOf(cur)
                needle.reset(); needle.moveTo(x0 - barW * 0.1f, my); needle.lineTo(x0 - barW * 0.55f, my - barW * 0.32f); needle.lineTo(x0 - barW * 0.55f, my + barW * 0.32f); needle.close()
                drawNeedleOutlined(canvas)
                if (showValue) valueText(canvas, w * 0.66f, gaugeH * 0.56f, gaugeH * 0.34f)
            }
            STYLE_PROFILE -> {
                val left = w * 0.04f
                val right = w * 0.96f
                val top = gaugeH * 0.30f
                val bottom = gaugeH - pad
                fun yOf(g: Double): Float = (top + (1.0 - frac(g)) * (bottom - top)).toFloat()
                val zeroY = yOf(0.0)
                linePaint.strokeWidth = 2f
                canvas.drawLine(left, zeroY, right, zeroY, linePaint)
                val n = history.size
                if (n > 1) {
                    val colW = (right - left) / (n - 1)
                    ringPaint.style = Paint.Style.FILL
                    for (k in 1..5) {
                        val e = k * (bottom - top) * 0.012f * (glowDepth / 0.4f)
                        for (i in 0 until n) {
                            val g = history[i].toDouble()
                            ringPaint.color = glowColor(g)
                            ringPaint.alpha = glowAlpha(k, 6, true) / 2
                            val y = yOf(g)
                            canvas.drawRect(left + i * colW - colW / 2f, min(y, zeroY) - e, left + i * colW + colW / 2f + 0.5f, maxOf(y, zeroY) + e, ringPaint)
                        }
                    }
                    for (i in 0 until n) {
                        val g = history[i].toDouble()
                        ringPaint.color = ringColor(g)
                        ringPaint.alpha = if (i == n - 1) 255 else 190
                        val y = yOf(g)
                        canvas.drawRect(left + i * colW - colW / 2f, min(y, zeroY), left + i * colW + colW / 2f + 0.5f, maxOf(y, zeroY), ringPaint)
                    }
                    ringPaint.style = Paint.Style.STROKE
                    val ly = yOf(cur)
                    tickPaint.color = Color.WHITE; tickPaint.strokeWidth = 3f
                    canvas.drawLine(right - colW * 3, ly, right, ly, tickPaint)
                }
                if (showValue) valueText(canvas, left, gaugeH * 0.22f, gaugeH * 0.24f, Paint.Align.LEFT)
            }
            STYLE_BAR -> {
                val left = w * 0.06f
                val right = w * 0.94f
                val barH = gaugeH * 0.16f
                val barTop = gaugeH * 0.50f
                fun xOf(g: Double): Float = (left + frac(g) * (right - left)).toFloat()
                val steps = 60
                val stepW = (right - left) / steps
                ringPaint.style = Paint.Style.FILL
                for (k in 1..6) {
                    val e = k * barH * 0.09f * (glowDepth / 0.4f)
                    for (i in 0 until steps) {
                        val gm = gradeAt((i + 0.5) / steps)
                        ringPaint.color = glowColor(gm)
                        ringPaint.alpha = glowAlpha(k, 7, if (cur >= 0) gm in 0.0..cur else gm in cur..0.0)
                        canvas.drawRect(left + i * stepW, barTop - e, left + (i + 1) * stepW + 0.6f, barTop + barH + e, ringPaint)
                    }
                }
                ringPaint.style = Paint.Style.STROKE
                for (i in 0 until steps) {
                    val gm = gradeAt((i + 0.5) / steps)
                    val active = if (cur >= 0) gm in 0.0..cur else gm in cur..0.0
                    ringPaint.style = Paint.Style.FILL
                    ringPaint.color = ringColor(gm)
                    ringPaint.alpha = if (active) 255 else 70
                    canvas.drawRect(left + i * stepW, barTop, left + (i + 1) * stepW + 0.6f, barTop + barH, ringPaint)
                    ringPaint.style = Paint.Style.STROKE
                }
                for (t in Math.ceil(scaleMin).toInt()..Math.floor(scaleMax).toInt()) {
                    val major = t % 10 == 0
                    val mid5 = !major && t % 5 == 0
                    val len = when { major -> barH * 0.6f; mid5 -> barH * 0.42f; else -> barH * 0.24f }
                    tickPaint.color = Color.WHITE
                    tickPaint.strokeWidth = if (major) 3f else if (mid5) 2f else 1.2f
                    canvas.drawLine(xOf(t.toDouble()), barTop + barH, xOf(t.toDouble()), barTop + barH + len, tickPaint)
                    val edge = t == 0 || t.toDouble() == scaleMin || t.toDouble() == scaleMax
                    if ((major || mid5 || edge) && (allNumbers || edge)) {
                        textPaint.color = Color.WHITE
                        textPaint.textSize = gaugeH * (if (major || edge) 0.085f else 0.065f)
                        textPaint.textAlign = Paint.Align.CENTER
                        canvas.drawText(abs(t).toString(), xOf(t.toDouble()), barTop + barH + barH * 0.62f + textPaint.textSize, textPaint)
                    }
                }
                // Máximo de la salida como marca fina y pendiente actual como triángulo sobre la barra
                if (!maxGrade.isNaN() && maxGrade > scaleMin) {
                    tickPaint.color = Color.WHITE; tickPaint.strokeWidth = 4f
                    canvas.drawLine(xOf(maxGrade), barTop - barH * 0.25f, xOf(maxGrade), barTop + barH * 1.25f, tickPaint)
                }
                needlePaint.color = Color.WHITE
                val mx = xOf(cur)
                needle.reset(); needle.moveTo(mx, barTop - barH * 0.05f); needle.lineTo(mx - barH * 0.45f, barTop - barH * 0.75f); needle.lineTo(mx + barH * 0.45f, barTop - barH * 0.75f); needle.close()
                drawNeedleOutlined(canvas)
                if (showValue) valueText(canvas, cx(w), gaugeH * 0.30f, gaugeH * 0.27f)
            }
            STYLE_LEVEL -> {
                val tubeW = w * 0.88f
                val tubeH = gaugeH * 0.26f
                val cy = gaugeH * 0.64f
                oval.set(cx(w) - tubeW / 2f, cy - tubeH / 2f, cx(w) + tubeW / 2f, cy + tubeH / 2f)
                ringPaint.style = Paint.Style.FILL
                ringPaint.color = Color.parseColor("#1D2B22"); ringPaint.alpha = 255
                canvas.drawRoundRect(oval, tubeH / 2f, tubeH / 2f, ringPaint)
                ringPaint.style = Paint.Style.STROKE
                ringPaint.strokeWidth = 3f; ringPaint.color = Color.parseColor("#4B5B50")
                canvas.drawRoundRect(oval, tubeH / 2f, tubeH / 2f, ringPaint)
                // Marcas centrales entre las que debe quedar la burbuja cuando la carretera es llana
                tickPaint.color = Color.parseColor("#9AA79F"); tickPaint.strokeWidth = 3f
                val bubbleR = tubeH * 0.36f
                canvas.drawLine(cx(w) - bubbleR * 1.25f, cy - tubeH / 2f, cx(w) - bubbleR * 1.25f, cy + tubeH / 2f, tickPaint)
                canvas.drawLine(cx(w) + bubbleR * 1.25f, cy - tubeH / 2f, cx(w) + bubbleR * 1.25f, cy + tubeH / 2f, tickPaint)
                val limit = maxOf(abs(scaleMin), scaleMax)
                val off = (cur / limit).coerceIn(-1.0, 1.0).toFloat() * (tubeW / 2f - tubeH / 2f - bubbleR * 0.2f)
                val bx = cx(w) + off
                glowPaint.shader = android.graphics.RadialGradient(
                    bx, cy, bubbleR * (1f + 4f * glowDepth),
                    intArrayOf(Color.argb(glowPeak.toInt().coerceIn(0, 255), Color.red(glowColor(cur)), Color.green(glowColor(cur)), Color.blue(glowColor(cur))), Color.TRANSPARENT),
                    floatArrayOf(0.35f, 1f), android.graphics.Shader.TileMode.CLAMP
                )
                canvas.drawCircle(bx, cy, bubbleR * (1f + 4f * glowDepth), glowPaint)
                needlePaint.color = Color.parseColor(GradeColorScale.getColorHex(cur))
                canvas.drawCircle(bx, cy, bubbleR, needlePaint)
                needlePaint.color = Color.argb(110, 255, 255, 255)
                canvas.drawCircle(bx - bubbleR * 0.3f, cy - bubbleR * 0.35f, bubbleR * 0.28f, needlePaint)
                needlePaint.color = Color.WHITE
                if (showValue) valueText(canvas, cx(w), gaugeH * 0.34f, gaugeH * 0.3f)
            }
        }
    }

    // Todos los campos comparten tamaño de etiqueta, valor y unidad (el menor que cabe en alguno) para que queden homogéneos
    private fun drawSlots(canvas: Canvas, w: Float, top: Float, slotH: Float) {
        val colW = w / slots.size
        val labels = slots.map { it.label.lowercase().replaceFirstChar { c -> c.uppercase() } }
        // Referencia: etiqueta con icono arriba, valor grande y unidad pequeña pegada abajo a la derecha del valor
        val maxH = slotH * 0.30f * textScale
        var labelSize = maxH
        var valueSize = slotH * 0.62f * textScale
        val unitSize0 = slotH * 0.2f * textScale
        for ((i, s) in slots.withIndex()) {
            // El renglón de la etiqueta mide (ancho del texto + 1,5 × tamaño) por el icono y el hueco
            textPaint.textSize = 1f
            labelSize = min(labelSize, colW * 0.94f / (withWordFont { textPaint.measureText(labels[i]) } + 1.5f))
            textPaint.textSize = unitSize0
            val unitW = if (s.unit.isEmpty()) 0f else textPaint.measureText(s.unit) + unitSize0 * 0.15f
            valueSize = min(valueSize, fit(s.value, valueSize, colW * 0.94f - unitW))
        }
        val unitSize = min(unitSize0, valueSize * 0.38f)
        for ((i, s) in slots.withIndex()) {
            val sx = colW * i + colW / 2f
            textPaint.color = Color.WHITE
            textPaint.textSize = labelSize
            val labelW = withWordFont { textPaint.measureText(labels[i]) }
            val iconS = labelSize * 1.25f
            val rowW = iconS + labelSize * 0.25f + labelW
            val rowX = sx - rowW / 2f
            val labelBase = top + slotH * 0.28f
            drawIcon(canvas, s.key, rowX + iconS / 2f, labelBase - labelSize * 0.35f, iconS)
            textPaint.textAlign = Paint.Align.LEFT
            withWordFont { canvas.drawText(labels[i], rowX + iconS + labelSize * 0.25f, labelBase, textPaint) }

            textPaint.textSize = unitSize
            val unitW = if (s.unit.isEmpty()) 0f else textPaint.measureText(s.unit) + unitSize * 0.15f
            textPaint.textSize = valueSize
            val valueW = textPaint.measureText(s.value)
            val startX = sx - (valueW + unitW) / 2f
            val baseY = top + slotH * 0.84f
            canvas.drawText(s.value, startX, baseY, textPaint)
            if (s.unit.isNotEmpty()) {
                textPaint.textSize = unitSize
                // El % va pequeño y elevado a la altura de los dígitos; el resto de unidades, abajo a la derecha
                val unitY = if (s.unit == "%") baseY - valueSize * 0.72f + unitSize * 0.74f else baseY + slotH * 0.12f
                canvas.drawText(s.unit, startX + valueW + unitSize * 0.15f, unitY, textPaint)
            }
        }
    }

    private val iconPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val iconPath = Path()

    // Iconos sencillos dibujados con vectores, centrados en (cx, cy) dentro de un cuadrado de lado s
    private fun drawIcon(canvas: Canvas, key: String, cx: Float, cy: Float, s: Float) {
        val h = s / 2f
        iconPaint.style = Paint.Style.FILL
        iconPath.reset()
        when (key) {
            STAT_CURRENT -> { // rampa (pendiente actual)
                iconPaint.color = Color.parseColor("#F59E0B")
                iconPath.moveTo(cx - h, cy + h * 0.8f); iconPath.lineTo(cx + h, cy + h * 0.8f); iconPath.lineTo(cx + h, cy - h * 0.6f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
            }
            STAT_AVG -> { // rampa con línea de media
                iconPaint.color = Color.parseColor("#B45309")
                iconPath.moveTo(cx - h, cy + h * 0.8f); iconPath.lineTo(cx + h, cy + h * 0.8f); iconPath.lineTo(cx + h, cy - h * 0.6f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
                iconPaint.style = Paint.Style.STROKE
                iconPaint.strokeWidth = s * 0.1f
                iconPaint.color = Color.WHITE
                canvas.drawLine(cx - h, cy + h * 0.1f, cx + h, cy + h * 0.1f, iconPaint)
            }
            STAT_MAX -> { // rampa más empinada con cima marcada
                iconPaint.color = Color.parseColor("#EF4444")
                iconPath.moveTo(cx - h, cy + h * 0.8f); iconPath.lineTo(cx + h * 0.55f, cy + h * 0.8f); iconPath.lineTo(cx + h * 0.55f, cy - h * 0.85f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
                iconPaint.color = Color.WHITE
                canvas.drawCircle(cx + h * 0.55f, cy - h * 0.85f, h * 0.2f, iconPaint)
            }
            STAT_ELEV -> { // montaña con nieve
                iconPaint.color = Color.parseColor("#8D6E63")
                iconPath.moveTo(cx - h, cy + h * 0.8f); iconPath.lineTo(cx - h * 0.25f, cy - h * 0.85f); iconPath.lineTo(cx + h * 0.5f, cy + h * 0.8f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
                iconPaint.color = Color.parseColor("#6D4C41")
                iconPath.reset()
                iconPath.moveTo(cx - h * 0.1f, cy + h * 0.8f); iconPath.lineTo(cx + h * 0.5f, cy - h * 0.25f); iconPath.lineTo(cx + h, cy + h * 0.8f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
                iconPaint.color = Color.WHITE
                iconPath.reset()
                iconPath.moveTo(cx - h * 0.25f, cy - h * 0.85f); iconPath.lineTo(cx - h * 0.55f, cy - h * 0.25f); iconPath.lineTo(cx - h * 0.1f, cy - h * 0.3f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
            }
            STAT_ASC, STAT_DESC -> { // escalones que suben o bajan
                val up = key == STAT_ASC
                iconPaint.color = Color.parseColor(if (up) "#4CAF50" else "#EF5350")
                val m = if (up) 1f else -1f
                iconPath.moveTo(cx - m * h, cy + h); iconPath.lineTo(cx - m * h, cy + h * 0.3f); iconPath.lineTo(cx - m * h * 0.35f, cy + h * 0.3f)
                iconPath.lineTo(cx - m * h * 0.35f, cy - h * 0.2f); iconPath.lineTo(cx + m * h * 0.3f, cy - h * 0.2f); iconPath.lineTo(cx + m * h * 0.3f, cy - h * 0.7f)
                iconPath.lineTo(cx + m * h, cy - h * 0.7f); iconPath.lineTo(cx + m * h, cy + h); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
            }
            STAT_HR -> { // corazón con trazo de pulso
                iconPaint.color = Color.parseColor("#E53935")
                canvas.drawCircle(cx - h * 0.45f, cy - h * 0.25f, h * 0.55f, iconPaint)
                canvas.drawCircle(cx + h * 0.45f, cy - h * 0.25f, h * 0.55f, iconPaint)
                iconPath.moveTo(cx - h * 0.98f, cy - h * 0.05f); iconPath.lineTo(cx, cy + h); iconPath.lineTo(cx + h * 0.98f, cy - h * 0.05f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
                iconPaint.style = Paint.Style.STROKE
                iconPaint.strokeWidth = s * 0.09f
                iconPaint.color = Color.WHITE
                iconPath.reset()
                iconPath.moveTo(cx - h * 0.8f, cy); iconPath.lineTo(cx - h * 0.3f, cy); iconPath.lineTo(cx - h * 0.1f, cy - h * 0.45f)
                iconPath.lineTo(cx + h * 0.15f, cy + h * 0.4f); iconPath.lineTo(cx + h * 0.35f, cy); iconPath.lineTo(cx + h * 0.8f, cy)
                canvas.drawPath(iconPath, iconPaint)
            }
            STAT_POWER -> {
                iconPaint.color = Color.parseColor("#FFC107")
                iconPath.moveTo(cx + h * 0.2f, cy - h); iconPath.lineTo(cx - h * 0.6f, cy + h * 0.15f); iconPath.lineTo(cx - h * 0.05f, cy + h * 0.15f)
                iconPath.lineTo(cx - h * 0.25f, cy + h); iconPath.lineTo(cx + h * 0.6f, cy - h * 0.2f); iconPath.lineTo(cx + h * 0.05f, cy - h * 0.2f); iconPath.close()
                canvas.drawPath(iconPath, iconPaint)
            }
            STAT_CADENCE -> { // biela con pedal dentro de la circunferencia de giro
                iconPaint.style = Paint.Style.STROKE
                iconPaint.strokeWidth = s * 0.1f
                iconPaint.color = Color.parseColor("#AB47BC")
                canvas.drawCircle(cx, cy, h * 0.85f, iconPaint)
                iconPaint.strokeWidth = s * 0.14f
                canvas.drawLine(cx, cy, cx + h * 0.6f, cy - h * 0.6f, iconPaint)
                iconPaint.style = Paint.Style.FILL
                canvas.drawCircle(cx, cy, h * 0.2f, iconPaint)
                canvas.drawCircle(cx + h * 0.6f, cy - h * 0.6f, h * 0.25f, iconPaint)
            }
            STAT_DIST -> { // trayecto entre salida y destino
                iconPaint.color = Color.parseColor("#38BDF8")
                canvas.drawCircle(cx - h * 0.7f, cy + h * 0.65f, h * 0.22f, iconPaint)
                canvas.drawCircle(cx + h * 0.65f, cy - h * 0.6f, h * 0.3f, iconPaint)
                iconPaint.style = Paint.Style.STROKE
                iconPaint.strokeWidth = s * 0.09f
                iconPath.reset()
                iconPath.moveTo(cx - h * 0.5f, cy + h * 0.5f)
                iconPath.cubicTo(cx + h * 0.2f, cy + h * 0.7f, cx - h * 0.4f, cy - h * 0.1f, cx + h * 0.45f, cy - h * 0.45f)
                canvas.drawPath(iconPath, iconPaint)
            }
            else -> { // velocidad y velocidad media: esfera con aguja (la media lleva una barra debajo)
                iconPaint.style = Paint.Style.STROKE
                iconPaint.strokeWidth = s * 0.12f
                iconPaint.color = Color.parseColor(if (key == STAT_AVG_SPEED) "#22D3EE" else "#42A5F5")
                oval.set(cx - h * 0.9f, cy - h * 0.95f, cx + h * 0.9f, cy + h * 0.85f)
                canvas.drawArc(oval, 150f, 240f, false, iconPaint)
                canvas.drawLine(cx, cy - h * 0.05f, cx + h * 0.5f, cy - h * 0.55f, iconPaint)
                if (key == STAT_AVG_SPEED) canvas.drawLine(cx - h * 0.6f, cy + h * 0.85f, cx + h * 0.6f, cy + h * 0.85f, iconPaint)
            }
        }
    }

    // Tamaño de texto reducido hasta que cabe en el ancho dado
    private fun fit(text: String, size: Float, maxW: Float): Float {
        textPaint.textSize = size
        val w = textPaint.measureText(text)
        return if (w > maxW && maxW > 0f) size * maxW / w else size
    }

    companion object {
        private val MUTED_TEXT = Color.parseColor("#9AA3AF")
        private const val RANGE = 20.0

        /** Miniatura de un diseño con una pendiente de ejemplo, para el selector de diseño. */
        fun preview(context: Context, style: Int, grade: Double, wPx: Int, hPx: Int): android.graphics.Bitmap {
            val v = GradeGaugeView(context)
            v.update(grade, emptyList(), 1f, style, true, true, SCALE_FULL, avg = grade * 0.55,
                recent = List(60) { (grade * 0.8 + 4.0 * sin(it / 5.0)).toFloat() }, maxG = grade * 1.5, minG = -grade * 0.7)
            v.measure(MeasureSpec.makeMeasureSpec(wPx, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(hPx, MeasureSpec.EXACTLY))
            v.layout(0, 0, wPx, hPx)
            val bmp = android.graphics.Bitmap.createBitmap(wPx, hPx, android.graphics.Bitmap.Config.ARGB_8888)
            v.draw(Canvas(bmp))
            return bmp
        }

        const val SCALE_FULL = 0
        const val SCALE_POSITIVE = 1
        const val SCALE_MIXED = 2
        const val SCALE_CUSTOM = 3

        const val STYLE_ARC = 0
        const val STYLE_HALF = 1
        const val STYLE_RING = 2
        const val STYLE_BLOCKS = 3
        const val STYLE_THIN = 4
        const val STYLE_SWEEP = 5
        const val STYLE_CIRCLE = 6
        const val STYLE_DUAL = 7

        // Dato del arco interior del doble arco
        const val DUAL_AVG = 0
        const val DUAL_SPEED = 1
        const val DUAL_POWER = 2
        const val DUAL_HR = 3
        const val DUAL_CADENCE = 4
        const val STYLE_COMPASS = 8
        const val STYLE_THERMO = 9
        const val STYLE_PROFILE = 10
        const val STYLE_ZONES = 11
        const val STYLE_TREND = 12
        const val STYLE_BAR = 13
        const val STYLE_LEVEL = 14
        const val STYLE_COUNT = 15

        // Dato bajo la cifra del diseño de zonas: zona, pendientes mín./máx., ambos o nada
        const val UNDER_ZONE = 0
        const val UNDER_MINMAX = 1
        const val UNDER_BOTH = 2
        const val UNDER_NONE = 3

        private val ZONE_EDGES = doubleArrayOf(-5.0, 0.0, 3.0, 5.0, 8.0, 10.0, 13.0, 17.0)
        private val ZONE_NAMES = arrayOf("< -5", "-5 / 0", "0 / 3", "3 / 5", "5 / 8", "8 / 10", "10 / 13", "13 / 17", "> 17")
        fun zoneOf(g: Double): Int = ZONE_EDGES.count { g >= it }

        const val STAT_CURRENT = "current"
        const val STAT_AVG = "avg"
        const val STAT_MAX = "max"
        const val STAT_ELEV = "elev"
        const val STAT_ASC = "asc"
        const val STAT_DESC = "desc"
        const val STAT_DIST = "dist"
        const val STAT_SPEED = "speed"
        const val STAT_AVG_SPEED = "avg_speed"
        const val STAT_POWER = "power"
        const val STAT_HR = "hr"
        const val STAT_CADENCE = "cadence"
        val STAT_KEYS = listOf(
            STAT_CURRENT, STAT_AVG, STAT_MAX, STAT_ELEV, STAT_ASC, STAT_DESC,
            STAT_DIST, STAT_SPEED, STAT_AVG_SPEED, STAT_POWER, STAT_HR, STAT_CADENCE
        )
    }
}
