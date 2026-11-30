# Versiones usadas en E0 (verificadas en noviembre de 2026)

| Componente | Versión | Fuente |
|---|---|---|
| Android Gradle Plugin | 9.4.0 (Gradle mínimo 9.6.0, API máx. 37, JDK 17) | developer.android.com, notas de AGP 9.4 |
| Gradle | 9.6.0 | notas de AGP 9.4; wrapper oficial del repo gradle/gradle |
| Kotlin | 2.4.21 | kotlinlang.org, página de versiones |
| Compose BOM | 2026.11.00 (fecha: 4 nov 2026) | mvnrepository, androidx.compose |
| Activity Compose | 1.13.0 | documentación de Compose |
| JUnit | 4.13.2 (sin versiones 4.x posteriores) | Maven Central |
| compileSdk / targetSdk / minSdk | 37 / 36 / 26 | Compose 1.12 exige compileSdk 37 y AGP 9 |
| actions/checkout | v7 | repositorio de la acción |
| actions/setup-java | v6 | repositorio de la acción |
| actions/upload-artifact | v7 | repositorio de la acción |
| gradle/actions/wrapper-validation | v6 | repositorio de la acción |

Nota: existen versiones posteriores de AGP (9.5 y 9.6 aparecen en fuentes oficiales o de terceros, 9.6 con Gradle 9.7.1),
pero se fijó 9.4.0 porque sus notas estables oficiales están confirmadas. Se actualizará con Dependabot cuando se verifique.
Ningún componente se probó compilando en local: la primera verificación real es la ejecución de GitHub Actions.