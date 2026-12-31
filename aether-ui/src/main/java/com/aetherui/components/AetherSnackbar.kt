//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.abs

/**
 * Simple non-suspending snackbar state. Call [show] from any callback; the host
 * dismisses it after four seconds and restarts the timer when [show] is called again.
 */
@Stable
class AetherSnackbarHostState {
    internal var message by mutableStateOf<String?>(null)
        private set
    internal var actionLabel by mutableStateOf<String?>(null)
        private set
    internal var action by mutableStateOf<(() -> Unit)?>(null)
        private set
    internal var token by mutableIntStateOf(0)
        private set

    fun show(
        message: String,
        actionLabel: String? = null,
        onAction: (() -> Unit)? = null,
    ) {
        this.message = message
        this.actionLabel = actionLabel
        this.action = onAction
        this.token += 1
    }

    fun dismiss() {
        message = null
        actionLabel = null
        action = null
    }
}

/**
 * Host for [AetherSnackbarHostState]. Place it in [AetherScaffold]'s snackbarHost slot
 * so it sits above the bottom bar and lifts over a FAB. Swipe horizontally to dismiss;
 * the action button remains independently clickable.
 */
@Composable
fun AetherSnackbarHost(
    state: AetherSnackbarHostState,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val currentMessage = state.message
    var lastMessage by remember { mutableStateOf("") }
    var lastActionLabel by remember { mutableStateOf<String?>(null) }
    if (currentMessage != null) {
        lastMessage = currentMessage
        lastActionLabel = state.actionLabel
    }
    val action = state.action
    val dragOffset = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val dismissThreshold = with(density) { 120.dp.toPx() }

    LaunchedEffect(state.token) {
        dragOffset.snapTo(0f)
        if (state.message != null) {
            delay(4000)
            state.dismiss()
        }
    }

    AnimatedVisibility(
        visible = currentMessage != null,
        modifier = modifier,
        enter = fadeIn(tween(220, easing = AetherMotion.StandardEasing)) +
            slideInVertically(animationSpec = AetherMotion.gentle()) { it / 3 },
        exit = fadeOut(tween(160, easing = AetherMotion.ExitEasing)) +
            slideOutVertically(tween(200, easing = AetherMotion.ExitEasing)) { it / 3 },
    ) {
        AetherSurface(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .graphicsLayer {
                    translationX = dragOffset.value
                    alpha = 1f - (abs(dragOffset.value) / (dismissThreshold * 3f)).coerceIn(0f, 0.55f)
                }
                .pointerInput(Unit) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (abs(dragOffset.value) > dismissThreshold) {
                                state.dismiss()
                            } else {
                                scope.launch {
                                    dragOffset.animateTo(
                                        targetValue = 0f,
                                        animationSpec = AetherMotion.emphasized(),
                                    )
                                }
                            }
                        },
                        onDragCancel = {
                            scope.launch {
                                dragOffset.animateTo(
                                    targetValue = 0f,
                                    animationSpec = AetherMotion.emphasized(),
                                )
                            }
                        },
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            scope.launch {
                                dragOffset.snapTo(dragOffset.value + dragAmount)
                            }
                        },
                    )
                },
            shape = AetherTheme.shapes.medium,
            color = colors.inverseSurface,
            contentColor = colors.inverseOnSurface,
            shadowElevation = 6.dp,
        ) {
            Row(
                modifier = Modifier
                    .padding(start = 16.dp, end = 8.dp, top = 6.dp, bottom = 6.dp)
                    .heightIn(min = 44.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AetherText(
                    text = lastMessage,
                    style = typography.bodyMedium,
                    modifier = Modifier.weight(1f),
                    maxLines = 2,
                )
                if (lastActionLabel != null) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(AetherTheme.shapes.small)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) {
                                action?.invoke()
                                state.dismiss()
                            }
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        AetherText(
                            text = lastActionLabel.orEmpty(),
                            style = typography.labelLarge,
                            color = colors.inversePrimary,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}
