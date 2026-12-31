//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Modal navigation drawer that slides in from the start edge, with a tappable scrim.
 * The drawer stays composed while its exit animation runs. Header and content are
 * ColumnScope slots; the content column takes the remaining height so callers can put
 * a footer at the bottom with a weighted Spacer.
 *
 * [floating] = true insets the panel by 12dp inside the system bars and rounds all
 * corners with the style dialog shape; false keeps the classic full-height pane and
 * rounds only the end edge with [AetherShapes.drawer].
 */
@Composable
fun AetherNavigationDrawer(
    open: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    drawerWidth: Dp = 300.dp,
    floating: Boolean = false,
    header: @Composable ColumnScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val transition = remember { MutableTransitionState(false) }
    LaunchedEffect(open) {
        transition.targetState = open
    }
    if (!open && !transition.currentState && !transition.targetState) return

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
                exit = fadeOut(tween(160, easing = AetherMotion.ExitEasing)),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.scrim.copy(alpha = 0.32f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onDismissRequest,
                        ),
                )
            }
            val panelShape = if (floating) {
                AetherTheme.shapes.dialog
            } else {
                AetherTheme.shapes.drawer
            }
            val panelModifier = if (floating) {
                Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.86f)
                    .widthIn(max = drawerWidth)
            } else {
                Modifier
                    .fillMaxHeight()
                    .width(drawerWidth)
            }
            val panelInset = if (floating) {
                Modifier
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(12.dp)
            } else {
                Modifier
            }
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .then(panelInset),
            ) {
                AnimatedVisibility(
                    visibleState = transition,
                    enter = slideInHorizontally(
                        animationSpec = AetherMotion.gentle(),
                    ) { -it } + fadeIn(tween(200, easing = AetherMotion.StandardEasing)),
                    exit = slideOutHorizontally(
                        animationSpec = tween(220, easing = AetherMotion.ExitEasing),
                    ) { -it } + fadeOut(tween(160, easing = AetherMotion.ExitEasing)),
                ) {
                    AetherSurface(
                        modifier = modifier
                            .then(panelModifier)
                            .pointerInput(Unit) { detectTapGestures { } },
                        shape = panelShape,
                        color = colors.surfaceContainerHigh,
                        contentColor = colors.onSurface,
                        tonalElevation = 2.dp,
                        shadowElevation = 8.dp,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .then(
                                    if (floating) {
                                        Modifier
                                    } else {
                                        Modifier
                                            .statusBarsPadding()
                                            .navigationBarsPadding()
                                    },
                                )
                                .padding(vertical = 12.dp),
                        ) {
                            Column(Modifier.fillMaxWidth(), content = header)
                            AetherHorizontalDivider(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .padding(horizontal = 12.dp),
                                content = content,
                            )
                        }
                    }
                }
            }
        }
    }
}

/** A drawer row with a rounded selected container and an optional trailing badge. */
@Composable
fun AetherNavigationDrawerItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    badge: (@Composable () -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val contentColor = when {
        !enabled -> colors.onSurface.copy(alpha = 0.38f)
        selected -> colors.onSecondaryContainer
        else -> colors.onSurface
    }
    AetherSurface(
        modifier = modifier.fillMaxWidth(),
        shape = AetherTheme.shapes.medium,
        color = if (selected) colors.secondaryContainer else Color.Transparent,
        contentColor = contentColor,
        onClick = onClick,
        selected = selected,
        enabled = enabled,
        role = Role.Tab,
        stateLayerColor = if (selected) colors.onSecondaryContainer else colors.primary,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CompositionLocalProvider(LocalAetherContentColor provides contentColor) {
                Box(Modifier.width(24.dp)) { icon() }
            }
            Spacer(Modifier.width(12.dp))
            AetherText(
                text = label,
                style = typography.bodyLarge,
                modifier = Modifier.weight(1f),
                maxLines = 1,
            )
            if (badge != null) {
                Spacer(Modifier.width(8.dp))
                badge()
            }
        }
    }
}
