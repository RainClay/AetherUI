//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AetherDateTest {
    @Test
    fun leapDayIsValidOnlyInLeapYear() {
        assertEquals(29, AetherDate(2024, 2, 29).day)
        val invalid = runCatching { AetherDate(2023, 2, 29) }.exceptionOrNull()
        assertTrue(invalid is IllegalArgumentException)
    }

    @Test
    fun comparisonOrdersYearThenMonthThenDay() {
        val dates = listOf(
            AetherDate(2026, 12, 18),
            AetherDate(2024, 2, 29),
            AetherDate(2026, 1, 31),
            AetherDate(2026, 12, 1),
        )
        assertEquals(
            listOf(
                AetherDate(2024, 2, 29),
                AetherDate(2026, 1, 31),
                AetherDate(2026, 12, 1),
                AetherDate(2026, 12, 18),
            ),
            dates.sorted(),
        )
    }

    @Test
    fun toStringPadsMonthAndDay() {
        assertEquals("2026-01-02", AetherDate(2026, 1, 2).toString())
    }
}
