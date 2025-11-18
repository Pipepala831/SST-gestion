package com.example.maproute

import android.content.Context
import android.location.Address
import android.location.Geocoder
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.Locale

class GeocoderHelper(private val context: Context) {

    private val geocoder = Geocoder(context, Locale.getDefault())

    /**
     * Convierte una dirección de texto en coordenadas LatLng
     * @param locationName El nombre o dirección de la ubicación
     * @return LatLng si se encuentra la ubicación, null en caso contrario
     */
    suspend fun getLocationFromAddress(locationName: String): LatLng? = withContext(Dispatchers.IO) {
        if (locationName.isBlank()) return@withContext null

        try {
            @Suppress("DEPRECATION")
            val addresses: List<Address>? = geocoder.getFromLocationName(locationName, 1)

            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]
                return@withContext LatLng(address.latitude, address.longitude)
            }
        } catch (e: IOException) {
            e.printStackTrace()
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
        }

        return@withContext null
    }

    /**
     * Convierte coordenadas en una dirección de texto
     * @param latLng Las coordenadas
     * @return La dirección como String, o null si no se encuentra
     */
    suspend fun getAddressFromLocation(latLng: LatLng): String? = withContext(Dispatchers.IO) {
        try {
            @Suppress("DEPRECATION")
            val addresses: List<Address>? = geocoder.getFromLocation(
                latLng.latitude,
                latLng.longitude,
                1
            )

            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]
                return@withContext address.getAddressLine(0) ?: buildAddressString(address)
            }
        } catch (e: IOException) {
            e.printStackTrace()
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
        }

        return@withContext null
    }

    private fun buildAddressString(address: Address): String {
        val builder = StringBuilder()

        address.thoroughfare?.let { builder.append(it) }
        address.subThoroughfare?.let {
            if (builder.isNotEmpty()) builder.append(" ")
            builder.append(it)
        }
        address.locality?.let {
            if (builder.isNotEmpty()) builder.append(", ")
            builder.append(it)
        }
        address.adminArea?.let {
            if (builder.isNotEmpty()) builder.append(", ")
            builder.append(it)
        }
        address.countryName?.let {
            if (builder.isNotEmpty()) builder.append(", ")
            builder.append(it)
        }

        return builder.toString()
    }
}
