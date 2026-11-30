# NanoVM

Centro multimedia Android nativo (Kotlin + Jetpack Compose), hermano de Pulsar RM.

Estado: **E0**, base del proyecto. Todavía no incluye funciones Online, Local ni Shorts.

## Compilar

Las compilaciones se hacen en GitHub Actions (`.github/workflows/ci.yml`).
Cada push genera un APK debug descargable desde **Actions → ejecución → Artifacts**.
Antes de la primera compilación hay que configurar los secretos: ver `docs/E0-configuracion.md`.

## Estructura

- `app`: aplicación (Activity y pantalla base).
- `core/designsystem`: tema y paleta (azul eléctrico, cian, negro profundo).
- Los demás módulos se crearán cuando cada etapa los necesite.
