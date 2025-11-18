# 📄 Resumen de Archivos Importantes

Este documento muestra los archivos clave del proyecto y su contenido.

## 🔧 Configuración del Proyecto

### 1. AndroidManifest.xml
**Ubicación:** `app/src/main/AndroidManifest.xml`

**Puntos Clave:**
```xml
<!-- Permisos necesarios -->
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

<!-- API Key de Google Maps -->
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />
```

**Función:** Define permisos, configura la API Key de Maps y declara la MainActivity.

---

### 2. build.gradle.kts (App Level)
**Ubicación:** `app/build.gradle.kts`

**Dependencias Importantes:**
```kotlin
// Compose
implementation("androidx.compose.material3:material3")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.6")

// Google Maps
implementation("com.google.android.gms:play-services-maps:18.2.0")
implementation("com.google.maps.android:maps-compose:4.3.0")

// JSON
implementation("com.google.code.gson:gson:2.10.1")
```

**Configuración de Compose:**
```kotlin
buildFeatures {
    compose = true
}

composeOptions {
    kotlinCompilerExtensionVersion = "1.5.4"
}
```

---

### 3. build.gradle.kts (Project Level)
**Ubicación:** `build.gradle.kts`

**Plugins:**
```kotlin
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin") version "2.0.1" apply false
}
```

---

## 📱 Código de la Aplicación

### 4. MainActivity.kt
**Ubicación:** `app/src/main/java/com/example/sst/MainActivity.kt`

**Contenido Completo:**
```kotlin
package com.example.sst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.sst.ui.navigation.AppNavigation
import com.example.sst.ui.theme.SSTGestionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SSTGestionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
```

**¿Por qué está limpia?**
- Solo tiene la configuración mínima necesaria
- Delega la navegación a `AppNavigation()`
- Delega el tema a `SSTGestionTheme`
- No contiene lógica de negocio

---

### 5. Navigation.kt
**Ubicación:** `app/src/main/java/com/example/sst/ui/navigation/Navigation.kt`

**Sistema de Rutas:**
```kotlin
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Map : Screen("map")
}
```

**Configuración de Navegación:**
```kotlin
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.Map.route)
                }
            )
        }

        composable(Screen.Map.route) {
            MapScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
```

**Explicación:**
- `sealed class Screen`: Define las rutas de manera type-safe
- `NavHost`: Configura la navegación entre pantallas
- `startDestination`: Define que Home es la pantalla inicial
- Callbacks `onNavigateToMap` y `onBack` para navegación

---

### 6. HomeScreen.kt
**Ubicación:** `app/src/main/java/com/example/sst/ui/screens/HomeScreen.kt`

**Estructura:**
```kotlin
@Composable
fun HomeScreen(onNavigateToMap: () -> Unit) {
    Scaffold(
        topBar = { /* TopAppBar */ }
    ) { paddingValues ->
        Column {
            // Título
            Text("Lugares de Interés en Bogotá")

            // Descripción
            Text("Explora los lugares más emblemáticos...")

            // Botón principal
            Button(onClick = onNavigateToMap) {
                Icon(Icons.Default.Map)
                Text("Abrir Mapa de Bogotá")
            }

            // Card informativa
            Card { /* Características */ }
        }
    }
}
```

**Componentes Clave:**
- `Scaffold`: Estructura básica con TopBar
- `Button`: Navegación al mapa mediante callback
- `Card`: Información sobre características

---

### 7. MapScreen.kt
**Ubicación:** `app/src/main/java/com/example/sst/ui/screens/MapScreen.kt`

**Carga de Datos:**
```kotlin
val context = LocalContext.current
val locations = remember { LocationLoader.loadLocations(context) }
```

**Configuración del Mapa:**
```kotlin
GoogleMap(
    modifier = Modifier.fillMaxSize(),
    cameraPositionState = cameraPositionState,
    properties = MapProperties(
        mapType = MapType.NORMAL
    ),
    uiSettings = MapUiSettings(
        zoomControlsEnabled = true,        // ✅ Botones de zoom
        zoomGesturesEnabled = true,        // ✅ Pellizcar para zoom
        scrollGesturesEnabled = true,      // ✅ Desplazamiento
        tiltGesturesEnabled = true,        // ✅ Inclinación
        rotationGesturesEnabled = true,    // ✅ Rotación
        compassEnabled = true,
        mapToolbarEnabled = true
    )
)
```

**Marcadores Personalizados:**
```kotlin
locations.forEach { location ->
    val position = LatLng(location.latitude, location.longitude)
    val markerColor = getMarkerColorByCategory(location.category)

    Marker(
        state = MarkerState(position = position),
        title = location.name,
        snippet = "${location.category} - ⭐ ${location.rating}",
        icon = BitmapDescriptorFactory.defaultMarker(markerColor),
        onClick = {
            selectedLocation = location
            false
        }
    )
}
```

**Colores por Categoría:**
```kotlin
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
```

**Card de Información:**
```kotlin
selectedLocation?.let { location ->
    Card {
        Column {
            Text(location.name)              // Nombre
            Surface { Text(location.category) } // Categoría
            Text("⭐ ${location.rating}")    // Calificación
            Text(location.description)       // Descripción
            TextButton(onClick = { selectedLocation = null }) {
                Text("Cerrar")
            }
        }
    }
}
```

---

## 📊 Datos y Modelos

### 8. Location.kt
**Ubicación:** `app/src/main/java/com/example/sst/data/models/Location.kt`

```kotlin
data class Location(
    val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val rating: Double
)
```

**Por qué `data class`:**
- Genera automáticamente `equals()`, `hashCode()`, `toString()`
- Permite desestructuración: `val (id, name) = location`
- Inmutable por defecto (val)

---

### 9. LocationLoader.kt
**Ubicación:** `app/src/main/java/com/example/sst/utils/LocationLoader.kt`

```kotlin
object LocationLoader {
    fun loadLocations(context: Context): List<Location> {
        return try {
            val jsonString = context.assets.open("locations.json")
                .bufferedReader()
                .use { it.readText() }

            val listType = object : TypeToken<List<Location>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }
}
```

**Explicación:**
- `object`: Singleton en Kotlin
- `context.assets.open()`: Accede a la carpeta `assets/`
- `Gson`: Convierte JSON a objetos Kotlin
- `TypeToken`: Preserva información de tipos genéricos
- Manejo de errores: Retorna lista vacía si falla

---

### 10. locations.json
**Ubicación:** `app/src/main/assets/locations.json`

**Estructura de Cada Ubicación:**
```json
{
  "id": 1,
  "name": "Monserrate",
  "description": "Cerro emblemático de Bogotá con iglesia en la cima...",
  "latitude": 4.605833,
  "longitude": -74.055833,
  "category": "Turístico",
  "rating": 4.8
}
```

**Total:** 12 ubicaciones de lugares emblemáticos de Bogotá

**Categorías:**
- Turístico (3)
- Histórico (2)
- Museo (3)
- Parque (3)
- Barrio (1)
- Entretenimiento (1)

---

## 🎨 Tema y Estilos

### 11. Theme.kt
**Ubicación:** `app/src/main/java/com/example/sst/ui/theme/Theme.kt`

**Esquema de Colores (Claro):**
```kotlin
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1976D2),           // Azul
    onPrimary = Color.White,
    primaryContainer = Color(0xFFBBDEFB),
    secondary = Color(0xFFFFA726),         // Naranja
    tertiary = Color(0xFF66BB6A),          // Verde
    background = Color(0xFFFAFAFA),
    surface = Color.White,
    error = Color(0xFFB00020)
)
```

**Función Principal:**
```kotlin
@Composable
fun SSTGestionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
```

---

## 📋 Recursos

### 12. strings.xml
**Ubicación:** `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">SST Gestión</string>
    <string name="home_title">Ejercicio 1 - Mapas</string>
    <string name="btn_open_map">Abrir Mapa de Bogotá</string>
    <string name="map_title">Lugares de Interés en Bogotá</string>
    <string name="category">Categoría</string>
    <string name="rating">Calificación</string>
</resources>
```

---

## 🔑 Configuración Local

### 13. local.properties (Ejemplo)
**Ubicación:** `local.properties`

```properties
sdk.dir=/Users/USUARIO/Library/Android/sdk
MAPS_API_KEY=AIzaSyXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
```

**⚠️ IMPORTANTE:** Este archivo NO se sube a Git (.gitignore)

---

## 📊 Tabla de Resumen

| Archivo | Tipo | Líneas | Función Principal |
|---------|------|--------|-------------------|
| `MainActivity.kt` | Kotlin | 25 | Inicializa la app y tema |
| `Navigation.kt` | Kotlin | 40 | Sistema de navegación |
| `HomeScreen.kt` | Kotlin | 110 | Pantalla inicial |
| `MapScreen.kt` | Kotlin | 250 | Pantalla del mapa con marcadores |
| `Location.kt` | Kotlin | 20 | Modelo de datos |
| `LocationLoader.kt` | Kotlin | 30 | Carga JSON |
| `Theme.kt` | Kotlin | 100 | Tema visual |
| `locations.json` | JSON | 150 | Datos de lugares |
| `AndroidManifest.xml` | XML | 40 | Configuración y permisos |
| `build.gradle.kts` (app) | Kotlin DSL | 100 | Dependencias |
| `strings.xml` | XML | 10 | Textos traducibles |

---

## 🎯 Cumplimiento de Requisitos

### ✅ Estructura Organizada

```
✅ MainActivity limpia (solo configuración básica)
✅ Carpeta navigation/ (sistema de navegación)
✅ Carpeta screens/ (HomeScreen, MapScreen)
✅ Carpeta data/models/ (Location)
✅ Carpeta utils/ (LocationLoader)
✅ Carpeta theme/ (Theme)
```

### ✅ Funcionalidades

```
✅ Botón que lanza pantalla de mapas
✅ Gestures habilitados (zoom, rotación, inclinación)
✅ Botones de zoom (+/-)
✅ Carga desde locations.json
✅ Marcadores con íconos personalizados (colores por categoría)
✅ Información al tocar marcadores (Card con detalles)
```

### ✅ Configuración

```
✅ AndroidManifest.xml con permisos
✅ build.gradle.kts con dependencias de Maps y Compose
✅ API Key de Google Maps configurada
✅ Recursos (strings.xml, themes.xml)
```

---

## 🚀 Flujo de Navegación

```
MainActivity
    ↓
SSTGestionTheme
    ↓
AppNavigation
    ↓
    ├── HomeScreen (inicio)
    │      ↓ (click botón)
    └── MapScreen
           ↓ (click back)
        HomeScreen
```

---

## 📝 Notas Finales

- **Todo el código está comentado** para facilitar la comprensión
- **Estructura modular** permite fácil extensión
- **Separación de responsabilidades** (MV pattern ligero)
- **Material Design 3** para UI moderna
- **Type-safe navigation** con sealed classes
- **Manejo de errores** en carga de JSON
- **Responsive** a cambios de tema (claro/oscuro)

---

¿Necesitas modificar algo? Todos los archivos están organizados de manera lógica y bien documentados.
