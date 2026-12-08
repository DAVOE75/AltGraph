package com.example.altgraph

import android.graphics.Color

/** Estado visual del modo puerto: color y etiqueta de la categoría, y avisos de entrada y cima. */
data class ClimbVisual(
    val accent: Int,
    val label: String,
    val name: String?,
    val progress: Float,
    val remainingText: String,
    // Destello de entrada y aviso de cima (instantes en ms; 0 = ninguno)
    val flashUntilMs: Long = 0L,
    val summitUntilMs: Long = 0L,
    val summitSeconds: Long = 0L
)

object ClimbMode {
    // Color por categoría: HC rojo, 1ª naranja, 2ª amarillo, 3ª verde, 4ª azul; sin categoría, ámbar
    fun accent(category: String?): Int {
        val c = category?.uppercase().orEmpty()
        return Color.parseColor(when {
            c.isBlank() -> "#F59E0B"
            c.contains("ESP") || c.contains("HC") || c.contains("H.C") -> "#EF4444"
            c.contains("1") -> "#F97316"
            c.contains("2") -> "#FACC15"
            c.contains("3") -> "#22C55E"
            c.contains("4") -> "#38BDF8"
            else -> "#F59E0B"
        })
    }

    // Color de la pendiente media del bloque activo (el del borde blanco): el modo puerto cambia con él, no con la categoría
    fun gradeAccent(s: StrategyData): Int? {
        val blocks = s.strategistBlocks.ifEmpty { s.nextBlocks }
        if (blocks.isEmpty()) return null
        return Color.parseColor(GradeColorScale.getColorHex(blocks[s.strategistActiveIndex.coerceIn(0, blocks.size - 1)].toDouble()))
    }

    fun label(category: String?): String {
        val c = category?.uppercase().orEmpty()
        return when {
            c.isBlank() -> "▲"
            c.contains("ESP") || c.contains("HC") || c.contains("H.C") -> "HC"
            c.contains("1") -> "CAT 1"
            c.contains("2") -> "CAT 2"
            c.contains("3") -> "CAT 3"
            c.contains("4") -> "CAT 4"
            else -> "▲"
        }
    }

    /** null si el modo está apagado o no estás en un puerto (salvo que haya un aviso de cima en curso). */
    fun visual(context: android.content.Context, prefs: AppPreferences, snap: Snapshot, byGrade: Boolean = true): ClimbVisual? {
        if (!prefs.climbModeEnabled) return null
        val s = snap.strategy
        val now = System.currentTimeMillis()
        val summitOn = snap.climbSummitUntilMs > now
        if (s.climbProgress < 0f && !summitOn) return null
        val imp = Units.imperial(context)
        val dist = s.distToClimbTop
        val elev = s.elevToClimbTop
        val remaining = if (dist != null && elev != null)
            (if (imp) Units.distImperial(dist) else String.format(java.util.Locale.getDefault(), "%.1f km", dist / 1000.0)) + " · " + Units.elev(context, elev, true)
        else ""
        // Nombre y categoría tal como los muestra el perfil del puerto (mismas fuentes: puertos de la ruta y posición en ella)
        val onClimb = if (s.isHorizon) null else snap.routeClimbs.firstOrNull { snap.currentRouteDistance >= it.startDistance && snap.currentRouteDistance < it.endDistance }
        val climbName = s.climbName?.takeIf { it.isNotBlank() } ?: onClimb?.name?.takeIf { it.isNotBlank() }
        val climbCat = s.climbCategory?.takeIf { it.isNotBlank() } ?: onClimb?.category
        return ClimbVisual(
            accent = (if (byGrade) gradeAccent(s) else null) ?: accent(climbCat), label = label(climbCat), name = climbName,
            progress = s.climbProgress, remainingText = remaining,
            flashUntilMs = snap.climbFlashUntilMs, summitUntilMs = snap.climbSummitUntilMs, summitSeconds = snap.climbSummitSeconds
        )
    }
}
