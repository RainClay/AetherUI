//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

private enum class AetherScaffoldSlot { TopBar, BottomBar, Content, Fab, Snackbar }

/**
 * Scaffold with overlay bars and content insets:
 *  - topBar / bottomBar draw above the content (which is measured full-screen);
 *  - content receives top/bottom padding equal to the measured bar heights, so a
 *    LazyColumn can apply it and scroll underneath translucent bars;
 *  - FAB and snackbar sit above the bottom bar; the snackbar is lifted above the FAB;
 *  - built-in bars handle system insets themselves. If a bar is omitted, the matching
 *    system bar inset is added to the content padding.
 */
@Composable
fun AetherScaffold(
    modifier: Modifier = Modifier,
    topBar: (@Composable () -> Unit)? = null,
    bottomBar: (@Composable () -> Unit)? = null,
    snackbarHost: (@Composable () -> Unit)? = null,
    floatingActionButton: (@Composable () -> Unit)? = null,
    containerColor: Color = AetherTheme.colors.background,
    contentColor: Color = AetherTheme.colors.onBackground,
    content: @Composable (PaddingValues) -> Unit,
) {
    val density = LocalDensity.current
    val statusBarInset = WindowInsets.statusBars.getTop(density)
    val navigationBarInset = WindowInsets.navigationBars.getBottom(density)
    SubcomposeLayout(
        modifier = modifier
            .fillMaxSize()
            .background(containerColor),
    ) { constraints ->
        val width = constraints.maxWidth
        val height = constraints.maxHeight
        val loose = constraints.copy(minWidth = 0, minHeight = 0)

        val topBarPlaceables = if (topBar != null) {
            subcompose(AetherScaffoldSlot.TopBar) { topBar() }.map { it.measure(loose) }
        } else {
            emptyList()
        }
        val bottomBarPlaceables = if (bottomBar != null) {
            subcompose(AetherScaffoldSlot.BottomBar) { bottomBar() }.map { it.measure(loose) }
        } else {
            emptyList()
        }
        val topBarHeight = topBarPlaceables.maxOfOrNull { it.height } ?: 0
        val bottomBarHeight = bottomBarPlaceables.maxOfOrNull { it.height } ?: 0
        val topInset = if (topBar != null) topBarHeight else statusBarInset
        val bottomInset = if (bottomBar != null) bottomBarHeight else navigationBarInset
        val contentPadding = PaddingValues(
            top = topInset.toDp(),
            bottom = bottomInset.toDp(),
        )

        val contentPlaceables = subcompose(AetherScaffoldSlot.Content) {
            CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                content(contentPadding)
            }
        }.map { it.measure(constraints) }

        val fabPlaceables = if (floatingActionButton != null) {
            subcompose(AetherScaffoldSlot.Fab) { floatingActionButton() }.map { it.measure(loose) }
        } else {
            emptyList()
        }
        val snackbarPlaceables = if (snackbarHost != null) {
            subcompose(AetherScaffoldSlot.Snackbar) { snackbarHost() }.map { it.measure(loose) }
        } else {
            emptyList()
        }
        val fabHeight = fabPlaceables.maxOfOrNull { it.height } ?: 0
        val fabWidth = fabPlaceables.maxOfOrNull { it.width } ?: 0
        val snackbarHeight = snackbarPlaceables.maxOfOrNull { it.height } ?: 0
        val snackbarWidth = snackbarPlaceables.maxOfOrNull { it.width } ?: 0
        val gap = 16.dp.roundToPx()
        val snackbarBottom = height - bottomInset - gap -
            (if (fabPlaceables.isNotEmpty()) fabHeight + gap else 0)

        layout(width, height) {
            contentPlaceables.forEach { it.place(0, 0) }
            topBarPlaceables.forEach { it.place(0, 0) }
            bottomBarPlaceables.forEach { it.place(0, height - bottomBarHeight) }
            fabPlaceables.forEach {
                it.place(
                    x = width - fabWidth - gap,
                    y = height - bottomInset - fabHeight - gap,
                )
            }
            snackbarPlaceables.forEach {
                it.place(
                    x = (width - snackbarWidth) / 2,
                    y = snackbarBottom - snackbarHeight,
                )
            }
        }
    }
}
