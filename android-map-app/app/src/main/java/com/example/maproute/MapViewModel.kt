package com.example.maproute

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MapState(
    val originText: String = "",
    val destinationText: String = "",
    val originLocation: LatLng? = null,
    val destinationLocation: LatLng? = null,
    val routePolyline: List<LatLng> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class MapViewModel(application: Application) : AndroidViewModel(application) {
    private val _mapState = MutableStateFlow(MapState())
    val mapState: StateFlow<MapState> = _mapState.asStateFlow()

    private val geocoderHelper = GeocoderHelper(application)
    private val routeHelper = RouteHelper()

    fun updateOriginText(text: String) {
        _mapState.value = _mapState.value.copy(originText = text, errorMessage = null)
    }

    fun updateDestinationText(text: String) {
        _mapState.value = _mapState.value.copy(destinationText = text, errorMessage = null)
    }

    fun searchLocations() {
        val origin = _mapState.value.originText
        val destination = _mapState.value.destinationText

        if (origin.isBlank() || destination.isBlank()) {
            _mapState.value = _mapState.value.copy(
                errorMessage = "Por favor ingrese origen y destino"
            )
            return
        }

        viewModelScope.launch {
            _mapState.value = _mapState.value.copy(isLoading = true, errorMessage = null)

            try {
                // Geocode origin
                val originLatLng = geocoderHelper.getLocationFromAddress(origin)
                if (originLatLng == null) {
                    _mapState.value = _mapState.value.copy(
                        isLoading = false,
                        errorMessage = "No se encontró la ubicación de origen"
                    )
                    return@launch
                }

                // Geocode destination
                val destinationLatLng = geocoderHelper.getLocationFromAddress(destination)
                if (destinationLatLng == null) {
                    _mapState.value = _mapState.value.copy(
                        isLoading = false,
                        errorMessage = "No se encontró la ubicación de destino"
                    )
                    return@launch
                }

                _mapState.value = _mapState.value.copy(
                    originLocation = originLatLng,
                    destinationLocation = destinationLatLng
                )

                // Get route
                val route = routeHelper.getRoute(originLatLng, destinationLatLng)
                _mapState.value = _mapState.value.copy(
                    routePolyline = route,
                    isLoading = false
                )

            } catch (e: Exception) {
                _mapState.value = _mapState.value.copy(
                    isLoading = false,
                    errorMessage = "Error: ${e.message}"
                )
            }
        }
    }

    fun clearMap() {
        _mapState.value = MapState()
    }
}
