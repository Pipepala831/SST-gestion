package com.example.antenacoveragemap.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.antenacoveragemap.R
import com.example.antenacoveragemap.model.Antenna
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

/**
 * Pantalla principal que muestra el mapa con las zonas de cobertura de antenas 5G
 */
@Composable
fun MapScreen() {
    // Coordenadas de la Plaza de Bolívar en Bogotá
    val plazaBolivar = LatLng(4.597972, -74.076097)

    // Estado para las antenas posicionadas
    var antennas by remember { mutableStateOf(listOf<Antenna>()) }
    var antennaCounter by remember { mutableStateOf(1) }

    // Estado de la cámara del mapa
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(plazaBolivar, 14f)
    }

    // Propiedades del mapa
    val uiSettings by remember {
        mutableStateOf(
            MapUiSettings(
                zoomControlsEnabled = false, // Deshabilitamos los controles predeterminados
                rotationGesturesEnabled = true,
                tiltGesturesEnabled = true,
                zoomGesturesEnabled = true
            )
        )
    }

    val mapProperties by remember {
        mutableStateOf(
            MapProperties(
                mapType = MapType.NORMAL,
                isMyLocationEnabled = false
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Mapa de Google
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = mapProperties,
            uiSettings = uiSettings,
            onMapLongClick = { latLng ->
                // Agregar nueva antena al hacer long click
                val newAntenna = Antenna(
                    id = antennaCounter,
                    position = latLng
                )
                antennas = antennas + newAntenna
                antennaCounter++
            }
        ) {
            // Dibujar las antenas y sus zonas de cobertura
            antennas.forEach { antenna ->
                // Marcador de la antena
                Marker(
                    state = MarkerState(position = antenna.position),
                    title = antenna.title
                )

                // Círculo naranja - Banda baja (1500m)
                Circle(
                    center = antenna.position,
                    radius = Antenna.LOW_BAND_RADIUS,
                    fillColor = Color(Antenna.LOW_BAND_COLOR),
                    strokeColor = Color(Antenna.BORDER_COLOR),
                    strokeWidth = Antenna.BORDER_WIDTH
                )

                // Círculo amarillo - Banda media (1000m)
                Circle(
                    center = antenna.position,
                    radius = Antenna.MID_BAND_RADIUS,
                    fillColor = Color(Antenna.MID_BAND_COLOR),
                    strokeColor = Color(Antenna.BORDER_COLOR),
                    strokeWidth = Antenna.BORDER_WIDTH
                )

                // Círculo verde - Banda alta (500m)
                Circle(
                    center = antenna.position,
                    radius = Antenna.HIGH_BAND_RADIUS,
                    fillColor = Color(Antenna.HIGH_BAND_COLOR),
                    strokeColor = Color(Antenna.BORDER_COLOR),
                    strokeWidth = Antenna.BORDER_WIDTH
                )
            }
        }

        // Botón de Reiniciar (arriba a la derecha)
        FloatingActionButton(
            onClick = {
                // Limpiar todas las antenas y reiniciar el contador
                antennas = emptyList()
                antennaCounter = 1
            },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = stringResource(R.string.reset_button),
                tint = Color.White
            )
        }

        // Controles de zoom personalizados (parte inferior)
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Botón de Zoom In
            FloatingActionButton(
                onClick = {
                    val currentZoom = cameraPositionState.position.zoom
                    cameraPositionState.move(
                        com.google.android.gms.maps.CameraUpdateFactory.zoomTo(currentZoom + 1f)
                    )
                },
                modifier = Modifier.size(48.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.zoom_in)
                )
            }

            // Botón de Zoom Out
            FloatingActionButton(
                onClick = {
                    val currentZoom = cameraPositionState.position.zoom
                    cameraPositionState.move(
                        com.google.android.gms.maps.CameraUpdateFactory.zoomTo(currentZoom - 1f)
                    )
                },
                modifier = Modifier.size(48.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp
                )
            ) {
                Text(
                    text = "−",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}
