//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import kotlinx.coroutines.delay

/**
 * Tooltip on hover (mouse) or long press (touch).
 *
 * The wrapper is intended for non-interactive content such as an info icon or a hint
 * label: long-press detection consumes the gesture. If the anchor must remain
 * clickable, place the tooltip on a separate info icon instead of wrapping the button.
 */
@Composable
fun AetherTooltip(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable () -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val transition = remember { MutableTransitionState(false) }

    LaunchedEffect(visible) {
        transition.targetState = visible
    }
    LaunchedEffect(hovered) {
        if (enabled) visible = hovered
    }
    LaunchedEffect(visible, hovered) {
        if (visible && !hovered) {
            delay(2400)
            visible = false
        }
    }

    Box(
        modifier = modifier
            .hoverable(interactionSource = interactionSource, enabled = enabled)
            .pointerInput(enabled) {
                if (!enabled) return@pointerInput
                detectTapGestures(
                    onLongPress = { visible = true },
                )
            },
    ) {
        content()

        if (visible || transition.currentState || transition.targetState) {
            val density = LocalDensity.current
            val gap = with(density) { 8.dp.roundToPx() }
            val positionProvider = remember(gap) { TooltipPositionProvider(gap) }
            Popup(
                popupPositionProvider = positionProvider,
                onDismissRequest = { visible = false },
                properties = PopupProperties(focusable = false),
            ) {
                AnimatedVisibility(
                    visibleState = transition,
                    enter = fadeIn(tween(160, easing = AetherMotion.StandardEasing)) +
                        scaleIn(
                            initialScale = 0.94f,
                            animationSpec = AetherMotion.gentle(),
                            transformOrigin = TransformOrigin.Center,
                        ),
                    exit = fadeOut(tween(120, easing = AetherMotion.ExitEasing)) +
                        scaleOut(
                            targetScale = 0.96f,
                            animationSpec = tween(120, easing = AetherMotion.ExitEasing),
                        ),
                ) {
                    AetherSurface(
                        modifier = Modifier.widthIn(max = 260.dp),
                        shape = AetherTheme.shapes.small,
                        color = AetherTheme.colors.inverseSurface,
                        contentColor = AetherTheme.colors.inverseOnSurface,
                        shadowElevation = 6.dp,
                    ) {
                        AetherText(
                            text = text,
                            style = AetherTheme.typography.bodySmall,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Places the tooltip above the anchor, or below if there is not enough room; clamps
 * horizontally to the window.
 */
private class TooltipPositionProvider(
    private val gap: Int,
) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val x = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
        val maxX = (windowSize.width - popupContentSize.width).coerceAtLeast(0)
        val above = anchorBounds.top - popupContentSize.height - gap
        val below = anchorBounds.bottom + gap
        val maxY = (windowSize.height - popupContentSize.height).coerceAtLeast(0)
        val y = if (above >= 0) above else below.coerceIn(0, maxY)
        return IntOffset(x.coerceIn(0, maxX), y)
    }
}
