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
import java.util.Locale

/** Campo ELITE «Gradiómetro»: velocímetro de la pendiente actual. */
class GradeGaugeDataField(extension: String) : DataTypeImpl(extension, "grade_gauge") {

    override fun startStream(emitter: Emitter<StreamState>) {
        val latch = CancelLatch()
        emitter.setCancellable { latch.cancel() }
        AltgraphRepository.hold(emitter)

        val streamJob = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                val snap = AltgraphRepository.snapshot.value
                if (snap != null) {
                    safeUpdate(onDead = { cancel(); AltgraphRepository.release(emitter) }) {
                        emitter.onNext(
                            StreamState.Streaming(
                                DataPoint(dataTypeId = dataTypeId, values = mapOf(DataType.Field.SINGLE to snap.rawGrade))
                            )
                        )
                    }
                }
                delay(1000)
            }
        }
        latch.attach(streamJob) { AltgraphRepository.release(emitter) }
    }

    override fun startView(context: Context, config: ViewConfig, emitter: ViewEmitter) {
        val latch = CancelLatch()
        emitter.setCancellable { latch.cancel() }
        emitter.onNext(UpdateGraphicConfig(showHeader = false))
        AltgraphRepository.hold(emitter)

        val w = if (config.viewSize.first > 0) config.viewSize.first else 480
        val h = if (config.viewSize.second > 0) config.viewSize.second else 360

        val gaugeView = GradeGaugeView(context)
        gaugeView.measure(
            View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY)
        )
        gaugeView.layout(0, 0, w, h)

        val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        var smooth = Double.NaN
        val recent = java.util.ArrayDeque<Float>()

        val viewJob = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                val snap = AltgraphRepository.snapshot.value
                if (snap != null) {
                    safeUpdate(onDead = { cancel(); AltgraphRepository.release(emitter) }) {
                        val prefs = AppPreferences.getInstance(context)
                        GradeColorScale.scheme = prefs.colorScheme
                        bitmap.eraseColor(android.graphics.Color.TRANSPARENT)
                        if (!prefs.isEliteUnlocked) {
                            val p = android.graphics.Paint().apply {
                                color = android.graphics.Color.parseColor("#EAB308")
                                textSize = 24f
                                textAlign = android.graphics.Paint.Align.CENTER
                                isAntiAlias = true
                                FontHelper.applyFontToPaint(this, prefs.fontFamilyKey, android.graphics.Typeface.BOLD)
                            }
                            bitmap.eraseColor(android.graphics.Color.parseColor("#151515"))
                            canvas.drawText("ELITE", w / 2f, h / 2f, p)
                        } else {
                            // Suavizado ligero para que la aguja no tiemble con el ruido del barómetro
                            smooth = if (smooth.isNaN()) snap.rawGrade else smooth + 0.5 * (snap.rawGrade - smooth)
                            recent.addLast(smooth.toFloat())
                            while (recent.size > 90) recent.removeFirst()
                            val slots = listOf(prefs.gaugeStat1, prefs.gaugeStat2, prefs.gaugeStat3)
                                .filter { it != STAT_NONE }
                                .map { slotFor(context, it, snap) }
                            val imp = Units.imperial(context)
                            fun valueFor(kind: Int): Double? = when (kind) {
                                GradeGaugeView.DUAL_SPEED -> snap.currentSpeed * (if (imp) 2.23694 else 3.6)
                                GradeGaugeView.DUAL_POWER -> snap.karooStats[AppPreferences.HEADER_STAT_POWER]
                                GradeGaugeView.DUAL_HR -> snap.karooStats[AppPreferences.HEADER_STAT_HR]
                                GradeGaugeView.DUAL_CADENCE -> snap.karooStats[AppPreferences.HEADER_STAT_CADENCE]
                                else -> rideAvgGrade(snap)
                            }
                            val dualVal = valueFor(prefs.gaugeDualKind)
                            val sl = prefs.gaugeSideLeft - 1; val sr = prefs.gaugeSideRight - 1
                            gaugeView.setSides(sl, if (sl >= 0) valueFor(sl) ?: Double.NaN else Double.NaN, sr, if (sr >= 0) valueFor(sr) ?: Double.NaN else Double.NaN)
                            gaugeView.setClimb(ClimbMode.visual(context, prefs, snap))
                            gaugeView.setCompress(prefs.gaugeCompress, prefs.gaugeKnee, prefs.gaugeKneeShare)
                            gaugeView.setScales(prefs.gaugeScaleMain, prefs.gaugeScaleSide)
                            gaugeView.setGlow(prefs.gaugeGlowIntensity, prefs.gaugeGlowRadius)
                            gaugeView.setDual(prefs.gaugeDualKind, dualVal ?: Double.NaN, prefs.gaugeDualNeedles, imp, prefs.maxHeartRate, prefs.userFtp, prefs.gaugeGlowWhole)
                            gaugeView.update(smooth, slots, prefs.gaugeTextScale / 100f, prefs.gaugeStyle, prefs.gaugeShowDial, prefs.gaugeShowValue, prefs.gaugeScale, prefs.gaugeFrom, prefs.gaugeTo, prefs.gaugeAllNumbers, rideAvgGrade(snap) ?: Double.NaN, recent.toList(), snap.rideMaxGrade, snap.rideMinGrade, prefs.gaugeUnderMode)
                            gaugeView.draw(canvas)
                        }
                        val remoteViews = RemoteViews(context.packageName, R.layout.view_remote_graphic)
                        remoteViews.setImageViewBitmap(R.id.img_graphic, bitmap)
                        emitter.updateView(remoteViews)
                    }
                }
                delay(1000)
            }
        }
        latch.attach(viewJob) { AltgraphRepository.release(emitter) }
    }

    companion object {
        const val STAT_NONE = "none"
        private const val M_TO_FT = 3.28084
        private const val KMH_TO_MPH = 0.621371

        // Pendiente media de la salida: desnivel neto entre la altitud de salida y la actual, sobre la distancia recorrida
        fun rideAvgGrade(snap: Snapshot): Double? =
            if (snap.rideDistanceM > 100.0 && !snap.rideStartElevation.isNaN())
                (snap.currentElevation - snap.rideStartElevation) / snap.rideDistanceM * 100.0 else null

        fun labelRes(key: String): Int = when (key) {
            GradeGaugeView.STAT_CURRENT -> R.string.gauge_lbl_current
            GradeGaugeView.STAT_AVG -> R.string.gauge_lbl_avg
            GradeGaugeView.STAT_MAX -> R.string.gauge_lbl_max
            GradeGaugeView.STAT_ELEV -> R.string.gauge_lbl_elev
            GradeGaugeView.STAT_ASC -> R.string.gauge_lbl_asc
            GradeGaugeView.STAT_DESC -> R.string.gauge_lbl_desc
            GradeGaugeView.STAT_DIST -> R.string.gauge_lbl_dist
            GradeGaugeView.STAT_SPEED -> R.string.gauge_lbl_speed
            GradeGaugeView.STAT_AVG_SPEED -> R.string.gauge_lbl_avg_speed
            GradeGaugeView.STAT_POWER -> R.string.gauge_lbl_power
            GradeGaugeView.STAT_HR -> R.string.gauge_lbl_hr
            GradeGaugeView.STAT_CADENCE -> R.string.gauge_lbl_cadence
            else -> R.string.hdr_none
        }

        private fun slotFor(context: Context, key: String, snap: Snapshot): GradeGaugeView.Slot {
            val imperial = Units.imperial(context)
            val label = context.getString(labelRes(key))
            fun elev(m: Double) = if (imperial) Math.round(m * M_TO_FT).toString() to "ft" else Math.round(m).toString() to "m"
            fun pct(v: Double?) = (v?.let { String.format(Locale.US, "%.1f", it) } ?: "--") to "%"
            fun speed(ms: Double) = if (imperial) String.format(Locale.US, "%.1f", ms * 3.6 * KMH_TO_MPH) to "mph"
                else String.format(Locale.US, "%.1f", ms * 3.6) to "km/h"
            val (value, unit) = when (key) {
                GradeGaugeView.STAT_CURRENT -> pct(snap.rawGrade)
                GradeGaugeView.STAT_AVG -> pct(rideAvgGrade(snap))
                GradeGaugeView.STAT_MAX -> pct(snap.rideMaxGrade)
                GradeGaugeView.STAT_ELEV -> elev(snap.currentElevation)
                GradeGaugeView.STAT_ASC -> elev(snap.rideAscentM)
                GradeGaugeView.STAT_DESC -> elev(snap.rideDescentM)
                GradeGaugeView.STAT_DIST ->
                    if (imperial) String.format(Locale.US, "%.1f", snap.rideDistanceM / 1609.344) to "mi"
                    else String.format(Locale.US, "%.1f", snap.rideDistanceM / 1000.0) to "km"
                GradeGaugeView.STAT_SPEED -> speed(snap.currentSpeed)
                GradeGaugeView.STAT_AVG_SPEED -> speed(snap.rideAverageSpeed)
                GradeGaugeView.STAT_POWER -> (snap.karooStats[AppPreferences.HEADER_STAT_POWER]?.let { Math.round(it).toString() } ?: "--") to "W"
                GradeGaugeView.STAT_HR -> (snap.karooStats[AppPreferences.HEADER_STAT_HR]?.let { Math.round(it).toString() } ?: "--") to "bpm"
                GradeGaugeView.STAT_CADENCE -> (snap.karooStats[AppPreferences.HEADER_STAT_CADENCE]?.let { Math.round(it).toString() } ?: "--") to "rpm"
                else -> "--" to ""
            }
            return GradeGaugeView.Slot(key, label, value, unit)
        }
    }
}
