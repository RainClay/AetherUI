//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test

class AetherColorSchemeTest {
    private val seeds = listOf(
        Color(0xFF2F6BFF),
        Color(0xFF00897B),
        Color(0xFFE86A33),
        Color(0xFF7C4DFF),
        Color(0xFFFFD600),
        Color(0xFF2E7D32),
        Color.White,
        Color.Black,
    )

    @Test
    fun onColorsKeepAtLeastAaContrast() {
        for (dark in listOf(false, true)) {
            for (seed in seeds) {
                val scheme = AetherColorScheme.fromSeed(seed, dark)
                assertTrue(contrast(scheme.primary, scheme.onPrimary) >= 4.5f)
                assertTrue(contrast(scheme.primaryContainer, scheme.onPrimaryContainer) >= 4.5f)
                assertTrue(contrast(scheme.secondaryContainer, scheme.onSecondaryContainer) >= 4.5f)
                assertTrue(contrast(scheme.tertiaryContainer, scheme.onTertiaryContainer) >= 4.5f)
                assertTrue(contrast(scheme.error, scheme.onError) >= 4.5f)
                assertTrue(contrast(scheme.errorContainer, scheme.onErrorContainer) >= 4.5f)
                assertTrue(contrast(scheme.success, scheme.onSuccess) >= 4.5f)
                assertTrue(contrast(scheme.warning, scheme.onWarning) >= 4.5f)
                assertTrue(contrast(scheme.info, scheme.onInfo) >= 4.5f)
                assertTrue(contrast(scheme.inverseSurface, scheme.inverseOnSurface) >= 4.5f)
                assertTrue(contrast(scheme.surface, scheme.onSurface) >= 4.5f)
                assertTrue(contrast(scheme.surfaceContainerHigh, scheme.onSurface) >= 4.5f)
                assertTrue(contrast(scheme.surfaceVariant, scheme.onSurfaceVariant) >= 4.5f)
                assertTrue(contrast(scheme.primary, scheme.surfaceContainerHigh) >= 4.5f)
                assertTrue(contrast(scheme.secondary, scheme.surfaceContainerHigh) >= 4.5f)
                assertTrue(contrast(scheme.tertiary, scheme.surfaceContainerHigh) >= 4.5f)
                assertTrue(contrast(scheme.primary, scheme.surfaceContainerHighest) >= 4.5f)
                assertTrue(contrast(scheme.error, scheme.errorContainer) >= 4.5f)
                assertTrue(contrast(scheme.success, scheme.successContainer) >= 4.5f)
                assertTrue(contrast(scheme.warning, scheme.warningContainer) >= 4.5f)
                assertTrue(contrast(scheme.info, scheme.infoContainer) >= 4.5f)
            }
        }
    }

    @Test
    fun lightAndDarkSurfacesStayOnTheRightSide() {
        val light = AetherColorScheme.fromSeed(AetherDefaultSeed, dark = false)
        val dark = AetherColorScheme.fromSeed(AetherDefaultSeed, dark = true)
        assertTrue(light.surface.luminance() > 0.8f)
        assertTrue(dark.surface.luminance() < 0.1f)
        assertTrue(light.onSurface.luminance() < dark.onSurface.luminance())
    }

    @Test
    fun contrastLevelsAndVariantsKeepReadableRoles() {
        for (variant in AetherColorVariant.entries) {
            for (level in AetherContrastLevel.entries) {
                for (dark in listOf(false, true)) {
                    val scheme = AetherColorScheme.fromSeed(
                        seed = AetherDefaultSeed,
                        dark = dark,
                        contrastLevel = level,
                        variant = variant,
                    )
                    val minContrast = 4.5f
                    assertTrue(contrast(scheme.primary, scheme.onPrimary) >= minContrast)
                    assertTrue(contrast(scheme.primaryContainer, scheme.onPrimaryContainer) >= minContrast)
                    assertTrue(contrast(scheme.secondaryContainer, scheme.onSecondaryContainer) >= minContrast)
                    assertTrue(contrast(scheme.tertiaryContainer, scheme.onTertiaryContainer) >= minContrast)
                    assertTrue(contrast(scheme.surface, scheme.onSurface) >= minContrast)
                    assertTrue(contrast(scheme.surfaceVariant, scheme.onSurfaceVariant) >= minContrast)
                    assertTrue(contrast(scheme.error, scheme.surface) >= minContrast)
                    assertTrue(contrast(scheme.success, scheme.successContainer) >= 4.5f)
                    assertTrue(contrast(scheme.warning, scheme.warningContainer) >= 4.5f)
                    assertTrue(contrast(scheme.info, scheme.infoContainer) >= 4.5f)
                    assertTrue(contrast(scheme.primary, scheme.surface) >= 4.5f)
                }
            }
        }
    }

    private fun contrast(a: Color, b: Color): Float {
        val la = a.luminance()
        val lb = b.luminance()
        val hi = maxOf(la, lb)
        val lo = minOf(la, lb)
        return (hi + 0.05f) / (lo + 0.05f)
    }
}
