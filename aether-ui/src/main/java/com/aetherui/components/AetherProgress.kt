//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme

/**
 * Linear progress. Pass a value in 0..1 for determinate progress, or null for an
 * indeterminate sweeping segment. Track and bar are both fully rounded.
 */
@Composable
fun AetherLinearProgressIndicator(
    progress: Float?,
    modifier: Modifier = Modifier,
    color: Color = AetherTheme.colors.primary,
    trackColor: Color = AetherTheme.colors.surfaceContainerHighest,
    thickness: Dp = 4.dp,
) {
    if (progress != null) {
        val value = progress.coerceIn(0f, 1f)
        Canvas(
            modifier = modifier
                .fillMaxWidth()
                .height(thickness)
                .clip(AetherTheme.shapes.full),
        ) {
            val radius = CornerRadius(size.height / 2f, size.height / 2f)
            drawRoundRect(color = trackColor, cornerRadius = radius)
            if (value > 0f) {
                drawRoundRect(
                    color = color,
                    size = Size(size.width * value, size.height),
                    cornerRadius = radius,
                )
            }
        }
    } else {
        val transition = rememberInfiniteTransition(label = "linearProgress")
        val fraction by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1300, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "linearProgressFraction",
        )
        Canvas(
            modifier = modifier
                .fillMaxWidth()
                .height(thickness)
                .clip(AetherTheme.shapes.full),
        ) {
            val radius = CornerRadius(size.height / 2f, size.height / 2f)
            drawRoundRect(color = trackColor, cornerRadius = radius)
            val segmentWidth = size.width * 0.36f
            val x = -segmentWidth + (size.width + segmentWidth) * fraction
            drawRoundRect(
                color = color,
                topLeft = Offset(x, 0f),
                size = Size(segmentWidth, size.height),
                cornerRadius = radius,
            )
        }
    }
}

/**
 * Circular progress. Determinate draws an arc from 12 o'clock; indeterminate rotates
 * a 270-degree arc. Diameter and stroke width are explicit so it can be used as a
 * drop-in WinUI ProgressRing replacement.
 */
@Composable
fun AetherCircularProgressIndicator(
    progress: Float?,
    modifier: Modifier = Modifier,
    diameter: Dp = 40.dp,
    strokeWidth: Dp = 4.dp,
    color: Color = AetherTheme.colors.primary,
    trackColor: Color = AetherTheme.colors.surfaceContainerHighest,
) {
    if (progress != null) {
        val value = progress.coerceIn(0f, 1f)
        Canvas(modifier = modifier.size(diameter)) {
            val stroke = strokeWidth.toPx()
            val inset = stroke / 2f
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            if (value > 0f) {
                drawArc(
                    color = color,
                    startAngle = -90f,
                    sweepAngle = 360f * value,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                )
            }
        }
    } else {
        val transition = rememberInfiniteTransition(label = "circularProgress")
        val rotation by transition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "circularProgressRotation",
        )
        Canvas(modifier = modifier.size(diameter)) {
            val stroke = strokeWidth.toPx()
            val inset = stroke / 2f
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            drawArc(
                color = color,
                startAngle = rotation - 90f,
                sweepAngle = 270f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }
    }
}
