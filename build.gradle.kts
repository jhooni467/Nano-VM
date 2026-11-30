// Los plugins se declaran aquí sin aplicarse; cada módulo aplica los que necesita.
// Con AGP 9 Kotlin viene integrado, por eso no se declara org.jetbrains.kotlin.android.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
