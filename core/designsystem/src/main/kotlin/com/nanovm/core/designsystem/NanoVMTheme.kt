package com.nanovm.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NanoVMDarkColorScheme = darkColorScheme(
    primary = Color(NanoVMPalette.ELECTRIC_BLUE),
    onPrimary = Color.White,
    secondary = Color(NanoVMPalette.CYAN),
    onSecondary = Color(NanoVMPalette.DEEP_BLACK),
    background = Color(NanoVMPalette.DEEP_BLACK),
    onBackground = Color(NanoVMPalette.ON_DARK),
    surface = Color(NanoVMPalette.SURFACE),
    onSurface = Color(NanoVMPalette.ON_DARK),
    surfaceVariant = Color(NanoVMPalette.SURFACE_VARIANT),
    onSurfaceVariant = Color(NanoVMPalette.ON_DARK_MUTED),
)

/** Tema oscuro de NanoVM: negro profundo, azul eléctrico y cian. */
@Composable
fun NanoVMTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = NanoVMDarkColorScheme, content = content)
}
