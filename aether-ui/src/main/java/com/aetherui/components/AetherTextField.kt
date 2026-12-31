//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * WinUI-style label-above field with a squircle container, focus accent border and
 * M3-style supporting/error text. Uses BasicTextField, so there is no Material skin.
 */
@Composable
fun AetherTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    supportingText: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    shape: Shape = AetherTheme.shapes.field,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    val hasError = errorText != null
    val borderColor = when {
        !enabled -> colors.outline.copy(alpha = 0.38f)
        hasError -> colors.error
        focused -> colors.primary
        else -> colors.outlineVariant.copy(alpha = 0.55f)
    }
    val containerColor = if (enabled) colors.surfaceContainerLow else colors.surfaceContainerLow.copy(alpha = 0.6f)
    val textColor = if (enabled) colors.onSurface else colors.onSurface.copy(alpha = 0.38f)
    val labelColor = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.38f)
    val iconColor = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.38f)
    val animatedBorderColor by animateColorAsState(
        targetValue = borderColor,
        animationSpec = AetherMotion.standard(),
        label = "textFieldBorderColor",
    )
    val animatedBorderWidth by animateDpAsState(
        targetValue = if (focused && enabled) 2.dp else 1.dp,
        animationSpec = AetherMotion.standard(),
        label = "textFieldBorderWidth",
    )
    val animatedContainerColor by animateColorAsState(
        targetValue = containerColor,
        animationSpec = AetherMotion.standard(),
        label = "textFieldContainerColor",
    )

    Column(modifier = modifier) {
        if (label != null) {
            AetherText(
                text = label,
                style = typography.labelLarge,
                color = labelColor,
                modifier = Modifier.padding(start = 4.dp, bottom = 6.dp),
            )
        }
        AetherSurface(
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            color = animatedContainerColor,
            contentColor = colors.onSurface,
            border = BorderStroke(animatedBorderWidth, animatedBorderColor),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = AetherTheme.dimensions.textFieldMinHeight)
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                        CompositionLocalProvider(LocalAetherContentColor provides iconColor) {
                            leadingIcon()
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        modifier = Modifier.fillMaxWidth(),
                        enabled = enabled,
                        readOnly = readOnly,
                        textStyle = typography.bodyLarge.copy(color = textColor),
                        keyboardOptions = keyboardOptions,
                        keyboardActions = keyboardActions,
                        singleLine = singleLine,
                        maxLines = if (singleLine) 1 else Int.MAX_VALUE,
                        minLines = if (singleLine) 1 else 3,
                        visualTransformation = visualTransformation,
                        interactionSource = interactionSource,
                        cursorBrush = SolidColor(if (hasError) colors.error else colors.primary),
                        decorationBox = { innerTextField ->
                            Box(contentAlignment = Alignment.CenterStart) {
                                if (value.isEmpty() && placeholder != null) {
                                    AetherText(
                                        text = placeholder,
                                        style = typography.bodyLarge,
                                        color = colors.onSurfaceVariant.copy(alpha = if (enabled) 0.72f else 0.38f),
                                        maxLines = 1,
                                    )
                                }
                                innerTextField()
                            }
                        },
                    )
                }
                if (trailingIcon != null) {
                    Spacer(Modifier.width(4.dp))
                    Box(Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                        CompositionLocalProvider(LocalAetherContentColor provides iconColor) {
                            trailingIcon()
                        }
                    }
                }
            }
        }
        if (errorText != null) {
            AetherText(
                text = errorText,
                style = typography.bodySmall,
                color = colors.error,
                modifier = Modifier.padding(start = 16.dp, top = 6.dp),
            )
        } else if (supportingText != null) {
            AetherText(
                text = supportingText,
                style = typography.bodySmall,
                color = labelColor,
                modifier = Modifier.padding(start = 16.dp, top = 6.dp),
            )
        }
    }
}
