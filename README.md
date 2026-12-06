# Billiard Lines Pro

Aplicación Android en Kotlin + Jetpack Compose para análisis de trayectorias de billar mediante overlay y MediaProjection.

**Advertencia**: El uso de overlays sobre juegos online (como 8 Ball Pool) puede violar los Términos de Servicio del juego y provocar baneos. Úsala bajo tu propia responsabilidad.

## Características
- Solicitud automática de permisos (SYSTEM_ALERT_WINDOW, POST_NOTIFICATIONS, MediaProjection)
- Lanzamiento del juego configurado (por defecto com.miniclip.eightballpool)
- Servicio en primer plano con overlay
- Visualización 3D básica del tablero
- Arquitectura MVVM + Hilt

## Cómo generar la APK
1. Abre la carpeta en Android Studio.
2. Deja que sincronice Gradle.
3. Build → Generate Signed Bundle / APK → APK.
4. O desde terminal (si tienes Gradle wrapper): `./gradlew assembleDebug`

## Subir a GitHub
Después de descomprimir:
```bash
git init
git add .
git commit -m "Initial commit - Billiard Lines Pro"
git remote add origin https://github.com/TU_USUARIO/Billiard-Lines-Pro.git
git branch -M main
git push -u origin main
```
