//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Small style-dependent decisions shared by components. Colors, HCT variants and
 * contrast levels stay orthogonal; these helpers only cover surface treatment and a
 * few shapes that are not part of the main shape ladder.
 */
object AetherStyleDefaults {
    @Composable
    @ReadOnlyComposable
    fun cardColor(): Color = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.colors.surfaceContainerLow
        AetherStyle.Material3 -> AetherTheme.colors.surfaceContainerLow
        AetherStyle.Miuix -> AetherTheme.colors.surfaceContainerLow
    }

    @Composable
    @ReadOnlyComposable
    fun cardBorder(): BorderStroke? = when (AetherTheme.style) {
        AetherStyle.WinUI -> BorderStroke(
            1.dp,
            AetherTheme.colors.outlineVariant.copy(alpha = 0.78f),
        )
        AetherStyle.Material3 -> null
        AetherStyle.Miuix -> BorderStroke(
            1.dp,
            AetherTheme.colors.outlineVariant.copy(alpha = 0.55f),
        )
    }

    @Composable
    @ReadOnlyComposable
    fun cardTonalElevation(): Dp = when (AetherTheme.style) {
        AetherStyle.Material3 -> 1.dp
        else -> 0.dp
    }

    @Composable
    @ReadOnlyComposable
    fun iconButtonShape(): Shape = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.shapes.small
        else -> AetherTheme.shapes.full
    }

    @Composable
    @ReadOnlyComposable
    fun navigationBarShape(): Shape = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.shapes.medium
        else -> AetherTheme.shapes.full
    }

    @Composable
    @ReadOnlyComposable
    fun navIndicatorShape(): Shape = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.shapes.small
        else -> AetherTheme.shapes.full
    }

    @Composable
    @ReadOnlyComposable
    fun tabIndicatorShape(): Shape = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.shapes.small
        else -> AetherTheme.shapes.full
    }

    @Composable
    @ReadOnlyComposable
    fun dateCellShape(): Shape = when (AetherTheme.style) {
        AetherStyle.WinUI -> AetherTheme.shapes.small
        else -> AetherTheme.shapes.full
    }
}
