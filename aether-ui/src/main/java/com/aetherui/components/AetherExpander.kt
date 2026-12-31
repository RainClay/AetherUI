//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherChevronRight
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme

/**
 * WinUI-style expander: a 56dp header with title/subtitle and a chevron that rotates
 * 90 degrees, plus animated content. The header is the only click target.
 *
 * [stateDescription] is optional and localized by the caller, e.g. "已展开" / "已折叠".
 */
@Composable
fun AetherExpander(
    title: String,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
    stateDescription: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 90f else 0f,
        animationSpec = AetherMotion.emphasized(),
        label = "expanderChevron",
    )
    AetherSurface(
        modifier = modifier,
        shape = AetherTheme.shapes.large,
        color = AetherStyleDefaults.cardColor(),
        contentColor = colors.onSurface,
        tonalElevation = AetherStyleDefaults.cardTonalElevation(),
        border = AetherStyleDefaults.cardBorder(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            val headerModifier = if (stateDescription != null) {
                Modifier.semantics { this.stateDescription = stateDescription }
            } else {
                Modifier
            }
            AetherSurface(
                modifier = headerModifier,
                shape = RectangleShape,
                color = Color.Transparent,
                contentColor = colors.onSurface,
                onClick = { onExpandedChange(!expanded) },
                enabled = enabled,
                role = Role.Button,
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
                        androidx.compose.runtime.CompositionLocalProvider(
                            com.aetherui.theme.LocalAetherContentColor provides colors.onSurfaceVariant,
                        ) {
                            Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) { leadingIcon() }
                        }
                        Spacer(Modifier.width(12.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        AetherText(text = title, style = typography.bodyLarge)
                        if (subtitle != null) {
                            AetherText(
                                text = subtitle,
                                style = typography.bodySmall,
                                color = colors.onSurfaceVariant,
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Box(
                        modifier = Modifier.graphicsLayer { rotationZ = chevronRotation },
                    ) {
                        AetherChevronRight(color = colors.onSurfaceVariant)
                    }
                }
            }
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(
                    animationSpec = spring(dampingRatio = 0.86f, stiffness = 180f),
                    expandFrom = Alignment.Top,
                ) + fadeIn(
                    animationSpec = tween(220, easing = LinearOutSlowInEasing),
                ),
                exit = shrinkVertically(
                    animationSpec = spring(dampingRatio = 0.9f, stiffness = 220f),
                    shrinkTowards = Alignment.Top,
                ) + fadeOut(
                    animationSpec = tween(170, easing = AetherMotion.ExitEasing),
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    content = content,
                )
            }
        }
    }
}
