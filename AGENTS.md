**Principios clave:** 100% offline-first, APK ligero sin permisos abusivos.

## Reglas de desarrollo
- **Arquitectura y código:** Mantener la lógica geométrica/de negocio separada de los `@Composable` de UI para facilitar pruebas unitarias.
- **Git:** Nunca hacer push directo a `main`. Trabajar siempre en ramas (`feat/`, `fix/`, `chore/`, `refactor/`) y abrir PR.

## Verificación antes de entregar cambios
- Ejecutar `./gradlew assembleDebug` para confirmar que compila.
- Ejecutar `./gradlew test` para confirmar que las pruebas unitarias pasan.
