//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherIcon
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Search field with a leading search glyph, focused accent border, IME Search action
 * and an animated clear button. Controlled API: [value] / [onValueChange].
 *
 * [leadingIcon] defaults to a built-in search glyph; pass an empty lambda to hide it.
 * [trailingContent] sits before the clear button; set [showClearButton] to false if the
 * custom trailing content owns the clear action.
 */
@Composable
fun AetherSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search",
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    showClearButton: Boolean = true,
    clearContentDescription: String = "Clear",
    onClear: (() -> Unit)? = null,
    shape: Shape = AetherTheme.shapes.search,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val interactionSource = remember { MutableInteractionSource() }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focused by interactionSource.collectIsFocusedAsState()
    val textColor = if (enabled) colors.onSurface else colors.onSurface.copy(alpha = 0.38f)
    val hintColor = colors.onSurfaceVariant.copy(alpha = if (enabled) 0.72f else 0.38f)
    val iconColor = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.38f)
    val containerColor = when {
        !enabled -> colors.surfaceContainerLow.copy(alpha = 0.6f)
        focused -> colors.surface
        else -> colors.surfaceContainerHigh
    }
    val borderColor = when {
        !enabled -> colors.outline.copy(alpha = 0.38f)
        focused -> colors.primary
        else -> colors.outlineVariant.copy(alpha = 0.55f)
    }
    val animatedContainerColor by animateColorAsState(
        targetValue = containerColor,
        animationSpec = AetherMotion.standard(),
        label = "searchBarContainer",
    )
    val animatedBorderColor by animateColorAsState(
        targetValue = borderColor,
        animationSpec = AetherMotion.standard(),
        label = "searchBarBorder",
    )
    val animatedBorderWidth by animateDpAsState(
        targetValue = if (focused && enabled) 2.dp else 1.dp,
        animationSpec = AetherMotion.standard(),
        label = "searchBarBorderWidth",
    )

    AetherSurface(
        modifier = modifier,
        shape = shape,
        color = animatedContainerColor,
        contentColor = colors.onSurface,
        border = BorderStroke(animatedBorderWidth, animatedBorderColor),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.size(22.dp), contentAlignment = Alignment.Center) {
                CompositionLocalProvider(LocalAetherContentColor provides iconColor) {
                    if (leadingIcon != null) {
                        leadingIcon()
                    } else {
                        AetherIcon(
                            imageVector = SearchGlyph,
                            contentDescription = null,
                            tint = iconColor,
                            size = 20.dp,
                        )
                    }
                }
            }
            Spacer(Modifier.width(12.dp))
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester),
                enabled = enabled,
                singleLine = true,
                textStyle = typography.bodyLarge.copy(color = textColor),
                cursorBrush = SolidColor(colors.primary),
                interactionSource = interactionSource,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        onSearch(value)
                        keyboardController?.hide()
                    },
                ),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (value.isEmpty()) {
                            AetherText(
                                text = placeholder,
                                style = typography.bodyLarge,
                                color = hintColor,
                                maxLines = 1,
                            )
                        }
                        innerTextField()
                    }
                },
            )
            if (trailingContent != null) {
                Spacer(Modifier.width(4.dp))
                trailingContent()
            }
            AnimatedVisibility(
                visible = enabled && showClearButton && value.isNotEmpty(),
                enter = fadeIn(tween(140, easing = AetherMotion.StandardEasing)) +
                    scaleIn(initialScale = 0.9f, animationSpec = AetherMotion.gentle()),
                exit = fadeOut(tween(100, easing = AetherMotion.ExitEasing)) +
                    scaleOut(targetScale = 0.9f, animationSpec = tween(100, easing = AetherMotion.ExitEasing)),
            ) {
                AetherIconButton(
                    onClick = {
                        onClear?.invoke() ?: onValueChange("")
                        focusRequester.requestFocus()
                    },
                    contentDescription = clearContentDescription,
                    size = 36.dp,
                    contentColor = colors.onSurfaceVariant,
                ) {
                    AetherIcon(
                        imageVector = CloseGlyph,
                        contentDescription = null,
                        size = 16.dp,
                    )
                }
            }
        }
    }
}

private val SearchGlyph: ImageVector by lazy {
    ImageVector.Builder(
        name = "AetherSearch",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(15.5f, 14f)
            horizontalLineToRelative(-0.79f)
            lineToRelative(-0.28f, -0.27f)
            curveTo(15.41f, 12.59f, 16f, 11.11f, 16f, 9.5f)
            curveTo(16f, 5.91f, 13.09f, 3f, 9.5f, 3f)
            reflectiveCurveTo(3f, 5.91f, 3f, 9.5f)
            reflectiveCurveTo(5.91f, 16f, 9.5f, 16f)
            curveToRelative(1.61f, 0f, 3.09f, -0.59f, 4.23f, -1.57f)
            lineToRelative(0.27f, 0.28f)
            verticalLineToRelative(0.79f)
            lineToRelative(5f, 4.99f)
            lineTo(20.49f, 19f)
            lineToRelative(-4.99f, -5f)
            close()
            moveTo(9.5f, 14f)
            curveTo(7.01f, 14f, 5f, 11.99f, 5f, 9.5f)
            reflectiveCurveTo(7.01f, 5f, 9.5f, 5f)
            reflectiveCurveTo(14f, 7.01f, 14f, 9.5f)
            reflectiveCurveTo(11.99f, 14f, 9.5f, 14f)
            close()
        }
    }.build()
}

private val CloseGlyph: ImageVector by lazy {
    ImageVector.Builder(
        name = "AetherClose",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(19f, 6.41f)
            lineTo(17.59f, 5f)
            lineTo(12f, 10.59f)
            lineTo(6.41f, 5f)
            lineTo(5f, 6.41f)
            lineTo(10.59f, 12f)
            lineTo(5f, 17.59f)
            lineTo(6.41f, 19f)
            lineTo(12f, 13.41f)
            lineTo(17.59f, 19f)
            lineTo(19f, 17.59f)
            lineTo(13.41f, 12f)
            close()
        }
    }.build()
}
