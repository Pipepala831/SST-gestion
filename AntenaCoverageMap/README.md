# Aplicación de Cobertura de Antenas 5G

Aplicación Android desarrollada con Jetpack Compose para visualizar las zonas de cobertura de antenas 5G sobre un mapa interactivo.

## 📱 Características

- **Mapa Interactivo**: Visualización de mapa con nivel de zoom inicial de 14, centrado en la Plaza de Bolívar de Bogotá (4.597972, -74.076097)
- **Gestos del Mapa**: Soporte completo para zoom, rotación e inclinación mediante gestos táctiles
- **Posicionamiento de Antenas**: Mantén presionado (long click) sobre el mapa para posicionar antenas 5G
- **Zonas de Cobertura**: Visualización de tres bandas de operación:
  - 🟢 **Banda Alta**: Radio de 500m (verde)
  - 🟡 **Banda Media**: Radio de 1000m (amarillo)
  - 🟠 **Banda Baja**: Radio de 1500m (naranja - RGB: 255, 129, 0)
- **Múltiples Antenas**: Capacidad para posicionar múltiples antenas con numeración automática
- **Botón Reiniciar**: Limpia todas las antenas del mapa y reinicia el contador
- **Controles de Zoom**: Botones personalizados de zoom (+/-) en la parte inferior del mapa

## 🛠️ Requisitos Previos

- **Android Studio**: Hedgehog (2023.1.1) o superior
- **JDK**: Version 17
- **Android SDK**:
  - Compile SDK: 34
  - Min SDK: 24
  - Target SDK: 34
- **Kotlin**: 1.9.20
- **Google Maps API Key**: Necesaria para visualizar el mapa

## 🔑 Configuración de Google Maps API Key

### Paso 1: Obtener la API Key

1. Ve a [Google Cloud Console](https://console.cloud.google.com/)
2. Crea un nuevo proyecto o selecciona uno existente
3. Habilita la **Maps SDK for Android**
4. Ve a **Credenciales** y crea una nueva API Key
5. (Opcional pero recomendado) Restringe la API Key:
   - Restricción de aplicación: Aplicaciones Android
   - Agrega tu SHA-1 fingerprint y el nombre del paquete: `com.example.antenacoveragemap`

### Paso 2: Obtener el SHA-1 Fingerprint

Para desarrollo, ejecuta:
```bash
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

### Paso 3: Configurar la API Key en el proyecto

Edita el archivo `app/src/main/AndroidManifest.xml` y reemplaza `YOUR_GOOGLE_MAPS_API_KEY` con tu API Key:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="TU_API_KEY_AQUI" />
```

## 📦 Instalación y Compilación

### 1. Clonar el Repositorio

```bash
git clone <url-del-repositorio>
cd SST-gestion/AntenaCoverageMap
```

### 2. Abrir en Android Studio

1. Abre Android Studio
2. Selecciona **File > Open**
3. Navega a la carpeta `AntenaCoverageMap`
4. Espera a que Gradle sincronice las dependencias

### 3. Configurar el SDK de Android

Edita el archivo `local.properties` si es necesario:
```properties
sdk.dir=/ruta/a/tu/Android/Sdk
```

### 4. Compilar el Proyecto

En Android Studio:
- **Build > Make Project** (Ctrl+F9 / Cmd+F9)

O desde la terminal:
```bash
./gradlew build
```

### 5. Ejecutar la Aplicación

- Conecta un dispositivo Android o inicia un emulador
- Click en **Run** (▶️) o presiona Shift+F10 (Shift+Cmd+R en Mac)

## 🎮 Uso de la Aplicación

### Posicionar una Antena

1. Mantén presionado (long click) sobre cualquier punto del mapa
2. Se creará automáticamente:
   - Un marcador con el título "Antena #" (donde # es el número consecutivo)
   - Tres círculos concéntricos representando las zonas de cobertura de las tres bandas

### Controles del Mapa

- **Zoom**: Usa los botones + y - en la parte inferior derecha
- **Pan**: Arrastra el mapa con un dedo
- **Zoom con gestos**: Pellizca con dos dedos
- **Rotación**: Rota con dos dedos
- **Inclinación**: Desliza con dos dedos verticalmente

### Reiniciar

- Click en el botón de reiniciar (🔄) en la esquina superior derecha
- Esto eliminará todas las antenas y reiniciará el contador a 1

## 📂 Estructura del Proyecto

```
AntenaCoverageMap/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/antenacoveragemap/
│   │   │   │   ├── model/
│   │   │   │   │   └── Antenna.kt          # Modelo de datos de antena
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screen/
│   │   │   │   │   │   └── MapScreen.kt    # Pantalla principal del mapa
│   │   │   │   │   └── theme/
│   │   │   │   │       ├── Color.kt        # Colores de la aplicación
│   │   │   │   │       ├── Theme.kt        # Tema de Material Design
│   │   │   │   │       └── Type.kt         # Tipografía
│   │   │   │   └── MainActivity.kt         # Actividad principal
│   │   │   ├── res/
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml          # Colores XML
│   │   │   │   │   ├── strings.xml         # Strings
│   │   │   │   │   └── themes.xml          # Temas XML
│   │   │   │   └── xml/
│   │   │   │       ├── backup_rules.xml
│   │   │   │       └── data_extraction_rules.xml
│   │   │   └── AndroidManifest.xml         # Manifiesto de la aplicación
│   │   └── build.gradle                    # Configuración de Gradle del módulo
│   └── proguard-rules.pro                  # Reglas de ProGuard
├── build.gradle                            # Configuración de Gradle del proyecto
├── settings.gradle                         # Configuración de módulos
├── gradle.properties                       # Propiedades de Gradle
└── README.md                               # Este archivo
```

## 🎨 Especificaciones Técnicas

### Zonas de Cobertura

| Banda | Color | Radio | Código de Color | Transparencia |
|-------|-------|-------|-----------------|---------------|
| Alta | Verde | 500m | #00FF00 | 31% |
| Media | Amarillo | 1000m | #FFFF00 | 31% |
| Baja | Naranja | 1500m | #FF8100 | 31% |

- **Borde**: Negro (#000000) con grosor de 4 píxeles
- **Orden de dibujado**: Primero naranja (más grande), luego amarillo, finalmente verde (más pequeño)

### Configuración del Mapa

- **Posición inicial**: 4.597972, -74.076097 (Plaza de Bolívar, Bogotá)
- **Zoom inicial**: 14
- **Tipo de mapa**: Normal
- **Gestos habilitados**: Zoom, Rotación, Inclinación

## 🔧 Dependencias Principales

- **Jetpack Compose**: UI moderna y declarativa
- **Material Design 3**: Componentes de UI
- **Google Maps Compose**: Integración de Google Maps con Compose
- **Play Services Maps**: Servicios de mapas de Google
- **Kotlin**: Lenguaje de programación

## 📱 Requisitos del Dispositivo

- Android 7.0 (API 24) o superior
- Conexión a Internet para cargar los mapas
- Servicios de Google Play instalados

## 🐛 Solución de Problemas

### El mapa no se muestra

1. Verifica que hayas configurado correctamente la API Key en `AndroidManifest.xml`
2. Asegúrate de que la API Key esté habilitada para Maps SDK for Android
3. Verifica que el dispositivo tenga conexión a Internet
4. Revisa los logs de Android Studio para errores específicos

### Error de compilación

1. Limpia el proyecto: **Build > Clean Project**
2. Reconstruye: **Build > Rebuild Project**
3. Invalida cachés: **File > Invalidate Caches / Restart**

### Error de sincronización de Gradle

1. Verifica tu conexión a Internet
2. Asegúrate de tener la versión correcta de Android Studio
3. Intenta sincronizar manualmente: Click en el ícono de Gradle en la toolbar

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👥 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Haz fork del proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📞 Soporte

Si encuentras algún problema o tienes preguntas, por favor abre un issue en el repositorio.

---

Desarrollado con ❤️ usando Jetpack Compose y Google Maps
