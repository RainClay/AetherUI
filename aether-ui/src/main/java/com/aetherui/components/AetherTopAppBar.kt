//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Top app bar with two densities and two container styles. [largeTitle] mirrors
 * WinUI/Miuix: a slim action row plus a 28sp title block; otherwise it is a compact
 * 56dp Fluent-style bar.
 *
 * With [compact] = true the bar becomes a floating 28dp surface with 12dp side margins
 * and a 6dp top gap below the status bar. [surfaceModifier] is applied to that floating
 * surface (after clipping) and is only used in compact mode; pass a Haze effect here.
 * [showBottomDivider] is ignored in compact mode.
 */
@Composable
fun AetherTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    largeTitle: Boolean = false,
    compact: Boolean = false,
    containerColor: Color = AetherTheme.colors.surface,
    contentColor: Color = AetherTheme.colors.onSurface,
    showBottomDivider: Boolean = false,
    surfaceModifier: Modifier = Modifier,
) {
    if (compact) {
        val colors = AetherTheme.colors
        val shape = AetherTheme.shapes.dialog
        Column(
            modifier = modifier
                .fillMaxWidth()
                .statusBarsPadding(),
        ) {
            AetherSurface(
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .fillMaxWidth()
                    .clip(shape)
                    .then(surfaceModifier),
                shape = shape,
                color = containerColor,
                contentColor = contentColor,
                tonalElevation = 2.dp,
                shadowElevation = 8.dp,
                border = AetherStyleDefaults.cardBorder(),
            ) {
                TopBarContent(
                    title = title,
                    subtitle = subtitle,
                    navigationIcon = navigationIcon,
                    actions = actions,
                    largeTitle = largeTitle,
                    contentColor = contentColor,
                )
            }
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(containerColor)
                .statusBarsPadding(),
        ) {
            TopBarContent(
                title = title,
                subtitle = subtitle,
                navigationIcon = navigationIcon,
                actions = actions,
                largeTitle = largeTitle,
                contentColor = contentColor,
            )
            if (showBottomDivider) {
                AetherHorizontalDivider()
            }
        }
    }
}

@Composable
private fun TopBarContent(
    title: String,
    subtitle: String?,
    navigationIcon: (@Composable () -> Unit)?,
    actions: @Composable RowScope.() -> Unit,
    largeTitle: Boolean,
    contentColor: Color,
) {
    val typography = AetherTheme.typography
    val dimensions = AetherTheme.dimensions
    Column(modifier = Modifier.fillMaxWidth()) {
    if (largeTitle) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensions.largeTopAppBarHeaderHeight)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (navigationIcon != null) {
                CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                    Box(Modifier.padding(start = 4.dp)) { navigationIcon() }
                }
            } else {
                Spacer(Modifier.width(12.dp))
            }
            Spacer(Modifier.weight(1f))
            CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                Row(
                    modifier = Modifier.padding(end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    content = actions,
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
        ) {
            AnimatedTopBarText(
                text = title,
                style = typography.headlineMedium,
                color = contentColor,
                maxLines = 2,
                label = "topBarLargeTitle",
            )
            if (subtitle != null) {
                Spacer(Modifier.height(4.dp))
                AnimatedTopBarText(
                    text = subtitle,
                    style = typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.72f),
                    maxLines = 2,
                    label = "topBarLargeSubtitle",
                )
            }
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensions.topAppBarHeight)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (navigationIcon != null) {
                CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                    Box(Modifier.padding(start = 4.dp)) { navigationIcon() }
                }
            } else {
                Spacer(Modifier.width(12.dp))
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = if (navigationIcon == null) 12.dp else 4.dp),
            ) {
                AnimatedTopBarText(
                    text = title,
                    style = typography.titleLarge,
                    color = contentColor,
                    maxLines = 1,
                    label = "topBarTitle",
                )
                if (subtitle != null) {
                    AnimatedTopBarText(
                        text = subtitle,
                        style = typography.bodySmall,
                        color = contentColor.copy(alpha = 0.72f),
                        maxLines = 1,
                        label = "topBarSubtitle",
                    )
                }
            }
            CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                Row(
                    modifier = Modifier.padding(end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    content = actions,
                )
            }
        }
    }
    }
}

@Composable
private fun AnimatedTopBarText(
    text: String,
    style: TextStyle,
    color: Color,
    maxLines: Int,
    label: String,
) {
    Crossfade(
        targetState = text,
        animationSpec = tween(220, easing = AetherMotion.StandardEasing),
        label = label,
    ) { current ->
        AetherText(
            text = current,
            style = style,
            color = color,
            maxLines = maxLines,
        )
    }
}
