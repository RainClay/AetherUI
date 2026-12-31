//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

@Composable
private fun AetherSwitchVisual(
    checked: Boolean,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val dimensions = AetherTheme.dimensions
    val trackColor by animateColorAsState(
        targetValue = if (checked) colors.primary else colors.surfaceContainerHighest,
        animationSpec = AetherMotion.standard(),
        label = "switchTrack",
    )
    val borderColor by animateColorAsState(
        targetValue = if (checked) Color.Transparent else colors.outlineVariant,
        animationSpec = AetherMotion.standard(),
        label = "switchBorder",
    )
    val thumbColor by animateColorAsState(
        targetValue = if (checked) colors.onPrimary else colors.surface,
        animationSpec = AetherMotion.standard(),
        label = "switchThumb",
    )
    val thumbBorderColor by animateColorAsState(
        targetValue = if (checked) Color.Transparent else colors.outlineVariant,
        animationSpec = AetherMotion.standard(),
        label = "switchThumbBorder",
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) dimensions.switchWidth - dimensions.switchThumb - 4.dp else 4.dp,
        animationSpec = AetherMotion.emphasized(),
        label = "switchThumbOffset",
    )
    Box(
        modifier = modifier
            .size(dimensions.switchWidth, dimensions.switchHeight)
            .graphicsLayer { alpha = if (enabled) 1f else 0.38f }
            .clip(AetherTheme.shapes.full)
            .background(trackColor)
            .border(1.dp, borderColor, AetherTheme.shapes.full),
    ) {
        Box(
            modifier = Modifier
                .offset { IntOffset(thumbOffset.roundToPx(), 0) }
                .align(Alignment.CenterStart)
                .size(dimensions.switchThumb)
                .clip(CircleShape)
                .background(thumbColor)
                .border(1.dp, thumbBorderColor, CircleShape),
        )
    }
}

/**
 * A WinUI-style toggle switch: compact 52x32 track, 24dp thumb, accent track when on.
 * The whole 52x32 area is the touch target.
 */
@Composable
fun AetherSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val dimensions = AetherTheme.dimensions
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.94f else 1f,
        animationSpec = AetherMotion.emphasized(),
        label = "switchScale",
    )
    Box(
        modifier = modifier
            .size(dimensions.switchWidth, dimensions.switchHeight)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .toggleable(
                value = checked,
                onValueChange = onCheckedChange,
                enabled = enabled,
                role = Role.Switch,
                interactionSource = interactionSource,
                indication = null,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AetherSwitchVisual(checked = checked, enabled = enabled)
    }
}

/**
 * Settings row with a switch. The whole row toggles (like Miuix's SwitchPreference),
 * while the switch itself is visual only; this avoids nested click targets.
 */
@Composable
fun AetherSwitchRow(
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
        role = Role.Switch,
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
                AetherSwitchVisual(checked = checked, enabled = enabled)
            }
        }
    }
}
