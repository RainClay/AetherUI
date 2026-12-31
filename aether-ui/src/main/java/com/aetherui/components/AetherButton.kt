//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherDimensions
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme

enum class AetherButtonVariant { Primary, Tonal, Outline, Text, Destructive }
enum class AetherButtonSize { Small, Medium, Large }

data class AetherButtonColors(
    val containerColor: Color,
    val contentColor: Color,
    val border: BorderStroke?,
    val stateLayerColor: Color,
)

object AetherButtonDefaults {
    @Composable
    fun colors(
        variant: AetherButtonVariant = AetherButtonVariant.Primary,
        enabled: Boolean = true,
    ): AetherButtonColors {
        val colors = AetherTheme.colors
        if (!enabled) {
            val border = if (variant == AetherButtonVariant.Outline) {
                BorderStroke(1.dp, colors.outline.copy(alpha = 0.12f))
            } else {
                null
            }
            return AetherButtonColors(
                containerColor = when (variant) {
                    AetherButtonVariant.Primary,
                    AetherButtonVariant.Tonal,
                    AetherButtonVariant.Destructive,
                    -> colors.onSurface.copy(alpha = 0.12f)
                    AetherButtonVariant.Outline,
                    AetherButtonVariant.Text,
                    -> Color.Transparent
                },
                contentColor = colors.onSurface,
                border = border,
                stateLayerColor = Color.Transparent,
            )
        }
        return when (variant) {
            AetherButtonVariant.Primary -> AetherButtonColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary,
                border = null,
                stateLayerColor = colors.onPrimary,
            )
            AetherButtonVariant.Tonal -> AetherButtonColors(
                containerColor = colors.secondaryContainer,
                contentColor = colors.onSecondaryContainer,
                border = null,
                stateLayerColor = colors.onSecondaryContainer,
            )
            AetherButtonVariant.Outline -> AetherButtonColors(
                containerColor = Color.Transparent,
                contentColor = colors.primary,
                border = BorderStroke(1.dp, colors.outline),
                stateLayerColor = colors.primary,
            )
            AetherButtonVariant.Text -> AetherButtonColors(
                containerColor = Color.Transparent,
                contentColor = colors.primary,
                border = null,
                stateLayerColor = colors.primary,
            )
            AetherButtonVariant.Destructive -> {
                val dark = colors.background.luminance() < 0.5f
                val container = if (dark) {
                    lerp(colors.errorContainer, colors.surface, 0.18f)
                } else {
                    colors.errorContainer
                }
                AetherButtonColors(
                    containerColor = container,
                    contentColor = colors.onErrorContainer,
                    border = BorderStroke(1.dp, colors.error.copy(alpha = 0.18f)),
                    stateLayerColor = colors.onErrorContainer,
                )
            }
        }
    }

    @Composable
    fun height(
        size: AetherButtonSize = AetherButtonSize.Medium,
        dimensions: AetherDimensions = AetherDimensions.Default,
    ): Dp = when (size) {
        AetherButtonSize.Small -> dimensions.buttonHeightSmall
        AetherButtonSize.Medium -> dimensions.buttonHeightMedium
        AetherButtonSize.Large -> dimensions.buttonHeightLarge
    }
}

/**
 * The main action button. Primary/Tonal are filled, Outline is quiet, Text is for
 * low-emphasis actions inside dialogs and cards, Destructive uses the error role.
 */
@Composable
fun AetherButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    variant: AetherButtonVariant = AetherButtonVariant.Primary,
    size: AetherButtonSize = AetherButtonSize.Medium,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = AetherButtonDefaults.colors(variant, enabled)
    val height = AetherButtonDefaults.height(size, AetherTheme.dimensions)
    val horizontalPadding = when (size) {
        AetherButtonSize.Small -> 12.dp
        AetherButtonSize.Medium -> 16.dp
        AetherButtonSize.Large -> 20.dp
    }
    val iconSize = if (size == AetherButtonSize.Small) 16.dp else 18.dp
    val textStyle = when (size) {
        AetherButtonSize.Small -> AetherTheme.typography.labelMedium
        else -> AetherTheme.typography.labelLarge
    }
    AetherSurface(
        modifier = modifier.height(height),
        shape = AetherTheme.shapes.button,
        color = colors.containerColor,
        contentColor = colors.contentColor,
        border = colors.border,
        onClick = onClick,
        enabled = enabled,
        role = Role.Button,
        pressScale = 0.97f,
        stateLayerColor = colors.stateLayerColor,
    ) {
        Row(
            modifier = Modifier
                .height(height)
                .padding(horizontal = horizontalPadding),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leadingIcon != null) {
                Box(Modifier.size(iconSize), contentAlignment = Alignment.Center) { leadingIcon() }
                Spacer(Modifier.width(8.dp))
            }
            AetherText(
                text = text,
                style = textStyle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (trailingIcon != null) {
                Spacer(Modifier.width(8.dp))
                Box(Modifier.size(iconSize), contentAlignment = Alignment.Center) { trailingIcon() }
            }
        }
    }
}

/** A compact circular icon button for app bars, toolbars and list accessories. */
@Composable
fun AetherIconButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: Dp = 40.dp,
    containerColor: Color = Color.Transparent,
    contentColor: Color = AetherTheme.colors.onSurfaceVariant,
    content: @Composable () -> Unit,
) {
    AetherSurface(
        modifier = modifier
            .size(size)
            .semantics { this.contentDescription = contentDescription },
        shape = AetherStyleDefaults.iconButtonShape(),
        color = containerColor,
        contentColor = contentColor,
        onClick = onClick,
        enabled = enabled,
        role = Role.Button,
        pressScale = 0.94f,
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { content() }
    }
}

/** MD3-style FAB with a superellipse shape, floating on tonal elevation. */
@Composable
fun AetherFloatingActionButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    containerColor: Color = AetherTheme.colors.primaryContainer,
    contentColor: Color = AetherTheme.colors.onPrimaryContainer,
    content: @Composable () -> Unit,
) {
    AetherSurface(
        modifier = modifier
            .size(AetherTheme.dimensions.fabSize)
            .semantics { this.contentDescription = contentDescription },
        shape = AetherTheme.shapes.card,
        color = containerColor,
        contentColor = contentColor,
        shadowElevation = 6.dp,
        onClick = onClick,
        role = Role.Button,
        pressScale = 0.94f,
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
fun AetherExtendedFloatingActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    containerColor: Color = AetherTheme.colors.primaryContainer,
    contentColor: Color = AetherTheme.colors.onPrimaryContainer,
) {
    AetherSurface(
        modifier = modifier.height(AetherTheme.dimensions.extendedFabHeight),
        shape = AetherTheme.shapes.card,
        color = containerColor,
        contentColor = contentColor,
        shadowElevation = 6.dp,
        onClick = onClick,
        role = Role.Button,
        pressScale = 0.97f,
    ) {
        Row(
            modifier = Modifier
                .height(AetherTheme.dimensions.extendedFabHeight)
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Box(Modifier.size(AetherTheme.dimensions.extendedFabIconSize), contentAlignment = Alignment.Center) { icon() }
                Spacer(Modifier.width(12.dp))
            }
            AetherText(text = text, style = AetherTheme.typography.labelLarge, maxLines = 1)
        }
    }
}
