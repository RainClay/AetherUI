//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Spacing scale shared by screens, cards and settings groups. */
object AetherSpacing {
    val xxs = 2.dp
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
    val xxxl = 48.dp
    val screenHorizontal = 16.dp
}

/**
 * Component dimensions that can be replaced through [AetherTheme]. Copy the default
 * and change only the metrics a design needs; every AetherUI component reads the
 * nearest value from `AetherTheme.dimensions`.
 */
@Immutable
data class AetherDimensions(
    val topAppBarHeight: Dp = 56.dp,
    val largeTopAppBarHeaderHeight: Dp = 48.dp,
    val navigationBarHeight: Dp = 76.dp,
    val navigationRailWidth: Dp = 80.dp,
    val sidebarWidth: Dp = 264.dp,
    val sidebarCollapsedWidth: Dp = 76.dp,
    val sidebarItemHeight: Dp = 44.dp,
    val navigationBarIndicatorWidth: Dp = 64.dp,
    val navigationBarIndicatorHeight: Dp = 32.dp,
    val navigationBarItemTopPadding: Dp = 8.dp,
    val navigationBarItemBottomPadding: Dp = 6.dp,
    val navigationBarIconLabelSpacing: Dp = 4.dp,
    val navigationBarBottomGap: Dp = 12.dp,
    val buttonHeightSmall: Dp = 32.dp,
    val buttonHeightMedium: Dp = 40.dp,
    val buttonHeightLarge: Dp = 48.dp,
    val textFieldMinHeight: Dp = 56.dp,
    val listRowMinHeight: Dp = 56.dp,
    val switchWidth: Dp = 52.dp,
    val switchHeight: Dp = 32.dp,
    val switchThumb: Dp = 24.dp,
    val fabSize: Dp = 56.dp,
    val extendedFabHeight: Dp = 56.dp,
    val extendedFabIconSize: Dp = 24.dp,
) {
    companion object {
        val Default = AetherDimensions()
    }
}

/** Deprecated compatibility facade; prefer `AetherTheme.dimensions`. */
@Deprecated("Use AetherTheme.dimensions or AetherDimensions.Default")
object AetherSizes {
    val topAppBarHeight = AetherDimensions.Default.topAppBarHeight
    val largeTopAppBarHeaderHeight = AetherDimensions.Default.largeTopAppBarHeaderHeight
    val navigationBarHeight = AetherDimensions.Default.navigationBarHeight
    val navigationRailWidth = AetherDimensions.Default.navigationRailWidth
    val buttonHeightSmall = AetherDimensions.Default.buttonHeightSmall
    val buttonHeightMedium = AetherDimensions.Default.buttonHeightMedium
    val buttonHeightLarge = AetherDimensions.Default.buttonHeightLarge
    val textFieldMinHeight = AetherDimensions.Default.textFieldMinHeight
    val listRowMinHeight = AetherDimensions.Default.listRowMinHeight
    val switchWidth = AetherDimensions.Default.switchWidth
    val switchHeight = AetherDimensions.Default.switchHeight
    val switchThumb = AetherDimensions.Default.switchThumb
}
