//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AetherStepTest {
    @Test
    fun stepCarriesLabelAndOptionalSupportingText() {
        val step = AetherStep("完成")
        assertEquals("完成", step.label)
        assertNull(step.supportingText)
    }

    @Test
    fun supportingTextIsKept() {
        val step = AetherStep("校准", "尺寸与玻璃")
        assertEquals("尺寸与玻璃", step.supportingText)
    }
}
