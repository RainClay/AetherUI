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
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Base dialog: full-window scrim plus a 28dp squircle card. It fades/scales in, and the
 * card consumes taps so only the scrim or back gesture dismisses. Content is a
 * ColumnScope; add your own title, body and actions.
 */
@Composable
fun AetherDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(
        usePlatformDefaultWidth = false,
        decorFitsSystemWindows = false,
    ),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = properties,
    ) {
        val transition = remember {
            MutableTransitionState(false).apply { targetState = true }
        }
        Box(modifier = Modifier.fillMaxSize()) {
            AnimatedVisibility(
                visibleState = transition,
                modifier = Modifier.fillMaxSize(),
                enter = fadeIn(tween(220, easing = AetherMotion.StandardEasing)),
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
            AnimatedVisibility(
                visibleState = transition,
                modifier = Modifier.align(Alignment.Center),
                enter = fadeIn(tween(220, easing = AetherMotion.StandardEasing)) +
                    scaleIn(
                        initialScale = 0.94f,
                        animationSpec = AetherMotion.gentle(),
                    ),
                exit = fadeOut(tween(140, easing = AetherMotion.ExitEasing)) +
                    scaleOut(
                        targetScale = 0.96f,
                        animationSpec = tween(160, easing = AetherMotion.ExitEasing),
                    ),
            ) {
                AetherSurface(
                    modifier = modifier
                        .padding(24.dp)
                        .widthIn(max = 400.dp)
                        .pointerInput(Unit) { detectTapGestures { } },
                    shape = AetherTheme.shapes.dialog,
                    color = colors.surfaceContainerHigh,
                    contentColor = colors.onSurface,
                    tonalElevation = 2.dp,
                    shadowElevation = 8.dp,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        content = content,
                    )
                }
            }
        }
    }
}

/**
 * Convenience alert dialog. [onConfirm] is called as-is; dismiss the dialog from that
 * callback if the action succeeded. [onDismiss] defaults to [onDismissRequest].
 */
@Composable
fun AetherAlertDialog(
    onDismissRequest: () -> Unit,
    title: String,
    text: String,
    confirmText: String,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    destructive: Boolean = false,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    AetherDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        if (icon != null) {
            CompositionLocalProvider(LocalAetherContentColor provides colors.primary) {
                Box(Modifier.size(32.dp)) { icon() }
            }
            Spacer(Modifier.height(16.dp))
        }
        AetherText(
            text = title,
            style = typography.headlineSmall,
            maxLines = 2,
        )
        Spacer(Modifier.height(12.dp))
        AetherText(
            text = text,
            style = typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (dismissText != null) {
                AetherButton(
                    text = dismissText,
                    onClick = { (onDismiss ?: onDismissRequest)() },
                    variant = AetherButtonVariant.Text,
                )
            }
            AetherButton(
                text = confirmText,
                onClick = onConfirm,
                variant = if (destructive) AetherButtonVariant.Destructive else AetherButtonVariant.Primary,
            )
        }
    }
}
