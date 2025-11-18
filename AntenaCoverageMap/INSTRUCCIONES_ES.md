# 📱 Instrucciones de Configuración y Ejecución

## ⚠️ IMPORTANTE: Configuración de Google Maps API Key

**La aplicación NO funcionará sin una API Key válida de Google Maps.**

### Paso a Paso para Obtener la API Key:

#### 1. Crear/Configurar Proyecto en Google Cloud Console

1. Ir a: https://console.cloud.google.com/
2. Crear un nuevo proyecto o seleccionar uno existente
3. En el menú lateral, ir a: **APIs y servicios > Biblioteca**
4. Buscar y habilitar: **Maps SDK for Android**

#### 2. Crear la API Key

1. Ir a: **APIs y servicios > Credenciales**
2. Click en: **+ CREAR CREDENCIALES**
3. Seleccionar: **Clave de API**
4. Copiar la API Key generada

#### 3. (RECOMENDADO) Restringir la API Key

Para mayor seguridad:

1. Click en la API Key recién creada
2. En **Restricciones de aplicación**:
   - Seleccionar: **Aplicaciones Android**
   - Click en **+ Agregar un paquete y huella digital**
   - Nombre del paquete: `com.example.antenacoveragemap`
   - Huella digital SHA-1: (ver cómo obtenerla abajo)

##### Obtener SHA-1 Fingerprint:

**Para la clave de depuración (debug):**
```bash
# En Windows:
keytool -list -v -keystore "%USERPROFILE%\.android\debug.keystore" -alias androiddebugkey -storepass android -keypass android

# En macOS/Linux:
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

Copia el valor que aparece después de **SHA1:** (por ejemplo: `A1:B2:C3:...`)

#### 4. Configurar la API Key en el Proyecto

1. Abrir el archivo: `app/src/main/AndroidManifest.xml`
2. Buscar la línea que dice: `android:value="YOUR_GOOGLE_MAPS_API_KEY"`
3. Reemplazar `YOUR_GOOGLE_MAPS_API_KEY` con tu API Key real

**Ejemplo:**
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="AIzaSyB1x2y3z4..." />
```

## 🚀 Abrir el Proyecto en Android Studio

### Opción 1: Desde Android Studio

1. Abrir Android Studio
2. Click en **File > Open** (o **Open an Existing Project** en la pantalla de bienvenida)
3. Navegar hasta la carpeta `AntenaCoverageMap`
4. Seleccionar la carpeta y click en **OK**
5. Esperar a que Gradle sincronice las dependencias (puede tardar varios minutos la primera vez)

### Opción 2: Desde la Terminal

```bash
# Navegar a la carpeta del proyecto
cd AntenaCoverageMap

# Abrir con Android Studio (si está en el PATH)
studio .
```

## 🔨 Compilar y Ejecutar

### Preparar el Dispositivo/Emulador

**Opción A: Usar un Emulador**
1. En Android Studio: **Tools > Device Manager**
2. Click en **Create Device**
3. Seleccionar un dispositivo (ej: Pixel 6)
4. Seleccionar una imagen del sistema (API 34 recomendado)
5. Click en **Finish**
6. Iniciar el emulador

**Opción B: Usar un Dispositivo Físico**
1. Habilitar **Opciones de Desarrollador** en el dispositivo:
   - Ir a **Ajustes > Acerca del teléfono**
   - Tocar 7 veces en **Número de compilación**
2. Habilitar **Depuración USB**:
   - Ir a **Ajustes > Sistema > Opciones de desarrollador**
   - Activar **Depuración USB**
3. Conectar el dispositivo por USB
4. Aceptar la autorización de depuración en el dispositivo

### Ejecutar la Aplicación

1. En Android Studio, seleccionar el dispositivo/emulador en el dropdown superior
2. Click en el botón **Run** (▶️) o presionar **Shift + F10**
3. La aplicación se compilará, instalará y ejecutará automáticamente

## 🎮 Cómo Usar la Aplicación

### Funcionalidades Principales:

#### 1. **Posicionar Antenas 5G**
- Mantén presionado (long click) sobre cualquier punto del mapa
- Se creará automáticamente una antena con sus zonas de cobertura:
  - 🟢 Círculo VERDE: 500 metros (Banda alta)
  - 🟡 Círculo AMARILLO: 1000 metros (Banda media)
  - 🟠 Círculo NARANJA: 1500 metros (Banda baja)
- Cada antena tiene un marcador con el título "Antena 1", "Antena 2", etc.

#### 2. **Controlar el Mapa**
- **Mover**: Arrastra con un dedo
- **Zoom con gestos**: Pellizca con dos dedos
- **Zoom con botones**: Usa los botones + y - en la esquina inferior derecha
- **Rotar**: Gira con dos dedos
- **Inclinar**: Desliza verticalmente con dos dedos

#### 3. **Reiniciar**
- Click en el botón 🔄 (esquina superior derecha)
- Elimina todas las antenas del mapa
- Reinicia el contador de antenas a 1

#### 4. **Posicionar Múltiples Antenas**
- Puedes agregar tantas antenas como desees
- Cada una tendrá un número consecutivo
- Las zonas de cobertura se superponen mostrando las áreas de cobertura múltiple

## ❓ Solución de Problemas Comunes

### ⚠️ El mapa aparece gris/en blanco

**Causa**: La API Key no está configurada o es inválida

**Solución**:
1. Verificar que copiaste correctamente la API Key en `AndroidManifest.xml`
2. Asegurarte de que Maps SDK for Android esté habilitado en Google Cloud Console
3. Si restringiste la API Key, verificar que el SHA-1 fingerprint sea correcto
4. Revisar los logs en Android Studio (Logcat) para ver el error específico

### ⚠️ Error: "Google Play services are updating"

**Causa**: El emulador/dispositivo necesita actualizar Google Play Services

**Solución**:
1. Esperar a que se complete la actualización
2. O usar una imagen del sistema con Google Play Services preinstalado

### ⚠️ La aplicación se cierra inmediatamente (crash)

**Causa**: Puede haber múltiples causas

**Solución**:
1. Revisar los logs en **Logcat** (filtrar por "E/" para ver errores)
2. Verificar que el dispositivo/emulador tenga API 24 o superior
3. Limpiar y reconstruir el proyecto:
   - **Build > Clean Project**
   - **Build > Rebuild Project**

### ⚠️ Error de sincronización de Gradle

**Causa**: Problemas de red o configuración de Gradle

**Solución**:
1. Verificar conexión a Internet
2. En Android Studio: **File > Invalidate Caches / Restart**
3. Si persiste, borrar cache de Gradle:
   ```bash
   # En Windows
   rmdir /s %USERPROFILE%\.gradle\caches

   # En macOS/Linux
   rm -rf ~/.gradle/caches
   ```

### ⚠️ Los círculos no se ven del tamaño correcto

**Causa**: El zoom del mapa está muy alejado o muy cerca

**Solución**:
- Ajustar el zoom a nivel 14 (el inicial) para ver las proporciones correctas
- Los círculos mantienen su escala en metros reales, no en píxeles

## 📊 Verificar que Todo Funciona

**Checklist de Funcionalidades:**

- [ ] El mapa se carga correctamente centrado en Bogotá
- [ ] Puedo hacer zoom con gestos de pellizco
- [ ] Puedo mover el mapa arrastrando con un dedo
- [ ] Puedo rotar el mapa con dos dedos
- [ ] Puedo inclinar el mapa con dos dedos verticalmente
- [ ] Los botones + y - de zoom funcionan
- [ ] Al hacer long click se crea una antena con marcador "Antena 1"
- [ ] Se muestran tres círculos concéntricos (verde, amarillo, naranja)
- [ ] Los círculos tienen borde negro
- [ ] Puedo crear múltiples antenas con numeración consecutiva
- [ ] El botón de reiniciar elimina todas las antenas
- [ ] Después de reiniciar, la siguiente antena es "Antena 1" nuevamente

## 📝 Notas Adicionales

### Coordenadas Iniciales
El mapa se centra en la **Plaza de Bolívar de Bogotá**:
- Latitud: 4.597972
- Longitud: -74.076097
- Zoom: 14

### Radios de Cobertura
Los radios están en metros reales sobre el mapa:
- **Banda Alta**: 500 metros (medio kilómetro)
- **Banda Media**: 1000 metros (1 kilómetro)
- **Banda Baja**: 1500 metros (kilómetro y medio)

### Colores Exactos
- **Verde**: #00FF00 (RGB: 0, 255, 0)
- **Amarillo**: #FFFF00 (RGB: 255, 255, 0)
- **Naranja**: #FF8100 (RGB: 255, 129, 0)
- **Borde**: #000000 (RGB: 0, 0, 0) con grosor de 4 píxeles

## 🆘 ¿Necesitas Ayuda?

Si después de seguir estas instrucciones sigues teniendo problemas:

1. Revisa los logs en **Logcat** (Android Studio)
2. Busca el mensaje de error específico
3. Verifica que todos los pasos de configuración de la API Key se hayan completado
4. Asegúrate de estar usando las versiones correctas de Android Studio y SDK

---

**¡Listo!** 🎉 Ahora deberías poder visualizar las zonas de cobertura de antenas 5G en el mapa.
