package com.example.altgraph

import android.content.Context

/** Foto inmutable del estado compartido; las vistas la leen sin tocar el calculador. */
data class Snapshot(
    val strategy: StrategyData,
    val currentElevation: Double,
    val instantBarometricGrade: Double,
    // ELEVATION_GRADE tal cual llega del stream (instantBarometricGrade lo mezcla además con la EMA de elevación)
    val rawGrade: Double,
    val currentHeading: Double,
    val currentSpeed: Double,
    val rideAverageSpeed: Double,
    val currentRouteDistance: Double,
    val routeTotalLength: Double,
    val isNavigatingRoute: Boolean,
    val zoneColor: String,
    val routeClimbs: List<RouteClimb>,
    // Hueco con el fantasma de KGhost (null si KGhost no publica)
    val ghostGap: GhostGap? = null,
    // El Ghost ya cruzó la meta (ghostGap pasa a null)
    val ghostFinished: Boolean = false,
    // W'bal: batería anaeróbica actual (julios). Null si no hay potenciómetro o FTP=0.
    val wbal: Double? = null,
    // Distancia desde posición actual (metros) donde W'bal llega a 0 al ritmo actual. Null = no aplica.
    val wbalFailureMeters: Double? = null,
    // Hay ruta cargada (trazado o perfil), no solo "navegando"
    val hasRoute: Boolean = false,
    val rideDistanceM: Double = 0.0,
    val rideAscentM: Double = 0.0,
    val rideDescentM: Double = 0.0,
    val rideStartElevation: Double = Double.NaN,
    val rideMaxGrade: Double = 0.0,
    val rideMinGrade: Double = 0.0,
    val karooStats: Map<String, Double> = emptyMap(),
    // Modo puerto: destello de entrada y aviso de cima (instantes en ms; 0 = ninguno) y tiempo empleado en el puerto
    val climbFlashUntilMs: Long = 0L,
    val climbSummitUntilMs: Long = 0L,
    val climbSummitSeconds: Long = 0L
)

/**
 * Lógica pura (sin hilos ni Karoo). Sin sincronización interna: quien la usa
 * garantiza que siempre se llama desde el mismo hilo.
 */
class AltgraphCore(val calculator: AltimetriaStrategyCalculator = AltimetriaStrategyCalculator()) {

    var mapZoomLevel: Double? = null
    var pan3dMeters: Double = 0.0
    var rawGrade: Double = 0.0
    private var zeroGradeTicks = 0
    // Últimas partes del hueco de KGhost (tiempo y distancia); null = sin dato
    var kghostTime: GapPart? = null
    var kghostDist: GapPart? = null
    private var ghostFinished = false
    // W'bal: se acumula con cada tick (1 Hz). Se resetea cuando Power==0 o al inicio.
    private var wbalJoules: Double? = null  // null = sin potenciómetro todavía

    // Modo puerto: histéresis de 3 lecturas para no parpadear, y avisos de entrada y cima
    private var climbActive = false
    private var climbOnTicks = 0
    private var climbOffTicks = 0
    private var climbStartMs = 0L
    private var lastClimbProgress = 0f
    private var climbFlashUntilMs = 0L
    private var climbSummitUntilMs = 0L
    private var climbSummitSeconds = 0L
    private var tone: android.media.ToneGenerator? = null

    private fun climbBeep(double: Boolean) {
        try {
            if (tone == null) tone = android.media.ToneGenerator(android.media.AudioManager.STREAM_NOTIFICATION, 80)
            tone?.startTone(android.media.ToneGenerator.TONE_PROP_BEEP, if (double) 120 else 350)
            if (double) android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ try { tone?.startTone(android.media.ToneGenerator.TONE_PROP_BEEP, 120) } catch (_: Exception) {} }, 220)
        } catch (_: Exception) {}
    }

    private fun updateClimbMode(context: Context?, strategy: StrategyData) {
        val prefs = context?.let { AppPreferences.getInstance(it) }
        if (prefs == null || !prefs.climbModeEnabled) { climbActive = false; climbOnTicks = 0; climbOffTicks = 0; return }
        val inClimb = strategy.climbProgress >= 0f
        val now = System.currentTimeMillis()
        if (inClimb) { climbOnTicks++; climbOffTicks = 0; lastClimbProgress = strategy.climbProgress }
        else { climbOffTicks++; climbOnTicks = 0 }
        if (!climbActive && climbOnTicks >= 3) {
            climbActive = true
            climbStartMs = now
            climbFlashUntilMs = now + 3500L
            if (prefs.climbModeBeep) climbBeep(true)
        } else if (climbActive && climbOffTicks >= 3) {
            climbActive = false
            // Solo cuenta como cima si se salió del puerto casi arriba (no por perder la detección a mitad de subida)
            if (lastClimbProgress >= 0.8f) {
                climbSummitUntilMs = now + 7000L
                climbSummitSeconds = ((now - climbStartMs) / 1000L).coerceAtLeast(0L)
                if (prefs.climbModeBeep) climbBeep(false)
            }
        }
    }

    /** Único punto que avanza el calculador (una vez por segundo). */
    fun tick(context: Context?, ftp: Int = 250, wPrime: Int = 20000): Snapshot {
        calculator.mapZoomLevel = null
        calculator.manualPanOffsetMeters = 0.0
        val strategy = calculator.calculateStrategy(context, advance = true)
        // El esquema de color elegido vale para todo el proceso (mapa, horizonte, ruta, barras...): se refresca aquí cada segundo
        context?.let { GradeColorScale.scheme = AppPreferences.getInstance(it).colorScheme }
        updateClimbMode(context, strategy)
        val power = strategy.currentPower

        // W'bal: integración de Skiba (1 segundo por tick)
        val wbal: Double?
        val wbalFailureMeters: Double?
        if (power > 0.0 && ftp > 0) {
            val surplus = power - ftp  // positivo = sobre umbral (gasta W'); negativo = recupera
            val current = wbalJoules ?: wPrime.toDouble()
            val next = if (surplus > 0) {
                (current - surplus).coerceAtLeast(0.0)
            } else {
                // Recuperación exponencial: Wbal_rec = W' - (W' - Wbal) * e^(-surplus/tau)
                // tau ≈ 546 s (valor estándar de Skiba 2012). surplus es negativo aquí.
                val tau = 546.0
                val deficit = wPrime - current
                wPrime - deficit * kotlin.math.exp(surplus / tau)
            }
            wbalJoules = next
            wbal = next

            // Proyección de fallo: si hay déficit activo y subBlocks disponibles
            if (surplus > 0 && next < wPrime) {
                // Metros hasta agotar el W'bal restante al ritmo de gasto actual
                wbalFailureMeters = next / surplus.coerceAtLeast(1.0)
            } else {
                wbalFailureMeters = null
            }
        } else {
            // Sin potenciómetro o parado: no actualizamos ni mostramos
            wbal = wbalJoules  // mantiene el último valor conocido
            wbalFailureMeters = null
        }

        val rawGap = combineGhostGap(kghostTime, kghostDist)
        // Si el Karoo no da pendiente (p. ej. un simulador con altitud fija) y hay ruta cargada, se usa la pendiente del trazado
        if (kotlin.math.abs(rawGrade) < 0.05 && calculator.currentSpeed > 1.0) zeroGradeTicks++ else zeroGradeTicks = 0
        val effectiveGrade = if (zeroGradeTicks >= 8) (calculator.routeGradeHere() ?: rawGrade) else rawGrade
        calculator.noteRideGrade(effectiveGrade)
        val routeTotal = if (calculator.routePoints.isNotEmpty()) calculator.routePoints.last().distance else 0.0
        val riderDist = calculator.currentRouteDistance
        val gapDist = rawGap?.distM
        if (gapDist != null && routeTotal > 0.0) {
            val ghostPos = riderDist - gapDist
            if (ghostPos >= routeTotal - 30.0) {
                ghostFinished = true
            } else if (riderDist < 200.0 && ghostPos < routeTotal - 200.0) {
                ghostFinished = false
            }
        }

        return Snapshot(
            strategy = strategy,
            currentElevation = calculator.currentElevation,
            instantBarometricGrade = calculator.instantBarometricGrade,
            rawGrade = effectiveGrade,
            currentHeading = calculator.currentHeading,
            currentSpeed = calculator.currentSpeed,
            rideAverageSpeed = if (calculator.rideAverageSpeed > 0.0) calculator.rideAverageSpeed else calculator.fallbackAverageSpeed,
            currentRouteDistance = calculator.currentRouteDistance,
            routeTotalLength = routeTotal,
            isNavigatingRoute = calculator.isNavigatingRoute,
            zoneColor = calculator.getZoneColor(calculator.currentElevation),
            routeClimbs = calculator.routeClimbs.toList(),
            // Con el Ghost ya en meta no se muestra ni se anuncia más hueco
            ghostGap = if (ghostFinished) null else rawGap,
            ghostFinished = ghostFinished,
            wbal = wbal,
            wbalFailureMeters = wbalFailureMeters,
            hasRoute = calculator.isNavigatingRoute &&
                (calculator.routePoints.isNotEmpty() || calculator.routeElevationProfile.isNotEmpty()),
            rideDistanceM = calculator.rideDistanceM,
            rideAscentM = calculator.rideAscentM,
            rideDescentM = calculator.rideDescentM,
            rideStartElevation = calculator.rideStartElevation,
            rideMaxGrade = calculator.rideMaxGrade,
            rideMinGrade = calculator.rideMinGrade,
            karooStats = HashMap(calculator.karooStats),
            climbFlashUntilMs = climbFlashUntilMs,
            climbSummitUntilMs = climbSummitUntilMs,
            climbSummitSeconds = climbSummitSeconds
        )
    }

    fun strategyForRouteBar(context: Context?, viewWidth: Int, base: Snapshot): StrategyData {
        // La posición GPS llega a 1 Hz: a velocidad alta la barra daba saltos de varios metros.
        // Entre fixes se extrapola la distancia con la velocidad (limitada a 2,5 s) y se recalcula la vista.
        val speed = calculator.currentSpeed
        val extra = if (speed > 1.0) {
            val elapsed = (System.currentTimeMillis() - calculator.lastLocationMs) / 1000.0
            (speed * elapsed.coerceIn(0.0, 2.5))
        } else 0.0
        if (mapZoomLevel == null && extra <= 0.0) return base.strategy
        if (mapZoomLevel != null) {
            calculator.viewWidth = viewWidth
            calculator.mapZoomLevel = mapZoomLevel
        }
        val saved = calculator.currentRouteDistance
        val total = calculator.routePoints.lastOrNull()?.distance ?: Double.MAX_VALUE
        val shifted = if (saved > 0.0) (saved + extra).coerceAtMost(total) else saved
        calculator.currentRouteDistance = shifted
        try {
            return calculator.calculateStrategy(context, advance = false)
        } finally {
            // Si un fix GPS llegó mientras tanto, se respeta el valor nuevo
            if (calculator.currentRouteDistance == shifted) calculator.currentRouteDistance = saved
            calculator.mapZoomLevel = null
        }
    }

    fun strategyFor3D(context: Context?, base: Snapshot): StrategyData {
        val navigating = calculator.isNavigatingRoute &&
            (calculator.routePoints.isNotEmpty() || calculator.routeElevationProfile.isNotEmpty())
        val prefs = context?.let { AppPreferences.getInstance(it) }
        // Horizonte Táctico: el zoom lo fija el usuario (botones o toque en la gráfica) salvo que se ligue al zoom del radar/mapa
        val horizonFree = !navigating && prefs?.roadHorizonEnabled == true
        val horizonManual = horizonFree && prefs?.horizonMatchRadarZoom == false
        val mirrorMap3D = (prefs?.match3dToRadarZoom ?: false) || (horizonFree && !horizonManual)

        val needsRecalc = pan3dMeters != 0.0 || (mirrorMap3D && mapZoomLevel != null) || horizonManual
        if (!needsRecalc && !navigating) return base.strategy
        calculator.manualPanOffsetMeters = pan3dMeters
        calculator.horizonManualZoom = horizonManual
        if (horizonManual) calculator.viewWidth = 0
        if (mirrorMap3D && mapZoomLevel != null) {
            calculator.mapZoomLevel = mapZoomLevel
            calculator.viewWidth = 0 // 3D usa el ancho por defecto de pantalla completa (480)
        }
        try {
            return calculator.calculateStrategy(context, advance = false, alignGrid = true)
        } finally {
            calculator.manualPanOffsetMeters = 0.0
            calculator.horizonManualZoom = false
            calculator.mapZoomLevel = null
        }
    }

    fun climbStrategy(climb: RouteClimb, start: Double?, length: Double?): StrategyData =
        calculator.getStrategyDataForClimb(climb, start, length)
        
    fun getFullRouteCoords(): List<Pair<Double, Double>> {
        return calculator.routePoints.map { Pair(it.latitude, it.longitude) }
    }

    fun getFullProfileElevations(): FloatArray {
        val pts = if (calculator.routeElevationProfile.isNotEmpty()) {
            calculator.routeElevationProfile
        } else {
            calculator.routePoints.map { com.example.altgraph.ElevationPolylineDecoder.ElevationPoint(it.distance, it.elevation) }
        }
        val count = pts.size
        if (count == 0) return FloatArray(0)
        
        val maxPoints = 1000
        if (count <= maxPoints) {
            return FloatArray(count) { pts[it].elevation.toFloat() }
        }
        
        val result = FloatArray(maxPoints)
        for (i in 0 until maxPoints) {
            val idx = (i * count) / maxPoints
            result[i] = pts[idx].elevation.toFloat()
        }
        return result
    }
}

/** Holders activos del tick; se llama desde hilos Binder. */
class TickGate {
    private val holders = mutableSetOf<Any>()

    @Synchronized
    fun add(token: Any): Boolean = holders.add(token) && holders.size == 1

    @Synchronized
    fun remove(token: Any): Boolean = holders.remove(token) && holders.isEmpty()

    val isActive: Boolean @Synchronized get() = holders.isNotEmpty()
}
