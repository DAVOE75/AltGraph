package com.example.altgraph

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import android.widget.RemoteViews
import io.hammerhead.karooext.extension.DataTypeImpl
import io.hammerhead.karooext.internal.Emitter
import io.hammerhead.karooext.internal.ViewEmitter
import io.hammerhead.karooext.models.DataPoint
import io.hammerhead.karooext.models.DataType
import io.hammerhead.karooext.models.StreamState
import io.hammerhead.karooext.models.UpdateGraphicConfig
import io.hammerhead.karooext.models.ViewConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class AltimetriaGraphDataType(extension: String) : DataTypeImpl(extension, "altimetria_graph") {

    override fun startStream(emitter: Emitter<StreamState>) {
        val latch = CancelLatch()
        emitter.setCancellable { latch.cancel() }
        AltgraphRepository.hold(emitter)
        val job = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                val snap = AltgraphRepository.snapshot.value
                if (snap != null) {
                    val strategy = snap.strategy
                    safeUpdate(onDead = { cancel(); AltgraphRepository.release(emitter) }) {
                        emitter.onNext(
                            StreamState.Streaming(
                                DataPoint(
                                    dataTypeId = dataTypeId,
                                    values = mapOf(
                                        DataType.Field.SINGLE to strategy.avgGrade,
                                        "remaining_distance" to strategy.remainingDistance,
                                        "time_to_summit" to strategy.timeToSummit.toDouble(),
                                        "total_fatigue_grade" to strategy.totalFatigueGrade.toDouble()
                                    )
                                )
                            )
                        )
                    }
                }
                delay(1000)
            }
        }
        latch.attach(job) {
            AltgraphRepository.release(emitter)
        }
    }

    override fun startView(context: Context, config: ViewConfig, emitter: ViewEmitter) {
        val latch = CancelLatch()
        emitter.setCancellable { latch.cancel() }
        emitter.onNext(UpdateGraphicConfig(showHeader = false))
        AltgraphRepository.hold(emitter)

        val altimetriaView = AltimetriaView(context)
        val w = if (config.viewSize.first > 0) config.viewSize.first else 480
        val h = if (config.viewSize.second > 0) config.viewSize.second else 240

        altimetriaView.measure(
            View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY)
        )
        altimetriaView.layout(0, 0, w, h)

        // Un único bitmap por vista: updateView es síncrono, así que se puede reutilizar
        val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        var lastFrame: List<Any?>? = null

        val job = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                val snap = AltgraphRepository.snapshot.value
                if (snap != null) {
                    safeUpdate(onDead = { cancel(); AltgraphRepository.release(emitter) }) {
                        val prefs = AppPreferences.getInstance(context)
                        val strategy = snap.strategy
                        val zoneColor = snap.zoneColor

                        // Nada ha cambiado (parado, sin ruta...): no redibujar ni reenviar el bitmap
                        val statSlots = strategistSlots(context, prefs, snap)
                        val climbVisual = ClimbMode.visual(context, prefs, snap, byGrade = true)
                        // Mientras dura el destello o el aviso de cima se redibuja cada segundo para que se desvanezca
                        val animBucket = if (climbVisual != null && (climbVisual.flashUntilMs > System.currentTimeMillis() || climbVisual.summitUntilMs > System.currentTimeMillis())) System.currentTimeMillis() / 1000L else 0L
                        val frame = listOf(climbVisual, animBucket, statSlots, strategy, zoneColor, prefs.showBlockPercentages, prefs.eliteRadarTheme, prefs.isEliteUnlocked, prefs.fontFamilyKey, prefs.numberFontKey)
                        if (frame != lastFrame) {
                            // Con ruta o sin ella, los bloques siguen los ajustes del panel 2D (tamaño, nº de bloques o distancia total)
                            val blocks = strategy.strategistBlocks.ifEmpty { strategy.nextBlocks }
                            val blockSize = if (strategy.strategistBlocks.isNotEmpty()) strategy.strategistBlockSize else strategy.blockSizeMeters
                            altimetriaView.setStatSlots(statSlots)
                            altimetriaView.setClimb(climbVisual)
                            altimetriaView.updateStrategyData(
                                remainingDistance = strategy.remainingDistance,
                                timeToSummit = strategy.timeToSummit,
                                avgGrade = strategy.visibleAvgGrade,
                                currentZoneColor = zoneColor,
                                nextBlocks = blocks,
                                attackAlert = strategy.attackAlert,
                                blockSizeMeters = blockSize,
                                showBlockPct = prefs.showBlockPercentages,
                                visibleBlocksCount = blocks.size.coerceAtLeast(1),
                                fontFamilyKey = prefs.fontFamilyKey,
                                numberFontKey = prefs.numberFontKey,
                                activeBlockIndex = if (strategy.strategistBlocks.isNotEmpty() || strategy.isHorizon) strategy.strategistActiveIndex else -1,
                                activeBlockProgress = strategy.strategistProgress,
                                pagedBlocks = strategy.strategistPaged
                            )

                            bitmap.eraseColor(android.graphics.Color.TRANSPARENT)
                            altimetriaView.draw(canvas)

                            val remoteViews = RemoteViews(context.packageName, R.layout.view_remote_graphic)
                            remoteViews.setImageViewBitmap(R.id.img_graphic, bitmap)

                            emitter.updateView(remoteViews)
                            // Solo tras enviar con éxito: si el frame falla, el siguiente tick lo reintenta
                            lastFrame = frame
                        }
                    }
                }
                delay(1000)
            }
        }

        latch.attach(job) {
            AltgraphRepository.release(emitter)
        }
    }

    // Valor, unidad y etiqueta de los dos datos grandes elegidos; null = los de siempre (distancia restante y tiempo a cima)
    private fun strategistSlots(context: Context, prefs: AppPreferences, snap: Snapshot): List<Triple<String, String, String>>? {
        val s = snap.strategy
        // En un puerto (modo puerto) las cifras grandes pasan a distancia y desnivel hasta la cima
        val inClimb = prefs.climbModeEnabled && s.climbProgress >= 0f
        if (!inClimb && prefs.strategistStatLeft == "dist" && prefs.strategistStatRight == "time") return null
        fun split(text: String): Pair<String, String> {
            val i = text.indexOfFirst { it.isLetter() }
            return if (i <= 0) text to "" else text.substring(0, i).trim() to text.substring(i).trim()
        }
        fun slot(key: String): Triple<String, String, String> = when (key) {
            "time" -> {
                val t = s.timeToSummit
                if (s.isHorizon || t <= 0L) Triple("--", "", context.getString(R.string.label_time_to_summit)) else {
                val txt = if (t >= 3600) String.format(java.util.Locale.getDefault(), "%d:%02d:%02d", t / 3600, (t % 3600) / 60, t % 60)
                    else String.format(java.util.Locale.getDefault(), "%02d:%02d", (t % 3600) / 60, t % 60)
                Triple(txt, "", context.getString(R.string.label_time_to_summit))
                }
            }
            "disttop" -> {
                val d = s.distToClimbTop ?: 0.0
                val txt = if (Units.imperial(context)) Units.distImperial(d) else String.format(java.util.Locale.getDefault(), "%.1f km", d / 1000.0)
                val (v, u) = split(txt)
                Triple(v, u, context.getString(R.string.strat_stat_disttop))
            }
            "top" -> {
                // Distancia hasta la cima del puerto actual; al terminarlo, hasta la cima del siguiente
                val toTop = s.distToClimbTop?.takeIf { it > 0.0 }
                    ?: if (s.distToNextClimb != null && s.nextClimbLength != null) s.distToNextClimb + s.nextClimbLength else null
                val speed = if (snap.currentSpeed > 0.5) snap.currentSpeed else snap.rideAverageSpeed
                val t = if (toTop != null && speed > 0.5) (toTop / speed).toLong() else -1L
                val txt = when {
                    t < 0L -> "--"
                    t >= 3600 -> String.format(java.util.Locale.getDefault(), "%d:%02d:%02d", t / 3600, (t % 3600) / 60, t % 60)
                    else -> String.format(java.util.Locale.getDefault(), "%02d:%02d", (t % 3600) / 60, t % 60)
                }
                Triple(txt, "", context.getString(R.string.strat_stat_top))
            }
            "elev" -> {
                val e = s.elevToClimbTop ?: s.routeRemainingAscent
                val (v, u) = if (e == null) "--" to "" else split(Units.elev(context, e, true))
                Triple(v, u, context.getString(R.string.strat_stat_elev))
            }
            "vam" -> {
                // Ritmo de ascenso instantáneo: velocidad por pendiente actual, a la decena más cercana
                val vam = if (snap.rawGrade > 0.0) (snap.currentSpeed * snap.rawGrade / 100.0 * 3600.0) else 0.0
                val (v, u) = split(Units.vam(context, (Math.round(vam / 10.0) * 10).toInt()))
                Triple(v, u, context.getString(R.string.strat_stat_vam))
            }
            "grade" -> {
                val d = s.distToClimbTop; val e = s.elevToClimbTop
                val g = if (d != null && e != null && d > 50.0) e / d * 100.0 else s.visibleAvgGrade
                Triple(String.format(java.util.Locale.getDefault(), "%.1f", g), "%", context.getString(R.string.strat_stat_grade))
            }
            "eta" -> {
                val txt = if (s.timeToSummit <= 0L) "--" else java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date(System.currentTimeMillis() + s.timeToSummit * 1000L))
                Triple(txt, "", context.getString(R.string.strat_stat_eta))
            }
            "alt" -> {
                val (v, u) = split(Units.elev(context, snap.currentElevation, true))
                Triple(v, u, context.getString(R.string.strat_stat_alt))
            }
            else -> {
                if (s.isHorizon || s.remainingDistance <= 0.0) Triple("--", "", context.getString(R.string.label_dist_remaining)) else {
                val txt = if (Units.imperial(context)) Units.distImperial(s.remainingDistance) else String.format(java.util.Locale.getDefault(), "%.1f km", s.remainingDistance / 1000.0)
                val (v, u) = split(txt)
                Triple(v, u, context.getString(R.string.label_dist_remaining))
                }
            }
        }
        return if (inClimb) listOf(slot("disttop"), slot("elev")) else listOf(slot(prefs.strategistStatLeft), slot(prefs.strategistStatRight))
    }
}
