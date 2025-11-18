package com.example.antenacoveragemap.model

import com.google.android.gms.maps.model.LatLng

/**
 * Modelo de datos para representar una antena 5G con sus zonas de cobertura
 */
data class Antenna(
    val id: Int,
    val position: LatLng,
    val title: String = "Antena $id"
) {
    companion object {
        // Radio de cobertura de cada banda en metros
        const val HIGH_BAND_RADIUS = 500.0  // Verde - Banda alta
        const val MID_BAND_RADIUS = 1000.0   // Amarillo - Banda media
        const val LOW_BAND_RADIUS = 1500.0   // Naranja - Banda baja

        // Colores para las zonas de cobertura (ARGB)
        const val HIGH_BAND_COLOR = 0x5000FF00  // Verde con 31% de transparencia
        const val MID_BAND_COLOR = 0x50FFFF00   // Amarillo con 31% de transparencia
        const val LOW_BAND_COLOR = 0x50FF8100   // Naranja con 31% de transparencia
        const val BORDER_COLOR = 0xFF000000.toInt()  // Negro sin transparencia

        // Ancho del borde en píxeles
        const val BORDER_WIDTH = 4f
    }
}
