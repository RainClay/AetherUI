//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

@Composable
private fun AetherRadioVisual(
    selected: Boolean,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val ringColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.outline,
        animationSpec = AetherMotion.standard(),
        label = "radioRing",
    )
    val dotColor by animateColorAsState(
        targetValue = if (selected) colors.primary else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "radioDot",
    )
    Canvas(
        modifier = modifier
            .size(20.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.38f },
    ) {
        val strokeWidth = if (selected) 2.dp.toPx() else 1.5.dp.toPx()
        drawCircle(
            color = ringColor,
            radius = size.minDimension / 2f - strokeWidth / 2f,
            style = Stroke(width = strokeWidth),
        )
        if (selected) {
            drawCircle(color = dotColor, radius = size.minDimension * 0.27f)
        }
    }
}

@Composable
fun AetherRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.88f else 1f,
        animationSpec = AetherMotion.emphasized(),
        label = "radioScale",
    )
    Box(
        modifier = modifier
            .size(48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .selectable(
                selected = selected,
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.RadioButton,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AetherRadioVisual(selected = selected, enabled = enabled)
    }
}

/**
 * Settings row with a radio button. The whole row is selectable with RadioButton
 * semantics; the visual radio is non-interactive so there is only one touch target.
 */
@Composable
fun AetherRadioRow(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    AetherSurface(
        modifier = modifier,
        shape = RectangleShape,
        color = Color.Transparent,
        contentColor = colors.onSurface,
        onClick = onClick,
        selected = selected,
        enabled = enabled,
        role = Role.RadioButton,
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
                AetherRadioVisual(selected = selected, enabled = enabled)
            }
        }
    }
}
