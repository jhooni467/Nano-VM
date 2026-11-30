# Configuración de E0

## 1. Secretos del repositorio

En GitHub: **Settings → Secrets and variables → Actions → New repository secret**.
Crea estos cuatro secretos con los valores del archivo `nanovm-debug-keystore-secrets.txt`
(se entrega aparte y no debe subirse al repositorio):

| Secreto | Contenido |
|---|---|
| `NANOVM_DEBUG_KEYSTORE_BASE64` | Keystore debug codificado en base64 |
| `NANOVM_DEBUG_KEYSTORE_PASSWORD` | Contraseña del keystore |
| `NANOVM_DEBUG_KEY_ALIAS` | Alias de la clave |
| `NANOVM_DEBUG_KEY_PASSWORD` | Contraseña de la clave |

El APK debug se firma siempre con ese keystore, así que cada APK nuevo se instala
encima del anterior sin desinstalar, y el SHA-1 del certificado no cambia
(necesario más adelante para el inicio de sesión de Google).

## 2. Primera ejecución

El repositorio no incluye `gradlew` ni `gradle-wrapper.jar`: el workflow descarga el wrapper oficial
de Gradle 9.6.0 y lo valida antes de compilar. Así todos los archivos del repositorio son de texto.

1. Sube todos los archivos a la rama `main`, dejando `.github/workflows/ci.yml` para el final
   (si no, el primer commit lanza una compilación con el proyecto incompleto).
2. Abre la pestaña **Actions** y entra en la ejecución de **CI**.
3. Al terminar, descarga el artifact `NanoVM-debug-run<N>`: contiene el APK dentro de un ZIP.
4. El resumen de la ejecución muestra el commit, el tamaño del APK y el certificado de firma.

## 3. Instalación

Instala el APK en el móvil (hay que permitir la instalación de orígenes desconocidos).
La app se instala como `com.nanovm.app.debug` y debe abrir una pantalla negra con
el texto «NanoVM» en azul eléctrico, «Base del proyecto · Etapa 0» en cian y la versión con el commit.
