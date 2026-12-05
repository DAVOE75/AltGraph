package com.example.altgraph

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import java.util.Locale
import kotlin.math.min

/** Vista «Estratega»: distancia y tiempo a la cima, pendiente media y los próximos bloques de pendiente. */
class AltimetriaView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var remainingDistance: Double = 8500.0
    private var timeToSummit: Long = 1620L
    private var avgGradeRemaining: Double = 7.2
    private var zoneColor: String = "VERDE"
    private var nextBlocks: List<Float> = listOf(3.5f, 5.0f, 7.5f, 11.2f, 12.8f, 9.0f, 6.5f, 8.2f, 10.5f, 4.0f)
    private var attackAlert: Boolean = false
    private var blockSizeMeters: Double = 100.0
    private var showBlockPercentages: Boolean = true
    private var visibleBlocksCount: Int = 5
    private var activeBlock: Int = -1
    private var activeProgress: Float = -1f
    private var pagedBlocks: Boolean = false

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        typeface = Typeface.DEFAULT_BOLD
    }

    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = MUTED
        typeface = Typeface.DEFAULT_BOLD
    }

    private val blockTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
    }

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = DIVIDER }
    private val alertStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val rect = RectF()
    private val clipPath = android.graphics.Path()
    // Reutiliza el dibujado de bandas con tema del radar
    private val bandHelper by lazy { RouteBarView(context) }

    fun updateStrategyData(
        remainingDistance: Double,
        timeToSummit: Long,
        avgGrade: Double,
        currentZoneColor: String,
        nextBlocks: List<Float>,
        attackAlert: Boolean,
        blockSizeMeters: Double,
        showBlockPct: Boolean = true,
        visibleBlocksCount: Int = 5,
        fontFamilyKey: String = "sans-serif-condensed",
        activeBlockIndex: Int = -1,
        pagedBlocks: Boolean = false,
        activeBlockProgress: Float = -1f
    ) {
        this.activeProgress = activeBlockProgress
        this.activeBlock = activeBlockIndex
        this.pagedBlocks = pagedBlocks
        this.remainingDistance = remainingDistance
        this.timeToSummit = timeToSummit
        this.avgGradeRemaining = avgGrade
        this.zoneColor = currentZoneColor
        if (nextBlocks.isNotEmpty()) {
            this.nextBlocks = nextBlocks
        }
        this.attackAlert = attackAlert
        this.blockSizeMeters = blockSizeMeters
        this.showBlockPercentages = showBlockPct
        this.visibleBlocksCount = visibleBlocksCount.coerceIn(1, 10)

        val tf = FontHelper.getTypeface(fontFamilyKey)
        textPaint.typeface = tf
        labelPaint.typeface = tf
        blockTextPaint.typeface = tf

        postInvalidate()
    }

    private fun zoneAccent(): Int = when (zoneColor) {
        "AMARILLO" -> Color.parseColor("#FACC15")
        "NARANJA" -> Color.parseColor("#FB923C")
        "ROJO" -> Color.parseColor("#EF4444")
        "VIOLETA" -> Color.parseColor("#A855F7")
        else -> Color.parseColor("#22C55E")
    }

    private fun isLight(color: Int): Boolean =
        (0.299 * Color.red(color) + 0.587 * Color.green(color) + 0.114 * Color.blue(color)) > 165

    // Texto con el tamaño pedido, reducido si no cabe en maxW
    private fun drawFitted(canvas: Canvas, text: String, paint: Paint, x: Float, baseY: Float, size: Float, maxW: Float, align: Paint.Align) {
        paint.textAlign = align
        paint.textSize = size
        val tw = paint.measureText(text)
        if (tw > maxW && maxW > 0f) paint.textSize = size * maxW / tw
        canvas.drawText(text, x, baseY, paint)
    }

    // Separa "8.5 km" / "0.62mi" en cifra y unidad para dibujar la unidad más pequeña
    private fun splitUnit(text: String): Pair<String, String> {
        val i = text.indexOfFirst { it.isLetter() }
        return if (i <= 0) text to "" else text.substring(0, i).trim() to text.substring(i).trim()
    }

    // Una cifra grande con su unidad pequeña pegada y, debajo, su etiqueta, centradas en cx
    private fun drawStat(canvas: Canvas, cx: Float, colW: Float, value: String, unit: String, label: String, valueColor: Int, valueBase: Float, valueSize: Float, labelBase: Float, labelSize: Float) {
        textPaint.color = valueColor
        textPaint.textAlign = Paint.Align.LEFT
        var vs = valueSize
        var us = valueSize * 0.45f
        textPaint.textSize = vs
        val vw = textPaint.measureText(value)
        textPaint.textSize = us
        val uw = if (unit.isEmpty()) 0f else textPaint.measureText(unit)
        val total = vw + (if (unit.isEmpty()) 0f else vs * 0.12f) + uw
        val maxW = colW * 0.9f
        if (total > maxW) { val k = maxW / total; vs *= k; us *= k }
        textPaint.textSize = vs
        val vw2 = textPaint.measureText(value)
        textPaint.textSize = us
        val uw2 = if (unit.isEmpty()) 0f else textPaint.measureText(unit)
        val gap2 = if (unit.isEmpty()) 0f else vs * 0.12f
        val startX = cx - (vw2 + gap2 + uw2) / 2f
        textPaint.textSize = vs
        canvas.drawText(value, startX, valueBase, textPaint)
        if (unit.isNotEmpty()) {
            textPaint.textSize = us
            textPaint.color = MUTED
            canvas.drawText(unit, startX + vw2 + gap2, valueBase, textPaint)
        }
        labelPaint.color = MUTED
        labelPaint.letterSpacing = 0.08f
        drawFitted(canvas, label.uppercase(), labelPaint, cx, labelBase, labelSize, colW * 0.92f, Paint.Align.CENTER)
        labelPaint.letterSpacing = 0f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0 || h <= 0) return

        canvas.drawColor(BG)
        val accent = zoneAccent()
        val pad = w * 0.045f

        // Franja superior con el color de la zona de esfuerzo
        fillPaint.color = accent
        canvas.drawRect(0f, 0f, w, h * 0.03f, fillPaint)

        // Título con punto de zona
        val titleSize = h * 0.07f
        fillPaint.color = accent
        canvas.drawCircle(pad + titleSize * 0.35f, h * 0.105f - titleSize * 0.32f, titleSize * 0.3f, fillPaint)
        labelPaint.color = accent
        labelPaint.letterSpacing = 0.14f
        drawFitted(canvas, context.getString(R.string.header_climb_strategist).uppercase(), labelPaint, pad + titleSize * 1.0f, h * 0.105f, titleSize, w - 2 * pad - titleSize, Paint.Align.LEFT)
        labelPaint.letterSpacing = 0f

        // Tres cifras: distancia, tiempo y pendiente media
        val distanceText = if (Units.imperial(context)) Units.distImperial(remainingDistance) else String.format(Locale.getDefault(), "%.1f km", remainingDistance / 1000.0)
        val (distValue, distUnit) = splitUnit(distanceText)
        val hours = timeToSummit / 3600
        val minutes = (timeToSummit % 3600) / 60
        val seconds = timeToSummit % 60
        val timeText = if (hours > 0) String.format(Locale.getDefault(), "%d:%02d:%02d", hours, minutes, seconds)
            else String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

        // Dos cifras grandes: distancia restante y tiempo a la cima
        val colW = (w - 2 * pad) / 2f
        val valueBase = h * 0.43f
        val valueSize = h * 0.30f
        val labelBase = h * 0.545f
        val labelSize = h * 0.07f
        drawStat(canvas, pad + colW * 0.5f, colW, distValue, distUnit, context.getString(R.string.label_dist_remaining), Color.WHITE, valueBase, valueSize, labelBase, labelSize)
        drawStat(canvas, pad + colW * 1.5f, colW, timeText, "", context.getString(R.string.label_time_to_summit), Color.WHITE, valueBase, valueSize, labelBase, labelSize)
        linePaint.strokeWidth = 2f
        canvas.drawLine(pad + colW, h * 0.17f, pad + colW, h * 0.55f, linePaint)

        // Bloques
        val count = min(visibleBlocksCount, nextBlocks.size)
        val totalMeters = (count * blockSizeMeters).toInt()
        val blocksTitle = if (Units.imperial(context)) {
            context.getString(R.string.label_next_blocks_value, Units.distImperial(totalMeters.toDouble(), 2), Units.distImperial(blockSizeMeters, 2))
        } else {
            context.getString(R.string.label_next_blocks, totalMeters, blockSizeMeters.toInt())
        }
        canvas.drawLine(pad, h * 0.585f, w - pad, h * 0.585f, linePaint)
        labelPaint.color = MUTED
        labelPaint.letterSpacing = 0.05f
        drawFitted(canvas, blocksTitle.uppercase(), labelPaint, w / 2f, h * 0.69f, h * 0.085f, w - 2 * pad, Paint.Align.CENTER)
        labelPaint.letterSpacing = 0f

        if (count > 0) {
            val barTop = h * 0.725f
            val barHeight = h * 0.245f
            val gap = w * 0.014f
            val blockWidth = (w - 2 * pad - gap * (count - 1)) / count
            val radius = min(blockWidth, barHeight) * 0.16f

            for (i in 0 until count) {
                val left = pad + i * (blockWidth + gap)
                rect.set(left, barTop, left + blockWidth, barTop + barHeight)
                val gradeVal = nextBlocks[i]
                val colorHex = GradeColorScale.getColorHex(gradeVal.toDouble())
                val color = Color.parseColor(colorHex)
                val theme = AppPreferences.getInstance(context).let { if (it.isEliteUnlocked) it.eliteRadarTheme else "Estándar" }
                if (theme.equals("Estándar", ignoreCase = true) || theme.equals("Standard", ignoreCase = true)) {
                    fillPaint.color = color
                    canvas.drawRoundRect(rect, radius, radius, fillPaint)
                    // Brillo suave en la mitad superior para dar relieve
                    fillPaint.color = Color.argb(34, 255, 255, 255)
                    rect.set(left, barTop, left + blockWidth, barTop + barHeight * 0.45f)
                    canvas.drawRoundRect(rect, radius, radius, fillPaint)
                } else {
                    // Tema del radar (Oasis, Crisoles, Bruma, Campo de fuerza) recortado a la forma del bloque
                    clipPath.reset()
                    clipPath.addRoundRect(rect, radius, radius, android.graphics.Path.Direction.CW)
                    canvas.save()
                    canvas.clipPath(clipPath)
                    bandHelper.drawThemedBand(canvas, left, barTop, left + blockWidth, barTop + barHeight, colorHex, theme, true)
                    canvas.restore()
                }

                // Sombreado bajo el texto: bloques ya completados (baliza móvil) y parte recorrida del bloque actual
                if (pagedBlocks && i < activeBlock) {
                    fillPaint.color = Color.argb(150, 0, 0, 0)
                    rect.set(left, barTop, left + blockWidth, barTop + barHeight)
                    canvas.drawRoundRect(rect, radius, radius, fillPaint)
                }
                if (i == activeBlock && activeProgress > 0f) {
                    canvas.save()
                    canvas.clipRect(left, barTop, left + blockWidth * activeProgress, barTop + barHeight)
                    fillPaint.color = Color.argb(150, 0, 0, 0)
                    rect.set(left, barTop, left + blockWidth, barTop + barHeight)
                    canvas.drawRoundRect(rect, radius, radius, fillPaint)
                    canvas.restore()
                }

                if (showBlockPercentages) {
                    // Siempre un decimal, sea cual sea el tamaño del bloque
                    // Cifra con el "%" pequeño y elevado, como en la gráfica 3D
                    val numText = "%.1f".format(gradeVal)
                    blockTextPaint.color = Color.WHITE
                    blockTextPaint.setShadowLayer(barHeight * 0.1f, 0f, barHeight * 0.045f, Color.argb(255, 0, 0, 0))
                    blockTextPaint.textAlign = Paint.Align.LEFT
                    // Letra más apretada (85 % de ancho); el tamaño crece hasta el 80 % de la altura y baja solo si no cabe,
                    // así se adapta al nº de bloques (1 a 10): pocos bloques = cifra grande, muchos = más pequeña
                    blockTextPaint.textScaleX = 0.85f
                    var numSize = barHeight * 0.80f
                    blockTextPaint.textSize = numSize
                    val pctGap = numSize * 0.05f
                    var nw = blockTextPaint.measureText(numText)
                    blockTextPaint.textSize = numSize * 0.42f
                    var pw = blockTextPaint.measureText("%")
                    val totalW = nw + pctGap + pw
                    if (totalW > blockWidth * 0.95f) numSize *= blockWidth * 0.95f / totalW
                    blockTextPaint.textSize = numSize
                    nw = blockTextPaint.measureText(numText)
                    val ps = numSize * 0.42f
                    blockTextPaint.textSize = ps
                    pw = blockTextPaint.measureText("%")
                    val startX = left + blockWidth / 2f - (nw + numSize * 0.05f + pw) / 2f
                    val base = barTop + barHeight / 2f + numSize * 0.36f
                    blockTextPaint.textSize = numSize
                    // Estirado un 10 % en altura sin cambiar el ancho, centrado en el bloque
                    canvas.save()
                    canvas.scale(1f, 1.10f, 0f, barTop + barHeight / 2f)
                    val pctX = startX + nw + numSize * 0.05f
                    val pctY = base - numSize * 0.72f + ps * 0.74f
                    // Borde negro finísimo: primero el contorno (sin sombra) y encima el relleno blanco con sombra
                    blockTextPaint.clearShadowLayer()
                    blockTextPaint.style = Paint.Style.STROKE
                    blockTextPaint.strokeWidth = (barHeight * 0.022f).coerceAtLeast(1f)
                    blockTextPaint.strokeJoin = Paint.Join.ROUND
                    blockTextPaint.color = Color.BLACK
                    blockTextPaint.textSize = numSize
                    canvas.drawText(numText, startX, base, blockTextPaint)
                    blockTextPaint.textSize = ps
                    canvas.drawText("%", pctX, pctY, blockTextPaint)
                    blockTextPaint.style = Paint.Style.FILL
                    blockTextPaint.color = Color.WHITE
                    blockTextPaint.setShadowLayer(barHeight * 0.1f, 0f, barHeight * 0.045f, Color.argb(255, 0, 0, 0))
                    blockTextPaint.textSize = numSize
                    canvas.drawText(numText, startX, base, blockTextPaint)
                    blockTextPaint.textSize = ps
                    canvas.drawText("%", pctX, pctY, blockTextPaint)
                    canvas.restore()
                    blockTextPaint.textAlign = Paint.Align.CENTER
                    blockTextPaint.clearShadowLayer()
                }

                // El bloque actual lleva borde blanco, por encima de todo
                if (i == activeBlock) {
                    alertStrokePaint.color = Color.WHITE
                    alertStrokePaint.strokeWidth = barHeight * 0.03f
                    val inset = alertStrokePaint.strokeWidth / 2f
                    rect.set(left + inset, barTop + inset, left + blockWidth - inset, barTop + barHeight - inset)
                    canvas.drawRoundRect(rect, radius, radius, alertStrokePaint)
                }
            }
        }

        if (attackAlert) {
            // Banda compacta en la fila del título: avisa sin tapar la distancia, el tiempo ni los bloques
            rect.set(pad * 0.5f, h * 0.045f, w - pad * 0.5f, h * 0.175f)
            fillPaint.color = Color.parseColor("#E11D2E")
            canvas.drawRoundRect(rect, h * 0.03f, h * 0.03f, fillPaint)
            alertStrokePaint.color = Color.WHITE
            alertStrokePaint.strokeWidth = h * 0.008f
            canvas.drawRoundRect(rect, h * 0.03f, h * 0.03f, alertStrokePaint)

            textPaint.color = Color.WHITE
            val alertText = context.getString(R.string.alert_attack) + "  ·  " + context.getString(R.string.alert_attack_sub)
            drawFitted(canvas, alertText, textPaint, w / 2f, rect.centerY() + h * 0.03f, h * 0.085f, w - 2 * pad, Paint.Align.CENTER)
        }
    }

    private companion object {
        val BG = Color.parseColor("#0D0F12")
        val MUTED = Color.parseColor("#8B94A1")
        val DIVIDER = Color.parseColor("#2A2F36")
    }
}
