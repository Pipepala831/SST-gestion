# MapRoute - Aplicación Android de Rutas con Google Maps

Aplicación Android desarrollada con **Jetpack Compose** que permite a los usuarios especificar ubicaciones de origen y destino mediante campos de texto, convertirlas en coordenadas geográficas usando **Geocoder**, y visualizar ambas ubicaciones con marcadores en **Google Maps**, trazando una ruta entre ellas.

## Características

- ✅ Interfaz moderna con Jetpack Compose
- ✅ Dos campos de texto para ingresar origen y destino
- ✅ Conversión de direcciones a coordenadas usando Geocoder
- ✅ Visualización de ubicaciones en Google Maps
- ✅ Marcadores diferenciados (verde para origen, rojo para destino)
- ✅ Trazado de ruta entre origen y destino
- ✅ Botón para limpiar la selección y el mapa
- ✅ Manejo de errores y estados de carga
- ✅ Diseño responsive con Material Design 3

## Requisitos Previos

- **Android Studio** Hedgehog (2023.1.1) o superior
- **JDK** 17 o superior
- **Android SDK** con API Level 24 (Android 7.0) o superior
- **Google Maps API Key** (ver instrucciones abajo)

## Configuración Inicial

### 1. Clonar el Repositorio

```bash
git clone <url-del-repositorio>
cd android-map-app
```

### 2. Obtener Google Maps API Key

1. Ve a [Google Cloud Console](https://console.cloud.google.com/)
2. Crea un nuevo proyecto o selecciona uno existente
3. Habilita las siguientes APIs:
   - **Maps SDK for Android**
   - **Geocoding API**
   - **Directions API** (opcional, para rutas reales)
4. Ve a "Credenciales" y crea una API Key
5. (Recomendado) Restringe la API Key:
   - Tipo: Aplicaciones Android
   - Agrega el nombre del paquete: `com.example.maproute`
   - Agrega tu huella SHA-1 del certificado de firma

### 3. Configurar la API Key

Edita el archivo `local.properties` en la raíz del proyecto y agrega tu API key:

```properties
sdk.dir=/ruta/a/tu/android-sdk
MAPS_API_KEY=TU_API_KEY_AQUI
```

**IMPORTANTE**: El archivo `local.properties` está en `.gitignore` y no se subirá al repositorio por seguridad.

### 4. Configurar Android SDK

Si es necesario, actualiza la ruta del SDK en `local.properties`:

```properties
sdk.dir=/ruta/a/tu/Android/Sdk
```

En Linux/Mac típicamente: `~/Android/Sdk`
En Windows típicamente: `C\:\\Users\\TuUsuario\\AppData\\Local\\Android\\Sdk`

## Estructura del Proyecto

```
android-map-app/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/maproute/
│   │       │   ├── MainActivity.kt           # Actividad principal
│   │       │   ├── MapScreen.kt             # UI con Jetpack Compose
│   │       │   ├── MapViewModel.kt          # ViewModel para estado
│   │       │   ├── GeocoderHelper.kt        # Conversión de direcciones
│   │       │   └── RouteHelper.kt           # Trazado de rutas
│   │       ├── res/
│   │       │   └── values/
│   │       │       ├── strings.xml          # Textos de la app
│   │       │       └── themes.xml           # Temas
│   │       └── AndroidManifest.xml          # Manifiesto
│   └── build.gradle.kts                     # Configuración del módulo
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle.kts                         # Configuración del proyecto
├── settings.gradle.kts
└── README.md
```

## Componentes Principales

### MainActivity.kt
Actividad principal que:
- Solicita permisos de ubicación
- Configura el tema de Material Design
- Inicializa el ViewModel
- Renderiza MapScreen

### MapScreen.kt
Pantalla principal con Jetpack Compose que incluye:
- Dos `OutlinedTextField` para origen y destino
- Botón "Buscar Ruta" para geocodificar y trazar
- Botón "Limpiar" para resetear el mapa
- `GoogleMap` composable con marcadores y polilínea
- Manejo de estados de carga y errores

### MapViewModel.kt
ViewModel que gestiona:
- Estado de la aplicación (origen, destino, ubicaciones, ruta)
- Lógica de negocio
- Coordinación entre GeocoderHelper y RouteHelper

### GeocoderHelper.kt
Utilidad para:
- Convertir direcciones de texto a coordenadas (LatLng)
- Convertir coordenadas a direcciones
- Manejo de errores de geocodificación

### RouteHelper.kt
Utilidad para:
- Generar rutas entre dos puntos
- Decodificar polylines de Google Directions API
- Implementación de ruta simulada (para desarrollo)

## Compilar y Ejecutar

### Opción 1: Android Studio

1. Abre el proyecto en Android Studio
2. Espera a que Gradle sincronice
3. Conecta un dispositivo Android o inicia un emulador
4. Haz clic en "Run" (▶️) o presiona `Shift+F10`

### Opción 2: Línea de Comandos

```bash
# Compilar el proyecto
./gradlew build

# Instalar en dispositivo conectado
./gradlew installDebug

# Compilar APK de debug
./gradlew assembleDebug
# El APK estará en: app/build/outputs/apk/debug/app-debug.apk
```

## Uso de la Aplicación

1. **Ingresar Origen**: Escribe una dirección o lugar en el campo "Ubicación de origen"
   - Ejemplo: "Plaza de Bolívar, Bogotá"

2. **Ingresar Destino**: Escribe una dirección o lugar en el campo "Ubicación de destino"
   - Ejemplo: "Aeropuerto El Dorado, Bogotá"

3. **Buscar Ruta**: Presiona el botón "Buscar Ruta"
   - La app convertirá las direcciones a coordenadas
   - Mostrará marcadores en el mapa
   - Trazará una ruta entre los dos puntos

4. **Limpiar**: Presiona el botón "Limpiar" para resetear todo

## Permisos

La aplicación requiere los siguientes permisos (declarados en `AndroidManifest.xml`):

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

Los permisos de ubicación se solicitan en tiempo de ejecución.

## Dependencias Principales

- **Jetpack Compose**: UI moderna y declarativa
- **Google Maps Compose**: Integración de Maps con Compose
- **Material Design 3**: Componentes de UI
- **Kotlin Coroutines**: Programación asíncrona
- **OkHttp**: Cliente HTTP (para Directions API)
- **Gson**: Parseo de JSON

Ver archivo `app/build.gradle.kts` para versiones específicas.

## Notas Técnicas

### Geocoding

La aplicación usa `Geocoder` de Android para convertir direcciones en coordenadas. Funciona sin necesidad de API key adicional, pero requiere conexión a internet.

### Trazado de Rutas

Actualmente implementa dos modos:

1. **Modo Simulado** (por defecto): Crea una ruta interpolada entre origen y destino
2. **Modo API** (comentado): Usa Google Directions API para rutas reales

Para usar rutas reales:
1. Habilita Directions API en Google Cloud Console
2. En `RouteHelper.kt`, descomenta el método `getRouteFromDirectionsAPI`
3. Actualiza la implementación de `getRoute()` para usar el método de la API

### Manejo de Errores

La app maneja los siguientes escenarios:
- Ubicación no encontrada
- Falta de conexión a internet
- Permisos denegados
- Errores de geocodificación

## Personalización

### Cambiar Ubicación Inicial del Mapa

Edita `MapScreen.kt`:

```kotlin
val defaultLocation = LatLng(4.6097, -74.0817) // Bogotá, Colombia
```

### Cambiar Colores de Marcadores

En `MapScreen.kt`:

```kotlin
// Origen (verde)
icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)

// Destino (rojo)
icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)
```

### Cambiar Color de la Ruta

En `MapScreen.kt`:

```kotlin
Polyline(
    points = mapState.routePolyline,
    color = Color(0xFF2196F3), // Azul
    width = 10f
)
```

## Problemas Comunes

### Error: "API key not found"

**Solución**: Verifica que hayas configurado `MAPS_API_KEY` en `local.properties`

### Error: "This app won't run unless you update Google Play services"

**Solución**: Actualiza Google Play Services en tu dispositivo/emulador

### Geocoding no funciona

**Solución**:
- Verifica conexión a internet
- Asegúrate de que Geocoding API esté habilitada en Google Cloud Console
- Revisa que la API key no tenga restricciones que bloqueen Geocoding API

### La ruta no se muestra

**Solución**:
- Si usas modo API, verifica que Directions API esté habilitada
- Revisa los logs de Android para ver errores específicos

## Mejoras Futuras

- [ ] Agregar navegación paso a paso
- [ ] Mostrar distancia y tiempo estimado
- [ ] Permitir selección de modo de transporte (auto, bicicleta, caminando)
- [ ] Guardar ubicaciones favoritas
- [ ] Historial de búsquedas
- [ ] Soporte para múltiples paradas intermedias
- [ ] Mapa offline con cache
- [ ] Compartir rutas

## Licencia

Este proyecto es un ejemplo educativo y está disponible para uso libre.

## Contacto

Para preguntas o sugerencias, por favor abre un issue en el repositorio.

---

Desarrollado con ❤️ usando Jetpack Compose y Google Maps
