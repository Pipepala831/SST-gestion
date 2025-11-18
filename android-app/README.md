# SST Gestión - Ejercicio 1: Mapas con Jetpack Compose

Aplicación Android que muestra lugares de interés en Bogotá utilizando Google Maps y Jetpack Compose.

## 📋 Características

- ✅ **Jetpack Compose**: UI moderna y declarativa
- ✅ **Google Maps Integration**: Mapa interactivo con marcadores personalizados
- ✅ **Navegación**: Sistema de navegación entre pantallas
- ✅ **Gestures habilitados**: Zoom, rotación, inclinación y desplazamiento
- ✅ **Marcadores personalizados**: Íconos de colores según categoría
- ✅ **Info Windows**: Información detallada al tocar marcadores
- ✅ **Datos desde JSON**: Carga de ubicaciones desde archivo JSON
- ✅ **Material Design 3**: Interfaz moderna siguiendo las guías de Material

## 🏗️ Estructura del Proyecto

```
android-app/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml          # Configuración de la app y permisos
│   │   ├── assets/
│   │   │   └── locations.json           # Datos de lugares de Bogotá
│   │   ├── java/com/example/sst/
│   │   │   ├── MainActivity.kt          # Activity principal (limpia)
│   │   │   ├── data/
│   │   │   │   └── models/
│   │   │   │       └── Location.kt      # Modelo de datos
│   │   │   ├── ui/
│   │   │   │   ├── navigation/
│   │   │   │   │   └── Navigation.kt    # Sistema de navegación
│   │   │   │   ├── screens/
│   │   │   │   │   ├── HomeScreen.kt    # Pantalla inicial
│   │   │   │   │   └── MapScreen.kt     # Pantalla del mapa
│   │   │   │   └── theme/
│   │   │   │       └── Theme.kt         # Tema de la aplicación
│   │   │   └── utils/
│   │   │       └── LocationLoader.kt    # Utilidad para cargar JSON
│   │   └── res/                         # Recursos (strings, themes, etc.)
│   ├── build.gradle.kts                 # Configuración del módulo
│   └── proguard-rules.pro               # Reglas de ofuscación
├── build.gradle.kts                     # Configuración del proyecto
├── settings.gradle.kts                  # Configuración de Gradle
└── local.properties.example             # Ejemplo de configuración local
```

## 🚀 Configuración Inicial

### 1. Requisitos Previos

- Android Studio Hedgehog (2023.1.1) o superior
- JDK 17
- Android SDK API 34
- Cuenta de Google Cloud Platform

### 2. Obtener Google Maps API Key

1. Ve a [Google Cloud Console](https://console.cloud.google.com/)
2. Crea un nuevo proyecto o selecciona uno existente
3. Habilita la **Maps SDK for Android**
4. Ve a **Credenciales** y crea una **API Key**
5. (Opcional) Restringe la API Key a tu aplicación

### 3. Configurar el Proyecto

1. **Clonar o copiar el proyecto**
   ```bash
   cd android-app
   ```

2. **Crear archivo local.properties**
   ```bash
   cp local.properties.example local.properties
   ```

3. **Editar local.properties**
   ```properties
   sdk.dir=/ruta/a/tu/Android/sdk
   MAPS_API_KEY=TU_API_KEY_AQUI
   ```

4. **Sincronizar Gradle**
   - Abre el proyecto en Android Studio
   - Espera a que Gradle sincronice las dependencias
   - Si hay errores, verifica la conexión a Internet y las versiones

### 4. Ejecutar la Aplicación

1. Conecta un dispositivo Android o inicia un emulador
2. Click en **Run** (▶️) o presiona `Shift + F10`
3. La aplicación se instalará y ejecutará

## 📱 Uso de la Aplicación

1. **Pantalla de Inicio**
   - Muestra información sobre la aplicación
   - Botón para abrir el mapa de Bogotá

2. **Pantalla de Mapa**
   - Mapa centrado en Bogotá
   - 12 marcadores de lugares de interés
   - Colores diferentes según categoría:
     - 🔴 Rojo: Turístico
     - 🟠 Naranja: Histórico
     - 🟣 Violeta: Museo
     - 🟢 Verde: Parque
     - 🔵 Azul: Barrio
     - 🟣 Magenta: Entretenimiento

3. **Interacción con el Mapa**
   - **Toca un marcador** para ver información
   - **Pellizca** para hacer zoom
   - **Arrastra** para mover el mapa
   - **Dos dedos** para rotar o inclinar
   - **Botones +/-** para zoom incremental

## 🎨 Lugares de Interés Incluidos

1. **Monserrate** - Cerro emblemático
2. **Plaza de Bolívar** - Centro histórico
3. **Museo del Oro** - Colección prehispánica
4. **Parque Simón Bolívar** - Parque urbano
5. **Usaquén** - Barrio colonial
6. **Jardín Botánico** - Ecosistemas andinos
7. **Zona Rosa** - Entretenimiento
8. **Maloka** - Museo de ciencia
9. **Museo Botero** - Arte colombiano
10. **Parque de la 93** - Zona gastronómica
11. **Catedral de Sal** - Zipaquirá
12. **Casa de Nariño** - Palacio presidencial

## 🛠️ Tecnologías Utilizadas

- **Kotlin**: Lenguaje principal
- **Jetpack Compose**: UI framework
- **Google Maps Compose**: Integración de mapas
- **Navigation Compose**: Navegación entre pantallas
- **Gson**: Parsing de JSON
- **Material Design 3**: Sistema de diseño
- **Coroutines**: Programación asíncrona

## 📚 Dependencias Principales

```kotlin
// Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.6")

// Google Maps
implementation("com.google.android.gms:play-services-maps:18.2.0")
implementation("com.google.maps.android:maps-compose:4.3.0")

// JSON
implementation("com.google.code.gson:gson:2.10.1")
```

## 🔧 Configuraciones Importantes

### AndroidManifest.xml

```xml
<!-- Permisos necesarios -->
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

<!-- API Key de Google Maps -->
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />
```

### build.gradle.kts (app)

```kotlin
android {
    compileSdk = 34

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"
    }
}
```

## 🐛 Solución de Problemas

### El mapa no se muestra

- Verifica que la API Key esté correctamente configurada en `local.properties`
- Asegúrate de que la API Key tenga habilitada la **Maps SDK for Android**
- Revisa que no haya restricciones que bloqueen tu aplicación

### Error de compilación

- Sincroniza Gradle: `File > Sync Project with Gradle Files`
- Limpia el proyecto: `Build > Clean Project`
- Reconstruye: `Build > Rebuild Project`

### Los marcadores no aparecen

- Verifica que el archivo `locations.json` esté en `app/src/main/assets/`
- Revisa los logs de Android Studio para ver errores de parsing

## 📄 Licencia

Este proyecto es un ejercicio académico para el curso de Computación Móvil.

## 👨‍💻 Autor

Ejercicio 1 - Computación Móvil 02
