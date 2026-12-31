//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * Filter chip. Selected chips use the secondary container role; unselected chips are
 * outlined. Semantics are checkbox-like, matching Material filter chips.
 */
@Composable
fun AetherChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    AetherSurface(
        modifier = modifier.height(32.dp),
        shape = AetherTheme.shapes.chip,
        color = if (selected) colors.secondaryContainer else Color.Transparent,
        contentColor = if (selected) colors.onSecondaryContainer else colors.onSurfaceVariant,
        border = if (selected) null else BorderStroke(1.dp, colors.outlineVariant),
        onClick = onClick,
        selected = selected,
        enabled = enabled,
        role = Role.Checkbox,
        pressScale = 0.96f,
        stateLayerColor = if (selected) colors.onSecondaryContainer else colors.primary,
    ) {
        Row(
            modifier = Modifier
                .height(32.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leadingIcon != null) {
                Box(Modifier.size(16.dp), contentAlignment = Alignment.Center) { leadingIcon() }
                Spacer(Modifier.width(6.dp))
            }
            AetherText(
                text = label,
                style = AetherTheme.typography.labelMedium,
                maxLines = 1,
            )
        }
    }
}
