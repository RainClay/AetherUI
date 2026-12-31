//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

/**
 * Miuix-style selection bar: a compact tonal track with one sliding primary-container
 * pill and semibold selected label. Intended for settings choices such as density; use
 * [AetherSegmentedControl] when a lighter surface pill and equal spacing are preferred.
 */
@Composable
fun AetherSelectionBar(
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    if (options.isEmpty()) return
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val shapes = AetherTheme.shapes
    val itemShape = shapes.button
    val safeIndex = selectedIndex.coerceIn(0, options.lastIndex)

    AetherSurface(
        modifier = modifier,
        shape = shapes.large,
        color = colors.surfaceContainerHigh,
        contentColor = colors.onSurface,
        border = null,
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
        ) {
            val segmentWidth = maxWidth / options.size.toFloat()
            val targetOffset = segmentWidth * safeIndex.toFloat()
            val animatedOffset by animateDpAsState(
                targetValue = targetOffset,
                animationSpec = AetherMotion.emphasized(),
                label = "selectionBarOffset",
            )
            val animatedWidth by animateDpAsState(
                targetValue = segmentWidth,
                animationSpec = AetherMotion.emphasized(),
                label = "selectionBarWidth",
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
            ) {
                Box(
                    modifier = Modifier
                        .offset { IntOffset(animatedOffset.roundToPx(), 0) }
                        .width(animatedWidth)
                        .fillMaxHeight()
                        .clip(itemShape)
                        .background(colors.primaryContainer),
                )
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    options.forEachIndexed { index, option ->
                        val selected = index == safeIndex
                        val labelColor by animateColorAsState(
                            targetValue = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                            animationSpec = AetherMotion.standard(),
                            label = "selectionBarLabel",
                        )
                        AetherSurface(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            shape = itemShape,
                            color = Color.Transparent,
                            contentColor = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                            onClick = { onSelected(index) },
                            selected = selected,
                            enabled = enabled,
                            role = Role.Tab,
                            stateLayerColor = colors.primary,
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                AetherText(
                                    text = option,
                                    style = typography.labelLarge.copy(
                                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                                    ),
                                    color = labelColor,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
