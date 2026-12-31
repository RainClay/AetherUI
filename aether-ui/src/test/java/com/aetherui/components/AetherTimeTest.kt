//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AetherTimeTest {
    @Test
    fun rejectsOutOfRangeValues() {
        assertTrue(runCatching { AetherTime(24, 0) }.exceptionOrNull() is IllegalArgumentException)
        assertTrue(runCatching { AetherTime(0, 60) }.exceptionOrNull() is IllegalArgumentException)
    }

    @Test
    fun formatsWithLeadingZeroes() {
        assertEquals("00:00", AetherTime(0, 0).toString())
        assertEquals("09:05", AetherTime(9, 5).toString())
    }

    @Test
    fun nowStaysWithinValidRanges() {
        val now = AetherTime.now()
        assertTrue(now.hour in 0..23)
        assertTrue(now.minute in 0..59)
    }
}
