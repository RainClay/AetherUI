//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme

/**
 * Primary tabs with an animated 2dp indicator. The indicator is 55% of a segment,
 * capped at 56dp, so it stays proportional on phones and readable on tablets.
 *
 * With [compact] = true tabs use a fixed 96dp width (or less if the row is narrower)
 * and the group is centered instead of stretching edge-to-edge.
 *
 * Use [AetherTabRow] for content-level tabs. Bottom navigation and segmented controls
 * are separate components with different semantics.
 */
@Composable
fun AetherTabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showDivider: Boolean = true,
    compact: Boolean = false,
) {
    if (tabs.isEmpty()) return
    val colors = AetherTheme.colors
    val safeIndex = selectedIndex.coerceIn(0, tabs.lastIndex)
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val itemWidth = aetherTabItemWidth(maxWidth, tabs.size, compact)
        val groupWidth = aetherTabGroupWidth(itemWidth, tabs.size)
        val indicatorWidth = minOf(itemWidth * 0.55f, 56.dp)
        val targetOffset = itemWidth * safeIndex + (itemWidth - indicatorWidth) / 2f
        val indicatorOffset by animateDpAsState(
            targetValue = targetOffset,
            animationSpec = AetherMotion.emphasized(),
            label = "tabIndicatorOffset",
        )
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                horizontalArrangement = if (compact) Arrangement.Center else Arrangement.Start,
            ) {
                tabs.forEachIndexed { index, title ->
                    val selected = index == safeIndex
                    AetherSurface(
                        modifier = if (compact) {
                            Modifier
                                .width(itemWidth)
                                .fillMaxHeight()
                        } else {
                            Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        },
                        shape = RectangleShape,
                        color = Color.Transparent,
                        contentColor = if (selected) colors.primary else colors.onSurfaceVariant,
                        onClick = { onSelected(index) },
                        selected = selected,
                        enabled = enabled,
                        role = Role.Tab,
                        stateLayerColor = colors.primary,
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            AetherText(
                                text = title,
                                style = AetherTheme.typography.labelLarge,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .width(groupWidth)
                        .fillMaxHeight()
                        .background(
                            if (showDivider) {
                                colors.outlineVariant.copy(alpha = 0.5f)
                            } else {
                                Color.Transparent
                            },
                        ),
                ) {
                    Box(
                        modifier = Modifier
                            .offset { IntOffset(indicatorOffset.roundToPx(), 0) }
                            .width(indicatorWidth)
                            .fillMaxHeight()
                            .clip(AetherStyleDefaults.tabIndicatorShape())
                            .background(colors.primary),
                    )
                }
            }
        }
    }
}


internal fun aetherTabItemWidth(maxWidth: androidx.compose.ui.unit.Dp, count: Int, compact: Boolean): androidx.compose.ui.unit.Dp {
    if (count <= 0) return 0.dp
    return if (compact) {
        minOf(96.dp, maxWidth / count.toFloat())
    } else {
        maxWidth / count.toFloat()
    }
}

internal fun aetherTabGroupWidth(itemWidth: androidx.compose.ui.unit.Dp, count: Int): androidx.compose.ui.unit.Dp =
    itemWidth * count.toFloat()
