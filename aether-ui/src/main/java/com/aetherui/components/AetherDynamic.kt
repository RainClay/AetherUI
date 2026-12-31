//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.MarqueeSpacing
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Animated numeric readout. The displayed value eases toward [value] whenever it
 * changes; pass [animated] = false for instant updates.
 */
@Composable
fun AetherAnimatedCounter(
    value: Float,
    modifier: Modifier = Modifier,
    style: TextStyle = AetherTheme.typography.headlineMedium,
    color: Color = Color.Unspecified,
    decimals: Int = 0,
    prefix: String = "",
    suffix: String = "",
    animated: Boolean = true,
    durationMillis: Int = 420,
) {
    val safeValue = if (value.isFinite()) value else 0f
    val shown by animateFloatAsState(
        targetValue = safeValue,
        animationSpec = if (animated) tween(durationMillis, easing = FastOutSlowInEasing) else tween(0),
        label = "aetherCounter",
    )
    AetherText(
        text = prefix + formatCounter(shown, decimals) + suffix,
        style = style,
        color = color,
        modifier = modifier,
        maxLines = 1,
    )
}

@Composable
fun AetherAnimatedCounter(
    value: Int,
    modifier: Modifier = Modifier,
    style: TextStyle = AetherTheme.typography.headlineMedium,
    color: Color = Color.Unspecified,
    prefix: String = "",
    suffix: String = "",
    animated: Boolean = true,
    durationMillis: Int = 420,
) {
    AetherAnimatedCounter(
        value = value.toFloat(),
        modifier = modifier,
        style = style,
        color = color,
        decimals = 0,
        prefix = prefix,
        suffix = suffix,
        animated = animated,
        durationMillis = durationMillis,
    )
}

internal fun formatCounter(value: Float, decimals: Int): String {
    val digits = decimals.coerceIn(0, 6)
    return if (digits == 0) {
        value.roundToInt().toString()
    } else {
        String.format(Locale.US, "%.${digits}f", value)
    }
}

/**
 * Small live-status dot with an optional pulse, paired with a monospace label.
 * [pulsing] = false keeps the dot static for reduced-motion contexts.
 */
@Composable
fun AetherLiveIndicator(
    label: String,
    modifier: Modifier = Modifier,
    color: Color = AetherTheme.colors.success,
    pulsing: Boolean = true,
) {
    val dotAlpha = if (pulsing) {
        val transition = rememberInfiniteTransition(label = "aetherLive")
        val alpha by transition.animateFloat(
            initialValue = 0.35f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(900),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "aetherLiveAlpha",
        )
        alpha
    } else {
        1f
    }
    Row(
        modifier = modifier.semantics {
            stateDescription = if (pulsing) "实时状态，正在更新" else "实时状态"
        },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = dotAlpha)),
        )
        Spacer(Modifier.width(8.dp))
        AetherText(
            text = label,
            style = AetherTheme.typography.labelMedium.copy(fontFamily = FontFamily.Monospace),
            color = color,
            maxLines = 1,
        )
    }
}

/**
 * Circular gauge with an animated sweep. [progress] is clamped to 0..1 and exposed
 * through [progressBarRangeInfo] semantics. Supply [content] for a custom center
 * readout; otherwise the rounded percentage is shown.
 */
@Composable
fun AetherGauge(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    strokeWidth: Dp = 10.dp,
    color: Color = AetherTheme.colors.primary,
    trackColor: Color = AetherTheme.colors.surfaceContainerHighest,
    animated: Boolean = true,
    content: (@Composable BoxScope.() -> Unit)? = null,
) {
    val target = progress.coerceIn(0f, 1f)
    val shown by animateFloatAsState(
        targetValue = target,
        animationSpec = if (animated) tween(600, easing = FastOutSlowInEasing) else tween(0),
        label = "aetherGauge",
    )
    Box(
        modifier = modifier
            .size(size)
            .semantics { progressBarRangeInfo = androidx.compose.ui.semantics.ProgressBarRangeInfo(target, 0f..1f) },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val inset = stroke / 2f
            val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            if (shown > 0f) {
                drawArc(
                    color = color,
                    startAngle = -90f,
                    sweepAngle = 360f * shown,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                )
            }
        }
        if (content != null) {
            content()
        } else {
            AetherText(
                text = "${(shown * 100f).roundToInt()}%",
                style = AetherTheme.typography.titleLarge,
                color = AetherTheme.colors.onSurface,
            )
        }
    }
}

/**
 * Always-scrolling single-line text, useful for overflowed titles or status tickers.
 * The horizontal velocity, repeat spacing and fade edge are configurable.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AetherMarquee(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = AetherTheme.typography.bodyMedium,
    color: Color = Color.Unspecified,
    velocity: Dp = 40.dp,
    spacing: Dp = 40.dp,
    iterations: Int = Int.MAX_VALUE,
) {
    AetherText(
        text = text,
        style = style,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Clip,
        modifier = modifier.basicMarquee(
            iterations = iterations,
            velocity = velocity,
            spacing = MarqueeSpacing(spacing),
        ),
    )
}
