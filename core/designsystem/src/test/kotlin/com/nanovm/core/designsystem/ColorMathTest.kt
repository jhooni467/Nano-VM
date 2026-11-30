package com.nanovm.core.designsystem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ColorMathTest {
    @Test
    fun contrastRatio_blackOnWhite_is21() {
        assertEquals(21.0, ColorMath.contrastRatio(0xFFFFFFFF, 0xFF000000), 0.01)
    }

    @Test
    fun mainText_meetsAaaOnBackground() {
        assertTrue(ColorMath.contrastRatio(NanoVMPalette.ON_DARK, NanoVMPalette.DEEP_BLACK) >= 7.0)
    }

    @Test
    fun mutedText_meetsAaOnSurface() {
        assertTrue(ColorMath.contrastRatio(NanoVMPalette.ON_DARK_MUTED, NanoVMPalette.SURFACE) >= 4.5)
    }

    @Test
    fun brandColors_areVisibleOnBackground() {
        assertTrue(ColorMath.contrastRatio(NanoVMPalette.ELECTRIC_BLUE, NanoVMPalette.DEEP_BLACK) >= 3.0)
        assertTrue(ColorMath.contrastRatio(NanoVMPalette.CYAN, NanoVMPalette.DEEP_BLACK) >= 7.0)
    }

    @Test
    fun onPrimary_isReadableOnElectricBlue() {
        assertTrue(ColorMath.contrastRatio(0xFFFFFFFF, NanoVMPalette.ELECTRIC_BLUE) >= 4.5)
    }
}
