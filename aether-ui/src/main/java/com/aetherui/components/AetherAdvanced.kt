//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

/** A horizontal page-level banner with optional action; unlike InfoBar it has no title. */
@Composable
fun AetherBanner(
    message: String,
    modifier: Modifier = Modifier,
    severity: AetherInfoBarSeverity = AetherInfoBarSeverity.Info,
    icon: (@Composable () -> Unit)? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    dismissible: Boolean = false,
    onDismiss: (() -> Unit)? = null,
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
        modifier = modifier.fillMaxWidth(),
        shape = AetherTheme.shapes.medium,
        color = container,
        contentColor = content,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Box(Modifier.size(20.dp), contentAlignment = Alignment.Center) { icon() }
                Spacer(Modifier.width(10.dp))
            }
            AetherText(
                text = message,
                style = typography.bodyMedium,
                color = content,
                modifier = Modifier.weight(1f),
            )
            if (actionLabel != null && onAction != null) {
                Spacer(Modifier.width(10.dp))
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
            if (dismissible) {
                Spacer(Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onDismiss?.invoke() },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    AetherText(
                        text = "✕",
                        style = typography.labelMedium,
                        color = content,
                    )
                }
            }
        }
    }
}

/**
 * Bottom command bar for contextual actions. [actions] are aligned at the start and
 * [overflow] (usually a dropdown trigger) at the end; titles stay single-line.
 */
@Composable
fun AetherCommandBar(
    modifier: Modifier = Modifier,
    title: String? = null,
    subtitle: String? = null,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    overflow: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    AetherSurface(
        modifier = modifier.fillMaxWidth(),
        shape = AetherTheme.shapes.card,
        color = colors.surfaceContainer,
        contentColor = colors.onSurface,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.45f)),
        shadowElevation = 6.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (navigationIcon != null) {
                Box(Modifier.size(40.dp), contentAlignment = Alignment.Center) { navigationIcon() }
            }
            if (title != null) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp),
                ) {
                    AetherText(
                        text = title,
                        style = typography.titleSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (subtitle != null) {
                        AetherText(
                            text = subtitle,
                            style = typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            Row(
                modifier = if (title == null) Modifier.weight(1f) else Modifier,
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                actions()
            }
            if (overflow != null) {
                Box(Modifier.size(40.dp), contentAlignment = Alignment.Center) { overflow() }
            }
        }
    }
}

/**
 * Compact pagination control. [page] is zero-based; edges clamp instead of wrapping.
 * Shown as "< 3 / 8 >" with disabled edges and 40dp touch targets.
 */
@Composable
fun AetherPagination(
    page: Int,
    pageCount: Int,
    onPageChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = true,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val total = pageCount.coerceAtLeast(1)
    val current = page.coerceIn(0, total - 1)
    Row(
        modifier = modifier.semantics {
            stateDescription = "第 ${current + 1} 页，共 $total 页"
        },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        PageButton(
            label = "‹",
            enabled = current > 0,
            onClick = { onPageChange((current - 1).coerceAtLeast(0)) },
        )
        AetherText(
            text = if (compact) "${current + 1} / $total" else "第 ${current + 1} 页，共 $total 页",
            style = if (compact) {
                typography.labelLarge
            } else {
                typography.bodyMedium
            },
            color = colors.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 10.dp),
        )
        PageButton(
            label = "›",
            enabled = current < total - 1,
            onClick = { onPageChange((current + 1).coerceAtMost(total - 1)) },
        )
    }
}

@Composable
private fun PageButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val colors = AetherTheme.colors
    val background by animateColorAsState(
        targetValue = if (enabled) colors.surfaceContainerHigh else Color.Transparent,
        animationSpec = AetherMotion.standard(),
        label = "pageButtonBg",
    )
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(background)
            .border(
                width = 1.dp,
                color = if (enabled) colors.outlineVariant.copy(alpha = 0.6f) else Color.Transparent,
                shape = CircleShape,
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AetherText(
            text = label,
            style = AetherTheme.typography.titleMedium,
            color = if (enabled) colors.onSurface else colors.onSurface.copy(alpha = 0.38f),
        )
    }
}
