//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class AetherDimensionsTest {
    @Test
    fun defaultsMatchThemeMetrics() {
        val dimensions = AetherDimensions.Default
        assertEquals(76.dp, dimensions.navigationBarHeight)
        assertEquals(80.dp, dimensions.navigationRailWidth)
        assertEquals(264.dp, dimensions.sidebarWidth)
        assertEquals(56.dp, dimensions.textFieldMinHeight)
        assertEquals(52.dp, dimensions.switchWidth)
        assertEquals(12.dp, dimensions.navigationBarBottomGap)
    }

    @Test
    fun dimensionsCanBeCopiedIndividually() {
        val dimensions = AetherDimensions.Default.copy(
            navigationBarHeight = 84.dp,
            navigationBarIndicatorHeight = 36.dp,
            buttonHeightLarge = 52.dp,
        )
        assertEquals(84.dp, dimensions.navigationBarHeight)
        assertEquals(36.dp, dimensions.navigationBarIndicatorHeight)
        assertEquals(52.dp, dimensions.buttonHeightLarge)
        assertEquals(AetherDimensions.Default.switchWidth, dimensions.switchWidth)
    }
}
