package com.example.maproute

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun MapScreen(viewModel: MapViewModel) {
    val mapState by viewModel.mapState.collectAsState()

    // Camera position state
    val defaultLocation = LatLng(4.6097, -74.0817) // Bogotá, Colombia
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultLocation, 12f)
    }

    // Update camera when locations are set
    LaunchedEffect(mapState.originLocation, mapState.destinationLocation) {
        when {
            mapState.destinationLocation != null -> {
                cameraPositionState.position = CameraPosition.fromLatLngZoom(
                    mapState.destinationLocation!!,
                    13f
                )
            }
            mapState.originLocation != null -> {
                cameraPositionState.position = CameraPosition.fromLatLngZoom(
                    mapState.originLocation!!,
                    13f
                )
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Google Map
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(
                isMyLocationEnabled = false,
                mapType = MapType.NORMAL
            ),
            uiSettings = MapUiSettings(
                zoomControlsEnabled = true,
                myLocationButtonEnabled = false,
                compassEnabled = true
            )
        ) {
            // Origin marker
            mapState.originLocation?.let { origin ->
                Marker(
                    state = MarkerState(position = origin),
                    title = "Origen",
                    snippet = mapState.originText,
                    icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)
                )
            }

            // Destination marker
            mapState.destinationLocation?.let { destination ->
                Marker(
                    state = MarkerState(position = destination),
                    title = "Destino",
                    snippet = mapState.destinationText,
                    icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)
                )
            }

            // Route polyline
            if (mapState.routePolyline.isNotEmpty()) {
                Polyline(
                    points = mapState.routePolyline,
                    color = Color(0xFF2196F3),
                    width = 10f
                )
            }
        }

        // Top controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.TopCenter)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Origin TextField
                    OutlinedTextField(
                        value = mapState.originText,
                        onValueChange = { viewModel.updateOriginText(it) },
                        label = { Text(stringResource(R.string.origin_hint)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )

                    // Destination TextField
                    OutlinedTextField(
                        value = mapState.destinationText,
                        onValueChange = { viewModel.updateDestinationText(it) },
                        label = { Text(stringResource(R.string.destination_hint)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )

                    // Buttons row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Search button
                        Button(
                            onClick = { viewModel.searchLocations() },
                            modifier = Modifier.weight(1f),
                            enabled = !mapState.isLoading
                        ) {
                            if (mapState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.search_button))
                            }
                        }

                        // Clear button
                        OutlinedButton(
                            onClick = { viewModel.clearMap() },
                            modifier = Modifier.weight(1f),
                            enabled = !mapState.isLoading
                        ) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.clear_button))
                        }
                    }

                    // Error message
                    mapState.errorMessage?.let { error ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                text = error,
                                modifier = Modifier.padding(12.dp),
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}
