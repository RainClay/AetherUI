//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.aetherAcrylic
import com.aetherui.foundation.aetherLiquidGlass
import com.aetherui.theme.AetherStyle
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme

/**
 * A grouped-content card. Defaults to the Miuix-like recipe: 20dp squircle, 16dp
 * inside padding, 1dp tonal border, no heavy shadow.
 */
@Composable
fun AetherCard(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.card,
    color: Color = AetherStyleDefaults.cardColor(),
    contentColor: Color = AetherTheme.colors.contentColorFor(color),
    border: BorderStroke? = AetherStyleDefaults.cardBorder(),
    tonalElevation: Dp = AetherStyleDefaults.cardTonalElevation(),
    shadowElevation: Dp = 0.dp,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    AetherSurface(
        modifier = modifier,
        shape = shape,
        color = color,
        contentColor = contentColor,
        tonalElevation = tonalElevation,
        shadowElevation = shadowElevation,
        border = border,
        onClick = onClick,
        enabled = enabled,
        pressScale = 0.99f,
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}

/**
 * Acrylic card: translucent gradient, light top border, and an optional click target.
 * Place it over a [com.aetherui.foundation.aetherMicaBackground] container to get the
 * layered Mica/Acrylic look. Content is still clipped by the same squircle shape.
 */
@Composable
fun AetherAcrylicCard(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.card,
    tint: Color = AetherTheme.colors.surfaceContainer,
    alpha: Float = 0.82f,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val acrylic = AetherTheme.style == AetherStyle.Miuix
    val surfaceModifier = if (acrylic) {
        modifier.aetherAcrylic(shape = shape, tint = tint, alpha = alpha)
    } else {
        modifier
    }
    AetherSurface(
        modifier = surfaceModifier,
        shape = shape,
        color = if (acrylic) Color.Transparent else AetherStyleDefaults.cardColor(),
        contentColor = colors.onSurface,
        border = if (acrylic) null else AetherStyleDefaults.cardBorder(),
        tonalElevation = if (acrylic) 0.dp else AetherStyleDefaults.cardTonalElevation(),
        onClick = onClick,
        enabled = enabled,
        pressScale = 0.99f,
        stateLayerColor = colors.primary,
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}


/**
 * Liquid-glass card: a translucent surface with a moving specular highlight and a
 * bright optical edge. Place it over a colorful background to see the effect; it does
 * not sample the backdrop by itself.
 */
@Composable
fun AetherLiquidGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.card,
    tint: Color = AetherTheme.colors.surface,
    intensity: Float = 1f,
    animated: Boolean = true,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(20.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    AetherSurface(
        modifier = modifier.aetherLiquidGlass(
            shape = shape,
            tint = tint,
            intensity = intensity,
            animated = animated,
        ),
        shape = shape,
        color = Color.Transparent,
        contentColor = colors.onSurface,
        onClick = onClick,
        enabled = enabled,
        pressScale = 0.985f,
        stateLayerColor = colors.onSurface,
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}
