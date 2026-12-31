//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class AetherDynamicFormatTest {
    @Test
    fun counterFormatsWholeNumbers() {
        assertEquals("42", formatCounter(42.4f, 0))
        assertEquals("0", formatCounter(-0.2f, 0))
    }

    @Test
    fun counterFormatsDecimals() {
        assertEquals("7.25", formatCounter(7.25f, 2))
    }
}
