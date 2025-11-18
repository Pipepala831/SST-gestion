package com.example.maproute

import com.google.android.gms.maps.model.LatLng
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

class RouteHelper {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val gson = Gson()

    /**
     * Obtiene la ruta entre dos puntos usando Google Directions API
     * NOTA: Esta implementación usa una ruta simple calculada. Para producción,
     * debes usar Google Directions API con tu API key.
     */
    suspend fun getRoute(origin: LatLng, destination: LatLng): List<LatLng> = withContext(Dispatchers.IO) {
        // Para este ejemplo, vamos a crear una ruta simple
        // En producción, deberías usar Google Directions API

        // Opción 1: Ruta directa (línea recta)
        // return@withContext listOf(origin, destination)

        // Opción 2: Ruta con puntos intermedios (simulada)
        return@withContext createSimulatedRoute(origin, destination)

        // Opción 3: Usar Google Directions API (requiere API key)
        // return@withContext getRouteFromDirectionsAPI(origin, destination)
    }

    /**
     * Crea una ruta simulada con puntos intermedios
     */
    private fun createSimulatedRoute(origin: LatLng, destination: LatLng): List<LatLng> {
        val points = mutableListOf<LatLng>()
        val steps = 10 // Número de puntos intermedios

        for (i in 0..steps) {
            val fraction = i.toDouble() / steps
            val lat = origin.latitude + (destination.latitude - origin.latitude) * fraction
            val lng = origin.longitude + (destination.longitude - origin.longitude) * fraction
            points.add(LatLng(lat, lng))
        }

        return points
    }

    /**
     * Obtiene la ruta real usando Google Directions API
     * IMPORTANTE: Necesitas una API key válida en local.properties como MAPS_API_KEY
     * Para usar este método, descomenta el código y agrega tu API key
     */
    @Suppress("unused")
    private suspend fun getRouteFromDirectionsAPI(origin: LatLng, destination: LatLng): List<LatLng> {
        // Nota: Reemplaza YOUR_API_KEY_HERE con tu API key real
        val apiKey = "YOUR_API_KEY_HERE"

        val url = "https://maps.googleapis.com/maps/api/directions/json?" +
                "origin=${origin.latitude},${origin.longitude}" +
                "&destination=${destination.latitude},${destination.longitude}" +
                "&mode=driving" +
                "&key=$apiKey"

        try {
            val request = Request.Builder()
                .url(url)
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string() ?: return emptyList()

            val directionsResponse = gson.fromJson(responseBody, DirectionsResponse::class.java)

            if (directionsResponse.status == "OK" && directionsResponse.routes.isNotEmpty()) {
                val route = directionsResponse.routes[0]
                return decodePolyline(route.overviewPolyline.points)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Si falla, retorna una línea recta
        return listOf(origin, destination)
    }

    /**
     * Decodifica una cadena de polyline codificada de Google
     */
    private fun decodePolyline(encoded: String): List<LatLng> {
        val poly = ArrayList<LatLng>()
        var index = 0
        val len = encoded.length
        var lat = 0
        var lng = 0

        while (index < len) {
            var b: Int
            var shift = 0
            var result = 0
            do {
                b = encoded[index++].code - 63
                result = result or (b and 0x1f shl shift)
                shift += 5
            } while (b >= 0x20)
            val dlat = if (result and 1 != 0) (result shr 1).inv() else result shr 1
            lat += dlat

            shift = 0
            result = 0
            do {
                b = encoded[index++].code - 63
                result = result or (b and 0x1f shl shift)
                shift += 5
            } while (b >= 0x20)
            val dlng = if (result and 1 != 0) (result shr 1).inv() else result shr 1
            lng += dlng

            val latLng = LatLng(
                lat.toDouble() / 1E5,
                lng.toDouble() / 1E5
            )
            poly.add(latLng)
        }

        return poly
    }
}

// Modelos de datos para la respuesta de Google Directions API
data class DirectionsResponse(
    val routes: List<Route>,
    val status: String
)

data class Route(
    @SerializedName("overview_polyline")
    val overviewPolyline: OverviewPolyline,
    val legs: List<Leg>
)

data class OverviewPolyline(
    val points: String
)

data class Leg(
    val distance: Distance,
    val duration: Duration,
    val steps: List<Step>
)

data class Distance(
    val text: String,
    val value: Int
)

data class Duration(
    val text: String,
    val value: Int
)

data class Step(
    @SerializedName("html_instructions")
    val htmlInstructions: String,
    val distance: Distance,
    val duration: Duration
)
