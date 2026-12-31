//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.aetherui.theme.AetherTheme

/**
 * Placeholder surface for loading states. With [animated] = true a single soft
 * highlight sweeps across the block; pass false to respect reduced motion or keep
 * static layouts still. The caller controls size and shape through [modifier] / [shape].
 */
@Composable
fun AetherSkeleton(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.small,
    animated: Boolean = true,
    color: Color = AetherTheme.colors.surfaceContainerHighest,
) {
    val colors = AetherTheme.colors
    val shimmer = if (animated) {
        val transition = rememberInfiniteTransition(label = "aetherSkeleton")
        val value by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1100, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "aetherSkeletonShimmer",
        )
        value
    } else {
        0f
    }
    Box(
        modifier = modifier
            .clip(shape)
            .background(color)
            .drawBehind {
                if (animated) {
                    val width = size.width
                    val x = (shimmer * 2f - 1f) * width
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.Transparent,
                                colors.surface.copy(alpha = 0.38f),
                                Color.Transparent,
                            ),
                            start = Offset(x - width * 0.5f, 0f),
                            end = Offset(x + width * 0.5f, size.height),
                        ),
                    )
                }
            },
    )
}
