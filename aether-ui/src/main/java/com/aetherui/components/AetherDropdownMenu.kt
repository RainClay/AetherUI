//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

/**
 * Anchored dropdown menu. Compose it as a sibling of the anchor inside the same Box;
 * the popup aligns to that Box. Callers close it after an item action.
 *
 * ```
 * Box {
 *     AetherButton("菜单", onClick = { expanded = true })
 *     AetherDropdownMenu(expanded, { expanded = false }) { ... }
 * }
 * ```
 */
@Composable
fun AetherDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    offset: DpOffset = DpOffset(0.dp, 4.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!expanded) return
    val colors = AetherTheme.colors
    val density = LocalDensity.current
    val offsetPx = IntOffset(
        x = with(density) { offset.x.roundToPx() },
        y = with(density) { offset.y.roundToPx() },
    )
    val positionProvider = remember(offsetPx) { MenuPositionProvider(offsetPx) }
    Popup(
        popupPositionProvider = positionProvider,
        onDismissRequest = onDismissRequest,
        properties = PopupProperties(focusable = true),
    ) {
        val transition = remember {
            MutableTransitionState(false).apply { targetState = true }
        }
        AnimatedVisibility(
            visibleState = transition,
            enter = fadeIn(tween(180, easing = AetherMotion.StandardEasing)) +
                scaleIn(
                    initialScale = 0.96f,
                    animationSpec = AetherMotion.gentle(),
                    transformOrigin = TransformOrigin(0f, 0f),
                ),
        ) {
            AetherSurface(
                modifier = modifier.widthIn(min = 188.dp, max = 320.dp),
                shape = AetherTheme.shapes.medium,
                color = colors.surfaceContainerHigh,
                contentColor = colors.onSurface,
                tonalElevation = 2.dp,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.45f)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    content = content,
                )
            }
        }
    }
}

/**
 * Menu row. The menu itself does not auto-dismiss, so invoke `onClick` and update the
 * expanded state in the caller (or close it in the callback).
 */
@Composable
fun AetherDropdownMenuItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingText: String? = null,
    enabled: Boolean = true,
    destructive: Boolean = false,
) {
    val colors = AetherTheme.colors
    val contentColor = if (destructive) colors.error else colors.onSurface
    AetherSurface(
        modifier = modifier.fillMaxWidth(),
        shape = RectangleShape,
        color = Color.Transparent,
        contentColor = contentColor,
        onClick = onClick,
        enabled = enabled,
        role = Role.Button,
        stateLayerColor = if (destructive) colors.error else colors.primary,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 44.dp)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leadingIcon != null) {
                Box(Modifier.size(20.dp), contentAlignment = Alignment.Center) { leadingIcon() }
                Spacer(Modifier.width(12.dp))
            }
            AetherText(
                text = text,
                style = AetherTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
                maxLines = 1,
            )
            if (trailingText != null) {
                Spacer(Modifier.width(12.dp))
                AetherText(
                    text = trailingText,
                    style = AetherTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
fun AetherDropdownMenuDivider() {
    AetherHorizontalDivider(
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
    )
}

/**
 * Places the menu under the anchor, flips above when there is not enough room, and
 * clamps horizontally to the window. RTL aligns to the anchor's end edge.
 */
private class MenuPositionProvider(
    private val offset: IntOffset,
) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val preferredX = if (layoutDirection == LayoutDirection.Rtl) {
            anchorBounds.right - popupContentSize.width - offset.x
        } else {
            anchorBounds.left + offset.x
        }
        val maxX = (windowSize.width - popupContentSize.width).coerceAtLeast(0)
        val x = preferredX.coerceIn(0, maxX)

        val below = anchorBounds.bottom + offset.y
        val above = anchorBounds.top - popupContentSize.height - offset.y
        val maxY = (windowSize.height - popupContentSize.height).coerceAtLeast(0)
        val y = if (below + popupContentSize.height <= windowSize.height) {
            below.coerceIn(0, maxY)
        } else {
            above.coerceIn(0, maxY)
        }
        return IntOffset(x, y)
    }
}
