package com.example.sst.data.models

/**
 * Modelo de datos para representar una ubicación de interés
 *
 * @property id Identificador único de la ubicación
 * @property name Nombre del lugar
 * @property description Descripción detallada del lugar
 * @property latitude Latitud geográfica
 * @property longitude Longitud geográfica
 * @property category Categoría del lugar (Turístico, Histórico, Museo, etc.)
 * @property rating Calificación del lugar (0.0 - 5.0)
 */
data class Location(
    val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val rating: Double
)
