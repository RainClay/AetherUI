//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherChevronRight
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Miuix-style settings group: optional section title (16dp inside the 12dp gutter,
 * aligning with card text), then one squircle card holding rows and 16dp-inset
 * dividers. Groups bring their own 12dp bottom spacing.
 */
@Composable
fun AetherSettingsGroup(
    modifier: Modifier = Modifier,
    title: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 0.dp)
            .padding(bottom = 12.dp),
    ) {
        if (title != null) {
            AetherText(
                text = title,
                style = AetherTheme.typography.labelLarge,
                color = colors.primary,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
            )
        }
        AetherSurface(
            modifier = Modifier.fillMaxWidth(),
            shape = AetherTheme.shapes.card,
            color = AetherStyleDefaults.cardColor(),
            contentColor = colors.onSurface,
            tonalElevation = AetherStyleDefaults.cardTonalElevation(),
            border = AetherStyleDefaults.cardBorder(),
        ) {
            Column(content = content)
        }
    }
}

/** Divider between rows inside a [AetherSettingsGroup]; 16dp inset aligns with text. */
@Composable
fun AetherSettingsDivider() {
    AetherHorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
}

/**
 * Standard settings row: optional leading icon, title + supporting text, optional
 * trailing control and chevron. If [onClick] is provided the whole row is clickable.
 */
@Composable
fun AetherSettingRow(
    title: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    showChevron: Boolean = false,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val secondary = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.38f)
    AetherSurface(
        modifier = modifier,
        shape = RectangleShape,
        color = Color.Transparent,
        contentColor = colors.onSurface,
        onClick = onClick,
        enabled = enabled,
        role = if (onClick != null) Role.Button else null,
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
                CompositionLocalProvider(LocalAetherContentColor provides secondary) {
                    Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) { leadingIcon() }
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                AetherText(text = title, style = typography.bodyLarge)
                if (supportingText != null) {
                    AetherText(
                        text = supportingText,
                        style = typography.bodySmall,
                        color = secondary,
                    )
                }
            }
            if (trailing != null) {
                Spacer(Modifier.width(12.dp))
                CompositionLocalProvider(LocalAetherContentColor provides secondary) {
                    trailing()
                }
            }
            if (showChevron) {
                Spacer(Modifier.width(6.dp))
                AetherChevronRight(color = secondary)
            }
        }
    }
}
