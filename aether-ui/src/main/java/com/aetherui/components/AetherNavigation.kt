//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherDimensions
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Bottom navigation. Items use a 64x32 secondary-container pill and fill the bar
 * evenly; call [AetherNavigationBarItem] as a direct child.
 *
 * With [compact] = true the bar becomes a centered floating pill with 16dp side margins
 * and a 420dp maximum width. In that mode [showTopDivider] is ignored.
 */
private val LocalNavigationBarHeight = compositionLocalOf { AetherDimensions.Default.navigationBarHeight }

@Composable
fun AetherNavigationBar(
    modifier: Modifier = Modifier,
    containerColor: Color = AetherTheme.colors.surface,
    contentColor: Color = AetherTheme.colors.onSurface,
    showTopDivider: Boolean = false,
    compact: Boolean = false,
    height: Dp = AetherTheme.dimensions.navigationBarHeight,
    content: @Composable RowScope.() -> Unit,
) {
    val shape = AetherStyleDefaults.navigationBarShape()
    val dimensions = AetherTheme.dimensions
    if (compact) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .padding(bottom = dimensions.navigationBarBottomGap),
            contentAlignment = Alignment.Center,
        ) {
            AetherSurface(
                modifier = Modifier.widthIn(max = 420.dp),
                shape = shape,
                color = containerColor,
                contentColor = contentColor,
                tonalElevation = 2.dp,
                shadowElevation = 8.dp,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height)
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CompositionLocalProvider(LocalNavigationBarHeight provides height) {
                        content()
                    }
                }
            }
        }
    } else {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(containerColor)
                .navigationBarsPadding(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CompositionLocalProvider(LocalNavigationBarHeight provides height) {
                    content()
                }
            }
            if (showTopDivider) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(AetherTheme.colors.outlineVariant.copy(alpha = 0.5f)),
                )
            }
        }
    }
}

@Composable
fun RowScope.AetherNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    badge: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val dimensions = AetherTheme.dimensions
    val focusManager = LocalFocusManager.current
    val indicatorColor by animateColorAsState(
        targetValue = if (selected) colors.secondaryContainer else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "navBarIndicator",
    )
    val iconTint by animateColorAsState(
        targetValue = if (selected) colors.onSecondaryContainer else colors.onSurfaceVariant,
        animationSpec = AetherMotion.standard(),
        label = "navBarIconTint",
    )
    val labelColor by animateColorAsState(
        targetValue = if (selected) colors.onSurface else colors.onSurfaceVariant,
        animationSpec = AetherMotion.standard(),
        label = "navBarLabelColor",
    )
    AetherSurface(
        modifier = modifier
            .weight(1f)
            .height(LocalNavigationBarHeight.current),
        shape = AetherTheme.shapes.large,
        color = Color.Transparent,
        contentColor = labelColor,
        onClick = {
            focusManager.clearFocus(force = true)
            onClick()
        },
        selected = selected,
        enabled = enabled,
        role = Role.Tab,
        stateLayerColor = colors.primary,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = dimensions.navigationBarItemTopPadding,
                    bottom = dimensions.navigationBarItemBottomPadding,
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .width(dimensions.navigationBarIndicatorWidth)
                        .height(dimensions.navigationBarIndicatorHeight)
                        .clip(AetherStyleDefaults.navIndicatorShape())
                        .background(indicatorColor),
                    contentAlignment = Alignment.Center,
                ) {
                    CompositionLocalProvider(
                        LocalAetherContentColor provides if (enabled) iconTint else iconTint.copy(alpha = 0.38f),
                    ) {
                        icon()
                    }
                }
                if (badge != null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-6).dp, y = (-4).dp),
                    ) {
                        badge()
                    }
                }
            }
            Spacer(Modifier.height(dimensions.navigationBarIconLabelSpacing))
            AetherText(
                text = label,
                style = typography.labelMedium,
                color = if (enabled) labelColor else labelColor.copy(alpha = 0.38f),
                maxLines = 1,
            )
        }
    }
}

/**
 * Navigation rail for tablets, foldables and landscape windows. The selected item
 * combines an MD3 pill with a 3dp Fluent accent bar on the leading edge.
 */
@Composable
fun AetherNavigationRail(
    modifier: Modifier = Modifier,
    containerColor: Color = AetherTheme.colors.surface,
    contentColor: Color = AetherTheme.colors.onSurface,
    header: @Composable ColumnScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .width(AetherTheme.dimensions.navigationRailWidth)
            .fillMaxHeight()
            .background(containerColor)
            .navigationBarsPadding()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        header()
        Spacer(Modifier.height(8.dp))
        content()
    }
}

@Composable
fun AetherNavigationRailItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    badge: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val focusManager = LocalFocusManager.current
    val indicatorColor by animateColorAsState(
        targetValue = if (selected) colors.secondaryContainer else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "navRailIndicator",
    )
    val iconTint by animateColorAsState(
        targetValue = if (selected) colors.onSecondaryContainer else colors.onSurfaceVariant,
        animationSpec = AetherMotion.standard(),
        label = "navRailIconTint",
    )
    val labelColor by animateColorAsState(
        targetValue = if (selected) colors.onSurface else colors.onSurfaceVariant,
        animationSpec = AetherMotion.standard(),
        label = "navRailLabelColor",
    )
    val accentAlpha by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = AetherMotion.standard(),
        label = "navRailAccent",
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
    ) {
        AetherSurface(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            shape = AetherTheme.shapes.large,
            color = Color.Transparent,
            contentColor = labelColor,
            onClick = {
                focusManager.clearFocus(force = true)
                onClick()
            },
            selected = selected,
            enabled = enabled,
            role = Role.Tab,
            stateLayerColor = colors.primary,
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .width(56.dp)
                            .height(32.dp)
                            .clip(AetherStyleDefaults.navIndicatorShape())
                            .background(indicatorColor),
                        contentAlignment = Alignment.Center,
                    ) {
                        CompositionLocalProvider(
                            LocalAetherContentColor provides if (enabled) iconTint else iconTint.copy(alpha = 0.38f),
                        ) {
                            icon()
                        }
                    }
                    if (badge != null) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 4.dp, y = (-4).dp),
                        ) {
                            badge()
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                AetherText(
                    text = label,
                    style = typography.labelMedium,
                    color = if (enabled) labelColor else labelColor.copy(alpha = 0.38f),
                    maxLines = 1,
                )
            }
        }
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .width(3.dp)
                .height(24.dp)
                .graphicsLayer { alpha = accentAlpha }
                .clip(AetherStyleDefaults.navIndicatorShape())
                .background(colors.primary),
        )
    }
}
