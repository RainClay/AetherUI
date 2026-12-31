//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor
import kotlinx.coroutines.launch

/**
 * Bottom sheet with a drag handle, rounded top corners, and both enter and exit
 * animations. The dialog stays composed while the exit runs, so dismissing with the
 * scrim or back feels continuous. Drag the handle down to dismiss; the content area
 * remains independently scrollable.
 *
 * Content is a scrollable ColumnScope, so do not nest a LazyColumn inside.
 */
@Composable
fun AetherBottomSheet(
    show: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val transition = remember { MutableTransitionState(false) }
    val dragOffset = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    LaunchedEffect(show) {
        transition.targetState = show
        if (show) dragOffset.snapTo(0f)
    }
    if (!show && !transition.currentState && !transition.targetState) return

    val colors = AetherTheme.colors
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        Box(Modifier.fillMaxSize()) {
            AnimatedVisibility(
                visibleState = transition,
                modifier = Modifier.fillMaxSize(),
                enter = fadeIn(tween(200, easing = AetherMotion.StandardEasing)),
                exit = fadeOut(tween(180, easing = AetherMotion.ExitEasing)),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.scrim.copy(alpha = 0.32f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            enabled = show,
                            onClick = onDismissRequest,
                        ),
                )
            }
            AnimatedVisibility(
                visibleState = transition,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = slideInVertically(
                    animationSpec = AetherMotion.gentle(),
                ) { it } + fadeIn(tween(220, easing = AetherMotion.StandardEasing)),
                exit = slideOutVertically(
                    animationSpec = tween(240, easing = AetherMotion.ExitEasing),
                ) { it } + fadeOut(tween(180, easing = AetherMotion.ExitEasing)),
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    Column(
                        modifier = modifier
                            .widthIn(max = 640.dp)
                            .fillMaxWidth()
                            .graphicsLayer { translationY = dragOffset.value }
                            .clip(AetherTheme.shapes.sheet)
                            .background(colors.surfaceContainerHigh)
                            .navigationBarsPadding()
                            .imePadding()
                            .pointerInput(Unit) { detectTapGestures { } }
                            .padding(top = 10.dp, bottom = 16.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(28.dp)
                                .pointerInput(Unit) {
                                    detectVerticalDragGestures(
                                        onDragEnd = {
                                            val threshold = 96.dp.toPx()
                                            if (dragOffset.value > threshold) {
                                                onDismissRequest()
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
                                        onVerticalDrag = { change, dragAmount ->
                                            change.consume()
                                            scope.launch {
                                                dragOffset.snapTo(
                                                    (dragOffset.value + dragAmount).coerceAtLeast(0f),
                                                )
                                            }
                                        },
                                    )
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(36.dp)
                                    .height(4.dp)
                                    .clip(AetherTheme.shapes.full)
                                    .background(colors.outlineVariant),
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        CompositionLocalProvider(
                            LocalAetherContentColor provides colors.onSurface,
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .verticalScroll(rememberScrollState()),
                                content = content,
                            )
                        }
                    }
                }
            }
        }
    }
}
