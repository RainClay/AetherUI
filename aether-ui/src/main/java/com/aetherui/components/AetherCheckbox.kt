//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

@Composable
private fun AetherCheckboxVisual(
    checked: Boolean,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val shapes = AetherTheme.shapes
    val background by animateColorAsState(
        targetValue = if (checked) colors.primary else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "checkboxBackground",
    )
    val borderColor by animateColorAsState(
        targetValue = if (checked) colors.primary else colors.outline,
        animationSpec = AetherMotion.standard(),
        label = "checkboxBorder",
    )
    val checkColor by animateColorAsState(
        targetValue = if (checked) colors.onPrimary else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "checkboxCheck",
    )
    Box(
        modifier = modifier
            .size(20.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.38f }
            .clip(shapes.extraSmall)
            .background(background)
            .then(if (checked) Modifier else Modifier.border(1.5.dp, borderColor, shapes.extraSmall)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.size(14.dp)) {
            val strokeWidth = 2.dp.toPx()
            val path = Path().apply {
                moveTo(size.width * 0.14f, size.height * 0.52f)
                lineTo(size.width * 0.40f, size.height * 0.77f)
                lineTo(size.width * 0.88f, size.height * 0.22f)
            }
            drawPath(
                path = path,
                color = checkColor,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )
        }
    }
}

/**
 * WinUI-flavoured checkbox: 4dp rounded square, accent fill with a drawn check mark.
 * The visual is 20dp but the touch target is 48dp.
 */
@Composable
fun AetherCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.88f else 1f,
        animationSpec = AetherMotion.emphasized(),
        label = "checkboxScale",
    )
    Box(
        modifier = modifier
            .size(48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .toggleable(
                value = checked,
                onValueChange = onCheckedChange,
                enabled = enabled,
                role = Role.Checkbox,
                interactionSource = interactionSource,
                indication = null,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AetherCheckboxVisual(checked = checked, enabled = enabled)
    }
}

/**
 * Settings row with a checkbox. The whole row toggles; the visual checkbox does not
 * create a second click target or accessibility node.
 */
@Composable
fun AetherCheckboxRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val state = if (checked) ToggleableState.On else ToggleableState.Off
    AetherSurface(
        modifier = modifier.semantics { toggleableState = state },
        shape = RectangleShape,
        color = Color.Transparent,
        contentColor = colors.onSurface,
        onClick = { onCheckedChange(!checked) },
        enabled = enabled,
        role = Role.Checkbox,
        stateLayerColor = colors.primary,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = AetherTheme.dimensions.listRowMinHeight)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leadingIcon != null) {
                Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) { leadingIcon() }
                Spacer(Modifier.width(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                AetherText(text = title, style = typography.bodyLarge)
                if (supportingText != null) {
                    AetherText(
                        text = supportingText,
                        style = typography.bodySmall,
                        color = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.38f),
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Box(Modifier.clearAndSetSemantics { }) {
                AetherCheckboxVisual(checked = checked, enabled = enabled)
            }
        }
    }
}
