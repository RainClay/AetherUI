//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

/** Whether the nearest [AetherSidebar] is collapsed; sidebar headers/items read this. */
val LocalAetherSidebarCollapsed = compositionLocalOf { false }

/**
 * Persistent, optionally collapsible navigation sidebar. Unlike the modal
 * [AetherNavigationDrawer], it lives in the layout and is suited to tablets, foldables
 * and desktop windows. The caller supplies header/content/footer; the width animates
 * between [width] and [collapsedWidth].
 */
@Composable
fun AetherSidebar(
    modifier: Modifier = Modifier,
    collapsed: Boolean = false,
    width: Dp = AetherTheme.dimensions.sidebarWidth,
    collapsedWidth: Dp = AetherTheme.dimensions.sidebarCollapsedWidth,
    containerColor: Color = AetherTheme.colors.surface,
    contentColor: Color = AetherTheme.colors.onSurface,
    header: @Composable ColumnScope.() -> Unit = {},
    footer: @Composable ColumnScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val animatedWidth by animateDpAsState(
        targetValue = if (collapsed) collapsedWidth else width,
        animationSpec = AetherMotion.emphasized(),
        label = "sidebarWidth",
    )
    val scrollState = rememberScrollState()

    CompositionLocalProvider(LocalAetherSidebarCollapsed provides collapsed) {
        Column(
            modifier = modifier
                .width(animatedWidth)
                .fillMaxHeight()
                .background(containerColor)
                .drawBehind {
                    val stroke = 1.dp.toPx()
                    drawLine(
                        color = colors.outlineVariant.copy(alpha = 0.35f),
                        start = Offset(size.width - stroke / 2, 0f),
                        end = Offset(size.width - stroke / 2, size.height),
                        strokeWidth = stroke,
                    )
                },
        ) {
            header()
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
                content = content,
            )
            AetherHorizontalDivider(color = colors.outlineVariant.copy(alpha = 0.4f))
            footer()
        }
    }
}

/** Sidebar header with a leading icon, title/subtitle and optional trailing action. */
@Composable
fun AetherSidebarHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val collapsed = LocalAetherSidebarCollapsed.current
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .padding(horizontal = if (collapsed) 12.dp else 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            Box(Modifier.size(32.dp), contentAlignment = Alignment.Center) { leadingIcon() }
        }
        if (!collapsed) {
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                AetherText(text = title, style = typography.titleMedium, maxLines = 1)
                if (subtitle != null) {
                    AetherText(
                        text = subtitle,
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                    )
                }
            }
            if (trailing != null) trailing()
        }
    }
}

/** A labelled group of sidebar items; the label is hidden while collapsed. */
@Composable
fun AetherSidebarSection(
    title: String? = null,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val collapsed = LocalAetherSidebarCollapsed.current
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Column(
        modifier = modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        if (title != null && !collapsed) {
            AetherText(
                text = title,
                style = typography.labelSmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 4.dp),
            )
        }
        content()
    }
}

/** A selectable sidebar row. Labels and trailing content hide when collapsed. */
@Composable
fun AetherSidebarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    trailing: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
) {
    val collapsed = LocalAetherSidebarCollapsed.current
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val shape = AetherTheme.shapes.medium
    AetherSurface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = if (selected) colors.secondaryContainer else Color.Transparent,
        contentColor = if (selected) colors.onSecondaryContainer else colors.onSurface,
        onClick = onClick,
        enabled = enabled,
        selected = selected,
        role = Role.Tab,
        stateLayerColor = colors.primary,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(AetherTheme.dimensions.sidebarItemHeight)
                .padding(horizontal = if (collapsed) 0.dp else 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = if (collapsed) Arrangement.Center else Arrangement.Start,
        ) {
            Box(Modifier.size(20.dp), contentAlignment = Alignment.Center) { icon() }
            if (!collapsed) {
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    AetherText(text = label, style = typography.bodyMedium, maxLines = 1)
                    if (supportingText != null) {
                        AetherText(
                            text = supportingText,
                            style = typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            maxLines = 1,
                        )
                    }
                }
                if (trailing != null) {
                    Spacer(Modifier.width(8.dp))
                    trailing()
                }
            }
        }
    }
}
