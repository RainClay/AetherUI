//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.selection.selectable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * The single surface primitive every AetherUI component builds on.
 *
 * It owns:
 *  - clip + background + optional tonal overlay (MD3-style elevation tint);
 *  - a custom state layer for press / hover / focus (no Material ripple);
 *  - a focus ring and a subtle press scale;
 *  - optional click or select semantics.
 *
 * [tonalElevation] is expressed in dp; 1dp adds about 2% primary tint, capped at 20%.
 */
@Composable
fun AetherSurface(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.large,
    color: Color = AetherTheme.colors.surfaceContainer,
    contentColor: Color = AetherTheme.colors.contentColorFor(color),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    onClick: (() -> Unit)? = null,
    selected: Boolean? = null,
    enabled: Boolean = true,
    role: Role? = null,
    pressScale: Float = 1f,
    stateLayerColor: Color = contentColor,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val focused by interactionSource.collectIsFocusedAsState()

    val baseColor = if (tonalElevation > 0.dp) {
        lerp(color, colors.primary, (tonalElevation.value * 0.02f).coerceAtMost(0.20f))
    } else {
        color
    }
    val stateAlpha = when {
        !enabled -> 0f
        pressed -> 0.10f
        focused -> 0.08f
        hovered -> 0.06f
        else -> 0f
    }
    val animatedBaseColor by animateColorAsState(
        targetValue = baseColor,
        animationSpec = AetherMotion.standard(),
        label = "aetherSurfaceColor",
    )
    val resolvedContentColor = if (enabled) contentColor else contentColor.copy(alpha = 0.38f)
    val animatedContentColor by animateColorAsState(
        targetValue = resolvedContentColor,
        animationSpec = AetherMotion.standard(),
        label = "aetherContentColor",
    )
    val stateLayer by animateColorAsState(
        targetValue = if (stateAlpha > 0f) stateLayerColor.copy(alpha = stateAlpha) else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "aetherStateLayer",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) pressScale else 1f,
        animationSpec = AetherMotion.emphasized(),
        label = "aetherPressScale",
    )
    val focusBorder = if (focused && enabled && onClick != null) {
        BorderStroke(2.dp, animatedContentColor)
    } else {
        border
    }
    val interactionModifier = when {
        onClick == null -> Modifier
        selected != null -> Modifier.selectable(
            selected = selected,
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            role = role,
            onClick = onClick,
        )
        else -> Modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            role = role,
            onClick = onClick,
        )
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .then(
                if (shadowElevation > 0.dp) {
                    Modifier.shadow(shadowElevation, shape, clip = false)
                } else {
                    Modifier
                },
            )
            .clip(shape)
            .background(animatedBaseColor)
            .then(interactionModifier)
            .background(stateLayer)
            .then(if (focusBorder != null) Modifier.border(focusBorder, shape) else Modifier),
    ) {
        CompositionLocalProvider(
            LocalAetherContentColor provides animatedContentColor,
        ) {
            content()
        }
    }
}
