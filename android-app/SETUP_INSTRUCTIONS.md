# 📱 Instrucciones de Configuración - Ejercicio 1

Guía paso a paso para configurar y ejecutar la aplicación de mapas.

## 🎯 Objetivo del Ejercicio

Crear una aplicación Android con Jetpack Compose que:
- ✅ Tenga un botón para lanzar una pantalla de mapas
- ✅ Habilite gestures y controles de zoom
- ✅ Cargue ubicaciones desde un archivo JSON
- ✅ Muestre marcadores con íconos personalizados
- ✅ Muestre información al tocar cada marcador

## 📋 Requisitos Previos

### Software Necesario

1. **Android Studio** (Hedgehog 2023.1.1 o superior)
   - Descargar de: https://developer.android.com/studio

2. **JDK 17**
   - Viene incluido con Android Studio
   - Verificar: `File > Project Structure > SDK Location`

3. **Android SDK**
   - API Level 34 (Android 14)
   - Instalar desde: `Tools > SDK Manager`

4. **Dispositivo de Prueba**
   - Emulador Android (recomendado: Pixel 6 con API 34)
   - O dispositivo físico con USB debugging habilitado

### Cuenta de Google Cloud

- Necesitas una cuenta de Google para obtener la API Key de Maps
- No requiere tarjeta de crédito para el uso básico
- Incluye créditos gratuitos mensuales

## 🔑 Paso 1: Obtener Google Maps API Key

### 1.1 Crear Proyecto en Google Cloud

1. Ve a [Google Cloud Console](https://console.cloud.google.com/)
2. Inicia sesión con tu cuenta de Google
3. Click en el selector de proyectos (arriba a la izquierda)
4. Click en **"Nuevo Proyecto"**
5. Nombre del proyecto: `SST-Gestion-Maps` (o el que prefieras)
6. Click en **"Crear"**

### 1.2 Habilitar Maps SDK for Android

1. En el menú lateral, ve a **"APIs y servicios" > "Biblioteca"**
2. Busca: `Maps SDK for Android`
3. Click en el resultado
4. Click en **"Habilitar"**
5. Espera unos segundos a que se active

### 1.3 Crear API Key

1. Ve a **"APIs y servicios" > "Credenciales"**
2. Click en **"Crear credenciales"**
3. Selecciona **"Clave de API"**
4. Se creará la API Key - **CÓPIALA**
5. (Opcional) Click en **"Restringir clave"**

### 1.4 Restringir API Key (Recomendado)

1. En **"Restricciones de aplicación"**, selecciona **"Aplicaciones de Android"**
2. Click en **"Agregar un nombre de paquete y huella digital"**
3. Nombre del paquete: `com.example.sst`
4. Huella SHA-1: (Obtener con el comando abajo)
5. Click en **"Guardar"**

**Obtener SHA-1 (Debug):**
```bash
# En la carpeta del proyecto:
./gradlew signingReport

# O manualmente:
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

## 📂 Paso 2: Configurar el Proyecto

### 2.1 Abrir el Proyecto en Android Studio

1. Abre Android Studio
2. Selecciona **"Open"**
3. Navega a la carpeta `android-app`
4. Click en **"OK"**
5. Espera a que Gradle sincronice (puede tardar varios minutos la primera vez)

### 2.2 Configurar local.properties

1. En la raíz del proyecto, crea el archivo `local.properties`
   ```bash
   # Desde la terminal de Android Studio:
   cp local.properties.example local.properties
   ```

2. Edita `local.properties`:
   ```properties
   # Ruta de tu Android SDK (usualmente detectada automáticamente)
   sdk.dir=/Users/TU_USUARIO/Library/Android/sdk

   # Windows:
   # sdk.dir=C\:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk

   # Linux:
   # sdk.dir=/home/TU_USUARIO/Android/Sdk

   # Google Maps API Key (la que copiaste antes)
   MAPS_API_KEY=AIzaSyXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
   ```

3. Guarda el archivo

### 2.3 Verificar Archivos Importantes

Asegúrate de que estos archivos existan:

```
✅ app/src/main/AndroidManifest.xml
✅ app/src/main/assets/locations.json
✅ app/build.gradle.kts
✅ build.gradle.kts
✅ settings.gradle.kts
✅ local.properties
```

## 🔨 Paso 3: Compilar el Proyecto

### 3.1 Sincronizar Gradle

1. En Android Studio, click en **"File" > "Sync Project with Gradle Files"**
2. Espera a que termine (barra de progreso abajo)
3. Verifica que no haya errores en la pestaña **"Build"**

### 3.2 Resolver Problemas Comunes

**Error: SDK location not found**
- Verifica `local.properties` y la ruta del SDK

**Error: Failed to resolve dependencies**
- Verifica tu conexión a Internet
- Click en **"File" > "Invalidate Caches"** y reinicia

**Error: Unsupported Java version**
- Ve a **"File" > "Project Structure" > "SDK Location"**
- Asegúrate de usar JDK 17

## 📱 Paso 4: Ejecutar la Aplicación

### 4.1 Configurar Emulador (Si no tienes dispositivo físico)

1. Click en **"Device Manager"** (en la barra lateral derecha)
2. Click en **"Create Device"**
3. Selecciona **"Pixel 6"** > **"Next"**
4. Descarga e instala **"API 34 (Android 14)"** si no lo tienes
5. Selecciona el sistema descargado > **"Next"**
6. Nombre: `Pixel_6_API_34` > **"Finish"**
7. Click en ▶️ para iniciar el emulador

### 4.2 Ejecutar en Emulador/Dispositivo

1. Selecciona tu dispositivo en el dropdown (arriba al centro)
2. Click en el botón **"Run"** ▶️ (o presiona `Shift + F10`)
3. Espera a que compile e instale
4. La aplicación se abrirá automáticamente

### 4.3 Probar la Aplicación

1. **Pantalla Home:**
   - Deberías ver el título y un botón azul
   - Click en **"Abrir Mapa de Bogotá"**

2. **Pantalla Map:**
   - Debe aparecer el mapa centrado en Bogotá
   - Verifica que aparezcan 12 marcadores de colores
   - Toca un marcador para ver la información
   - Prueba los gestos:
     - Pellizcar para zoom
     - Arrastrar para mover
     - Dos dedos para rotar

## ✅ Verificación de Requisitos del Ejercicio

Marca cada punto cuando lo verifiques:

- [ ] **Botón para lanzar mapa:** HomeScreen tiene botón funcional
- [ ] **Gestures habilitados:**
  - [ ] Zoom con pellizco funciona
  - [ ] Rotación con dos dedos funciona
  - [ ] Inclinación funciona
  - [ ] Desplazamiento funciona
- [ ] **Botones de zoom:** Botones +/- visibles y funcionando
- [ ] **Carga desde JSON:** 12 ubicaciones cargadas desde `locations.json`
- [ ] **Marcadores personalizados:** Colores diferentes por categoría
- [ ] **Información de lugares:** Card con detalles al tocar marcador
- [ ] **Estructura organizada:**
  - [ ] Carpeta `navigation/`
  - [ ] Carpeta `screens/`
  - [ ] Carpeta `data/models/`
  - [ ] Carpeta `utils/`
- [ ] **MainActivity limpia:** Solo configuración básica

## 📊 Estructura del Código

### Archivos Clave

| Archivo | Propósito | Líneas aprox. |
|---------|-----------|---------------|
| `MainActivity.kt` | Activity principal (limpia) | 25 |
| `Navigation.kt` | Sistema de navegación | 40 |
| `HomeScreen.kt` | Pantalla inicial con botón | 110 |
| `MapScreen.kt` | Pantalla del mapa | 250 |
| `Location.kt` | Modelo de datos | 20 |
| `LocationLoader.kt` | Carga de JSON | 30 |
| `Theme.kt` | Tema de la app | 100 |
| `locations.json` | Datos de lugares | 150 |

### Componentes Principales

**1. Navigation (Navigation.kt)**
```kotlin
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Map : Screen("map")
}

@Composable
fun AppNavigation() { ... }
```

**2. HomeScreen (HomeScreen.kt)**
```kotlin
@Composable
fun HomeScreen(onNavigateToMap: () -> Unit) {
    // Scaffold con TopBar
    // Columna centrada
    // Botón para navegar al mapa
}
```

**3. MapScreen (MapScreen.kt)**
```kotlin
@Composable
fun MapScreen(onBack: () -> Unit) {
    // Cargar ubicaciones desde JSON
    // GoogleMap con configuración de gestures
    // Marcadores personalizados
    // Card de información
}
```

## 🎨 Personalización (Opcional)

### Cambiar Colores de Marcadores

Edita `MapScreen.kt`, función `getMarkerColorByCategory()`:

```kotlin
private fun getMarkerColorByCategory(category: String): Float {
    return when (category) {
        "Turístico" -> BitmapDescriptorFactory.HUE_AZURE // Cambiar color
        // ... otros
    }
}
```

### Agregar Más Ubicaciones

Edita `app/src/main/assets/locations.json`:

```json
{
  "id": 13,
  "name": "Nuevo Lugar",
  "description": "Descripción...",
  "latitude": 4.6234,
  "longitude": -74.0645,
  "category": "Turístico",
  "rating": 4.5
}
```

### Cambiar Tema

Edita `ui/theme/Theme.kt`, modifica los colores en `LightColorScheme`:

```kotlin
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF009688), // Cambiar color primario
    // ...
)
```

## 🐛 Problemas y Soluciones

### El mapa aparece en blanco

**Problema:** API Key incorrecta o no configurada
**Solución:**
1. Verifica `local.properties`
2. Revisa que la API Key esté en Google Cloud Console
3. Asegúrate de que Maps SDK for Android esté habilitado
4. Espera 5-10 minutos si acabas de crear la API Key

### Los marcadores no aparecen

**Problema:** Error al cargar `locations.json`
**Solución:**
1. Verifica que el archivo esté en `app/src/main/assets/`
2. Revisa el formato JSON (usa un validador online)
3. Mira los logs: `Logcat` > filtra por `LocationLoader`

### Error de compilación con Compose

**Problema:** Versiones incompatibles
**Solución:**
1. Verifica `build.gradle.kts` (app):
   ```kotlin
   composeOptions {
       kotlinCompilerExtensionVersion = "1.5.4"
   }
   ```
2. Sincroniza Gradle de nuevo

### La aplicación se cierra al abrir el mapa

**Problema:** Permisos faltantes o error en la API Key
**Solución:**
1. Revisa `Logcat` para ver el error exacto
2. Verifica `AndroidManifest.xml`:
   ```xml
   <uses-permission android:name="android.permission.INTERNET" />
   ```
3. Reinstala la aplicación

## 📝 Entrega del Ejercicio

### Checklist de Entrega

- [ ] Código fuente completo
- [ ] `README.md` con instrucciones
- [ ] `locations.json` con al menos 12 ubicaciones
- [ ] Screenshots de:
  - [ ] HomeScreen
  - [ ] MapScreen con marcadores
  - [ ] Info window de un marcador
  - [ ] Estructura de carpetas del proyecto
- [ ] Video corto (opcional) mostrando:
  - [ ] Navegación al mapa
  - [ ] Interacción con marcadores
  - [ ] Uso de gestures

### Formato de Entrega

```
Ejercicio1-Mapas/
├── android-app/              # Proyecto completo
├── screenshots/
│   ├── home_screen.png
│   ├── map_screen.png
│   ├── marker_info.png
│   └── project_structure.png
├── README.md
└── demo_video.mp4 (opcional)
```

## 📚 Recursos Adicionales

- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Google Maps Compose](https://github.com/googlemaps/android-maps-compose)
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [Material Design 3](https://m3.material.io/)
- [Kotlin Docs](https://kotlinlang.org/docs/home.html)

## 💡 Tips para el Desarrollo

1. **Usa Logcat:** Para depurar, siempre revisa los logs
2. **Hot Reload:** Compose permite ver cambios en vivo
3. **Preview:** Usa `@Preview` para ver componentes sin ejecutar
4. **Git:** Haz commits frecuentes
5. **Comentarios:** Documenta tu código para futura referencia

---

¿Tienes problemas? Revisa la sección de **Problemas y Soluciones** o consulta con el profesor.

**¡Buena suerte con tu ejercicio! 🚀**
