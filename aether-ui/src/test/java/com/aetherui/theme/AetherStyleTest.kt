//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class AetherStyleTest {
    @Test
    fun stylePresetsChangeShapeLadder() {
        assertNotEquals(AetherShapes.WinUI, AetherShapes.Material3)
        assertNotEquals(AetherShapes.Material3, AetherShapes.Miuix)
        assertEquals(AetherShapes.Miuix, AetherShapes.forStyle(AetherStyle.Miuix))
    }

    @Test
    fun stylePresetsChangeTypography() {
        assertEquals(24.sp, AetherTypography.WinUI.headlineMedium.fontSize)
        assertEquals(FontWeight.Normal, AetherTypography.Material3.headlineMedium.fontWeight)
        assertEquals(FontWeight.SemiBold, AetherTypography.Miuix.headlineMedium.fontWeight)
    }
}
