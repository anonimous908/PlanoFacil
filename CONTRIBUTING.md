# Guía de contribución — PlanoFácil

## Flujo de trabajo
- La rama `main` está protegida: **todo cambio entra mediante Pull Request**.
- Crea una rama corta desde `main` usando prefijos claros:
  - `feat/<nombre>` para nuevas funciones
  - `fix/<nombre>` para corrección de errores
  - `refactor/<nombre>` para mejoras internas sin cambiar comportamiento
  - `chore/<nombre>` para configuración, dependencias o mantenimiento
  - `docs/<nombre>` para documentación

## Mensajes de commit
Usar **Conventional Commits**:
- `feat: agregar editor de cotas en planta 2D`
- `fix: corregir cálculo de colisión en puertas corredizas`
- `chore: actualizar configuración de Gradle`

## Checklist antes de abrir un Pull Request
- [ ] Compila sin errores (`./gradlew assembleDebug`).
- [ ] Pasan las pruebas unitarias (`./gradlew test`).
- [ ] No incluye archivos locales, secretos ni código temporal de prueba.
- [ ] El PR describe brevemente qué cambia y por qué.
- [ ] Revisar y atender los comentarios de CodeRabbit.
