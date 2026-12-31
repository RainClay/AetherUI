//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class AetherLayoutContractTest {
    @Test
    fun compactTabsUseNinetySixDpButShrinkToFit() {
        assertEquals(96.dp, aetherTabItemWidth(411.dp, 3, compact = true))
        assertEquals(288.dp, aetherTabGroupWidth(96.dp, 3))
        assertEquals(80.dp, aetherTabItemWidth(240.dp, 3, compact = true))
        assertEquals(240.dp, aetherTabGroupWidth(80.dp, 3))
    }

    @Test
    fun nonCompactTabsFillTheRow() {
        assertEquals(137.dp, aetherTabItemWidth(411.dp, 3, compact = false))
        assertEquals(411.dp, aetherTabGroupWidth(137.dp, 3))
    }
}
