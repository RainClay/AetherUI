//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

/**
 * Pill segmented control with a single selection pill that slides between segments,
 * MD3-style. Segment labels crossfade their content color; the pill is decorative and
 * does not intercept clicks.
 */
@Composable
fun AetherSegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    if (options.isEmpty()) return
    val colors = AetherTheme.colors
    val shapes = AetherTheme.shapes
    val typography = AetherTheme.typography
    val safeIndex = selectedIndex.coerceIn(0, options.lastIndex)
    val spacing = 2.dp

    AetherSurface(
        modifier = modifier,
        shape = shapes.segmented,
        color = colors.surfaceContainerHigh,
        contentColor = colors.onSurface,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.55f)),
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(3.dp),
        ) {
            val segmentWidth = (maxWidth - spacing * (options.size - 1).toFloat()) / options.size.toFloat()
            val targetOffset = segmentWidth * safeIndex.toFloat() + spacing * safeIndex.toFloat()
            val animatedOffset by animateDpAsState(
                targetValue = targetOffset,
                animationSpec = AetherMotion.emphasized(),
                label = "segmentOffset",
            )
            val animatedWidth by animateDpAsState(
                targetValue = segmentWidth,
                animationSpec = AetherMotion.emphasized(),
                label = "segmentWidth",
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
                        .clip(shapes.segmented)
                        .background(colors.surface),
                )
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(spacing),
                ) {
                    options.forEachIndexed { index, option ->
                        val selected = index == safeIndex
                        AetherSurface(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            shape = shapes.segmented,
                            color = Color.Transparent,
                            contentColor = if (selected) colors.primary else colors.onSurfaceVariant,
                            onClick = { onSelected(index) },
                            selected = selected,
                            enabled = enabled,
                            role = Role.Tab,
                            stateLayerColor = if (selected) colors.primary else colors.onSurfaceVariant,
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                AetherText(
                                    text = option,
                                    style = typography.labelLarge,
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
