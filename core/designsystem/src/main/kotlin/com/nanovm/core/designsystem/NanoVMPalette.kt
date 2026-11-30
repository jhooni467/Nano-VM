package com.nanovm.core.designsystem

/**
 * Paleta de NanoVM como valores ARGB puros (sin dependencias de Compose),
 * para poder comprobarlos en pruebas unitarias de JVM.
 */
object NanoVMPalette {
    /** Azul eléctrico: color principal. */
    const val ELECTRIC_BLUE: Long = 0xFF1E6BFF

    /** Cian: color secundario. */
    const val CYAN: Long = 0xFF00E5FF

    /** Negro profundo: base visual. */
    const val DEEP_BLACK: Long = 0xFF05070A

    const val SURFACE: Long = 0xFF0D1117
    const val SURFACE_VARIANT: Long = 0xFF151B24
    const val ON_DARK: Long = 0xFFE8EEF7
    const val ON_DARK_MUTED: Long = 0xFF9AA6B8
}
