package com.example.sst.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sst.R
import com.example.sst.data.models.Location
import com.example.sst.utils.LocationLoader
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

/**
 * Pantalla del mapa que muestra los lugares de interés de Bogotá
 *
 * Características:
 * - Carga ubicaciones desde el archivo JSON
 * - Muestra marcadores personalizados por categoría
 * - Permite interacción con gestos táctiles
 * - Controles de zoom habilitados
 * - Ventanas de información al tocar los marcadores
 *
 * @param onBack Callback para regresar a la pantalla anterior
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val locations = remember { LocationLoader.loadLocations(context) }

    // Posición inicial del mapa centrada en Bogotá
    val bogotaCenter = LatLng(4.6097, -74.0817)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(bogotaCenter, 11.5f)
    }

    // Estado para controlar la ubicación seleccionada
    var selectedLocation by remember { mutableStateOf<Location?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.map_title),
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Mapa de Google
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(
                    // Habilitar gestos táctiles
                    isMyLocationEnabled = false,
                    mapType = MapType.NORMAL
                ),
                uiSettings = MapUiSettings(
                    // Habilitar controles de zoom
                    zoomControlsEnabled = true,
                    zoomGesturesEnabled = true,
                    // Habilitar otros gestos
                    scrollGesturesEnabled = true,
                    tiltGesturesEnabled = true,
                    rotationGesturesEnabled = true,
                    // Otros controles
                    compassEnabled = true,
                    mapToolbarEnabled = true
                )
            ) {
                // Agregar marcadores para cada ubicación
                locations.forEach { location ->
                    val position = LatLng(location.latitude, location.longitude)

                    // Color del marcador según la categoría
                    val markerColor = getMarkerColorByCategory(location.category)

                    Marker(
                        state = MarkerState(position = position),
                        title = location.name,
                        snippet = "${location.category} - ⭐ ${location.rating}",
                        icon = BitmapDescriptorFactory.defaultMarker(markerColor),
                        onClick = {
                            selectedLocation = location
                            false // false = mostrar ventana de información por defecto
                        }
                    )
                }
            }

            // Card de información de la ubicación seleccionada
            selectedLocation?.let { location ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        // Nombre del lugar
                        Text(
                            text = location.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Categoría y calificación
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Chip de categoría
                            Surface(
                                color = getCategoryColor(location.category),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = location.category,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White
                                )
                            }

                            // Calificación
                            Text(
                                text = "⭐ ${location.rating}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Descripción
                        Text(
                            text = location.description,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Botón para cerrar
                        TextButton(
                            onClick = { selectedLocation = null },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Cerrar")
                        }
                    }
                }
            }
        }
    }
}

/**
 * Obtiene el color del marcador según la categoría del lugar
 *
 * @param category Categoría del lugar
 * @return Valor de color para BitmapDescriptorFactory
 */
private fun getMarkerColorByCategory(category: String): Float {
    return when (category) {
        "Turístico" -> BitmapDescriptorFactory.HUE_RED
        "Histórico" -> BitmapDescriptorFactory.HUE_ORANGE
        "Museo" -> BitmapDescriptorFactory.HUE_VIOLET
        "Parque" -> BitmapDescriptorFactory.HUE_GREEN
        "Barrio" -> BitmapDescriptorFactory.HUE_BLUE
        "Entretenimiento" -> BitmapDescriptorFactory.HUE_MAGENTA
        else -> BitmapDescriptorFactory.HUE_CYAN
    }
}

/**
 * Obtiene el color de la categoría para el chip
 *
 * @param category Categoría del lugar
 * @return Color para el chip de categoría
 */
private fun getCategoryColor(category: String): Color {
    return when (category) {
        "Turístico" -> Color(0xFFE53935)
        "Histórico" -> Color(0xFFFB8C00)
        "Museo" -> Color(0xFF8E24AA)
        "Parque" -> Color(0xFF43A047)
        "Barrio" -> Color(0xFF1E88E5)
        "Entretenimiento" -> Color(0xFFD81B60)
        else -> Color(0xFF00ACC1)
    }
}
