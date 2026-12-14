# PlanoFácil

Aplicación Android nativa (2D, offline-first y ligera) para levantar medidas de espacios, diseñar distribución de muebles/planos, verificar holguras y colisiones en tiempo real y exportar planos acotados en PDF/PNG sin conexión.

## Stack técnico
- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Paquete:** `com.ztrene.planofacil`
- **SDK:** `minSdk = 29` (Android 10+) · `compileSdk / targetSdk = 37`
- **Java:** 11

## Requisitos y ejecución local
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/anonimous908/PlanoFacil.git
   ```
2. Abrir la carpeta en **Android Studio** (con JDK 11+ y Android SDK 37 instalados).
3. Esperar a que sincronice Gradle (el repositorio inicia con el esqueleto base de Gradle; el código ejecutable del módulo `app` se integra en los siguientes PRs).

## Comandos útiles
```bash
./gradlew assembleDebug   # Compila el APK de debug
./gradlew test            # Ejecuta pruebas unitarias
```

## Estado
En desarrollo activo (v1.0).
