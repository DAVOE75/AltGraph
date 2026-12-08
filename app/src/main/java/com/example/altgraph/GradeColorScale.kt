package com.example.altgraph

import android.graphics.Color

object GradeColorScale {

    // Esquema de color: 0 AltGraph, 1 Wahoo, 2 Viridis, 3 Magma, 4 Turbo, 5 Cividis, 6 Alpenglow, 7 Océano a fuego, 8 Terreno, 9 Neón, 10 Ámbar (AppPreferences.colorScheme)
    @Volatile var scheme: Int = 0

    // Nueve tramos: <=-5, <0, <3, <5, <8, <10, <13, <=17, >17
    private val VIRIDIS = arrayOf("#440154", "#472D7B", "#3B528B", "#2C728E", "#21908C", "#27AD81", "#5DC863", "#AADC32", "#FDE725")
    private val MAGMA = arrayOf("#000004", "#180F3E", "#451077", "#721F81", "#9F2F7F", "#CD4071", "#F1605D", "#FD9567", "#FCFDBF")
    private val TURBO = arrayOf("#30123B", "#4145AB", "#2EB4F2", "#1AE4B6", "#7DFF4F", "#D2E935", "#FABA39", "#F0661A", "#B91F05")
    private val CIVIDIS = arrayOf("#00224E", "#123570", "#3B496C", "#575D6D", "#707173", "#8A8678", "#A69D75", "#C4B56C", "#FEE838")
    private val ALPENGLOW = arrayOf("#1B1F4B", "#3B3A7A", "#6A4C93", "#A64D8C", "#D9577A", "#F2765B", "#F79A4A", "#FBC15A", "#FFE9A8")
    private val OCEAN_FIRE = arrayOf("#0B2A5B", "#1F5FA8", "#2BB3C0", "#F2F2F2", "#FFE14D", "#FFB02E", "#FF7A1A", "#E02B20", "#8B0A14")
    private val TERRAIN = arrayOf("#2F4F6F", "#4F7A8C", "#4E8F4E", "#8DAA4B", "#C9B458", "#B98B4A", "#8C5A3C", "#6E6A66", "#F2F2F2")
    private val NEON = arrayOf("#00C8FF", "#00E5E5", "#39FF14", "#B6FF00", "#FFEE00", "#FF9E00", "#FF2BD6", "#E91E8C", "#FF0066")
    private val AMBER = arrayOf("#4A3A1E", "#6B5226", "#8C6A2B", "#B08330", "#D09A2E", "#F0B02A", "#FF9F1C", "#FF7F11", "#FF5A00")

    private fun band(g: Double): Int = when {
        g <= -5.0 -> 0
        g < 0.0 -> 1
        g < 3.0 -> 2
        g < 5.0 -> 3
        g < 8.0 -> 4
        g < 10.0 -> 5
        g < 13.0 -> 6
        g <= 17.0 -> 7
        else -> 8
    }

    private fun schemeHex(grade: Double, sch: Int = scheme): String? = when (sch) {
        1 -> wahooHex(grade)
        2 -> VIRIDIS[band(grade)]
        3 -> MAGMA[band(grade)]
        4 -> TURBO[band(grade)]
        5 -> CIVIDIS[band(grade)]
        6 -> ALPENGLOW[band(grade)]
        7 -> OCEAN_FIRE[band(grade)]
        8 -> TERRAIN[band(grade)]
        9 -> NEON[band(grade)]
        10 -> AMBER[band(grade)]
        else -> null
    }

    // Muestras de la escala de un esquema (de descenso fuerte a muro) para previsualizarla en los ajustes
    // AltGraph y Wahoo tienen 11 bandas; el resto de esquemas, 9
    fun previewColors(sch: Int): List<Int> =
        (if (sch == 0 || sch == 1) listOf(-12.0, -7.0, -3.0, -1.0, 1.5, 4.0, 6.5, 9.0, 11.5, 15.0, 19.0)
         else listOf(-8.0, -3.0, 1.0, 4.0, 6.5, 9.0, 11.5, 15.0, 19.0)).map { Color.parseColor(getColorHex(it, sch)) }

    // Paleta Wahoo en las mismas 11 bandas que el esquema AltGraph: 4 de bajada (grises) y 7 de subida (verdes, amarillo, naranjas y granate)
    private fun wahooHex(grade: Double): String = when {
        grade <= -10.0 -> "#2E2E2E"
        grade <= -5.0 -> "#4A4A4A"
        grade <= -2.0 -> "#7C7C7C"
        grade < 0.0 -> "#B8B8B8"
        grade < 3.0 -> "#8BC34A"
        grade < 5.0 -> "#2E7D32"
        grade < 8.0 -> "#FDD835"
        grade < 10.0 -> "#FB8C00"
        grade < 13.0 -> "#E4561A"
        grade <= 17.0 -> "#800020"
        else -> "#B71C1C"
    }
    /**
     * Obtiene el código hexadecimal del color según la pendiente:
     * - < 0%: Gris claro tirando a blanco
     * - 0% a 3%: Verde
     * - 3% a 5%: Amarillo
     * - 5% a 8%: Naranja
     * - 8% a 10%: Marrón oscuro
     * - 10% a 13%: Rojo
     * - 13% a 17%: Granate
     * - > 17%: Negro
     */
    fun getColorHex(grade: Double, sch: Int = scheme): String {
        schemeHex(grade, sch)?.let { return it }
        return when {
            grade <= -10.0 -> "#041E42" // Descenso pronunciado (Azul marino muy oscuro)
            grade <= -5.0 -> "#004B87" // Descenso medio (Azul oscuro)
            grade <= -2.0 -> "#0072CE" // Descenso suave (Azul medio)
            grade < 0.0 -> "#41B6E6" // Falso llano bajada (Azul claro celeste)
            grade < 3.0 -> "#388E3C" // Verde bosque intenso (sin ser flúor)
            grade < 5.0 -> "#FBC02D" // Amarillo fuerte
            grade < 8.0 -> "#F57C00" // Naranja intenso
            grade < 10.0 -> "#E65100" // Naranja oscuro / teja
            grade < 13.0 -> "#D32F2F" // Rojo intenso
            grade <= 17.0 -> "#B71C1C" // Granate rojo oscuro
            else -> "#000000"        // Negro (> 17%)
        }
    }

    /**
     * Color scale specifically for climbs (White to Intense Red).
     * Descents remain blue.
     */
    fun getClimbColorHex(grade: Double): String {
        schemeHex(grade)?.let { return it }
        return when {
            grade <= -10.0 -> "#041E42" // Descenso pronunciado
            grade <= -5.0 -> "#004B87" // Descenso medio
            grade <= -2.0 -> "#0072CE" // Descenso suave
            grade < 0.0 -> "#41B6E6" // Falso llano bajada
            grade < 3.0 -> "#FFFFFF" // Blanco llano
            grade < 5.0 -> "#FEF08A" // Amarillo muy pálido
            grade < 8.0 -> "#FACC15" // Amarillo fuerte
            grade < 10.0 -> "#FB923C" // Naranja
            grade < 13.0 -> "#EA580C" // Naranja oscuro / Rojo claro
            grade <= 17.0 -> "#DC2626" // Rojo intenso
            else -> "#7F1D1D"        // Rojo muy oscuro / Granate oscuro (> 17%)
        }
    }

    /**
     * Color para telemetría de texto sobre fondo oscuro (evita texto negro sobre fondo negro)
     */
    fun getTelemetryColor(grade: Double): Int {
        return if (grade > 17.0 && scheme == 0) {
            Color.WHITE
        } else {
            Color.parseColor(getColorHex(grade))
        }
    }
}
