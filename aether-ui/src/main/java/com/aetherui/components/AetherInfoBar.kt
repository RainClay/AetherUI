//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

enum class AetherInfoBarSeverity { Info, Success, Warning, Error }

/**
 * WinUI InfoBar: a tonal card with a 4dp severity stripe, optional icon, title and
 * message. Action label sits at the trailing edge; it is not auto-dismissible so the
 * caller keeps full control over lifecycle.
 */
@Composable
fun AetherInfoBar(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    severity: AetherInfoBarSeverity = AetherInfoBarSeverity.Info,
    icon: (@Composable () -> Unit)? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val container: Color
    val content: Color
    val accent: Color
    when (severity) {
        AetherInfoBarSeverity.Info -> {
            container = colors.infoContainer
            content = colors.onInfoContainer
            accent = colors.info
        }
        AetherInfoBarSeverity.Success -> {
            container = colors.successContainer
            content = colors.onSuccessContainer
            accent = colors.success
        }
        AetherInfoBarSeverity.Warning -> {
            container = colors.warningContainer
            content = colors.onWarningContainer
            accent = colors.warning
        }
        AetherInfoBarSeverity.Error -> {
            container = colors.errorContainer
            content = colors.onErrorContainer
            accent = colors.error
        }
    }

    AetherSurface(
        modifier = modifier,
        shape = AetherTheme.shapes.medium,
        color = container,
        contentColor = content,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.24f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accent),
            )
            Row(
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                if (icon != null) {
                    CompositionLocalProvider(LocalAetherContentColor provides content) {
                        Box(Modifier.size(20.dp)) { icon() }
                    }
                    Spacer(Modifier.width(10.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    AetherText(
                        text = title,
                        style = typography.titleSmall,
                        color = content,
                    )
                    Spacer(Modifier.height(2.dp))
                    AetherText(
                        text = message,
                        style = typography.bodySmall,
                        color = content.copy(alpha = 0.86f),
                    )
                }
                if (actionLabel != null && onAction != null) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(AetherTheme.shapes.small)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onAction,
                            )
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                    ) {
                        AetherText(
                            text = actionLabel,
                            style = typography.labelMedium,
                            color = content,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}
