//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.setProgress
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme
import kotlin.math.round

/**
 * Custom slider: 4dp track, 18dp thumb, optional discrete ticks. Dragging updates by
 * absolute position, so it stays correct even if recomposition is delayed.
 */
@Composable
fun AetherSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    val colors = AetherTheme.colors
    val stepCount = steps.coerceAtLeast(0)
    val start = minOf(valueRange.start, valueRange.endInclusive)
    val end = maxOf(valueRange.start, valueRange.endInclusive)
    val coerced = value.coerceIn(start, end)
    val fraction = if (end > start) ((coerced - start) / (end - start)).coerceIn(0f, 1f) else 0f
    val intervals = stepCount + 1
    val currentOnValueChange by rememberUpdatedState(onValueChange)
    val currentOnFinished by rememberUpdatedState(onValueChangeFinished)

    fun snap(raw: Float): Float {
        val clamped = raw.coerceIn(0f, 1f)
        return if (stepCount > 0) {
            (round(clamped * intervals) / intervals.toFloat()).coerceIn(0f, 1f)
        } else {
            clamped
        }
    }

    fun emitFromFraction(raw: Float) {
        if (end <= start) return
        currentOnValueChange(start + (end - start) * snap(raw))
    }

    fun emitFromX(x: Float, width: Float, inset: Float) {
        if (!enabled) return
        val usable = (width - inset * 2f).coerceAtLeast(1f)
        emitFromFraction((x - inset) / usable)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.38f }
            .semantics {
                progressBarRangeInfo = ProgressBarRangeInfo(coerced, start..end, stepCount)
                if (enabled) {
                    setProgress { target ->
                        emitFromFraction(
                            if (end > start) (target.coerceIn(start, end) - start) / (end - start) else 0f,
                        )
                        true
                    }
                }
            }
            .pointerInput(enabled, start, end, stepCount) {
                if (!enabled) return@pointerInput
                val inset = 10.dp.toPx()
                detectTapGestures { offset ->
                    emitFromX(offset.x, size.width.toFloat(), inset)
                    currentOnFinished?.invoke()
                }
            }
            .pointerInput(enabled, start, end, stepCount) {
                if (!enabled) return@pointerInput
                val inset = 10.dp.toPx()
                detectDragGestures(
                    onDragStart = { offset ->
                        emitFromX(offset.x, size.width.toFloat(), inset)
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        emitFromX(change.position.x, size.width.toFloat(), inset)
                    },
                    onDragEnd = { currentOnFinished?.invoke() },
                    onDragCancel = { currentOnFinished?.invoke() },
                )
            },
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val inset = 10.dp.toPx()
            val trackHeight = 4.dp.toPx()
            val centerY = size.height / 2f
            val startX = inset
            val endX = size.width - inset
            val thumbX = startX + (endX - startX) * fraction
            drawLine(
                color = colors.surfaceContainerHighest,
                start = Offset(startX, centerY),
                end = Offset(endX, centerY),
                strokeWidth = trackHeight,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = colors.primary,
                start = Offset(startX, centerY),
                end = Offset(thumbX, centerY),
                strokeWidth = trackHeight,
                cap = StrokeCap.Round,
            )
            if (stepCount > 0) {
                for (i in 0..intervals) {
                    val x = startX + (endX - startX) * i / intervals.toFloat()
                    drawCircle(
                        color = colors.outline.copy(alpha = 0.65f),
                        radius = 1.5.dp.toPx(),
                        center = Offset(x, centerY),
                    )
                }
            }
            drawCircle(
                color = colors.primary,
                radius = 9.dp.toPx(),
                center = Offset(thumbX, centerY),
            )
            drawCircle(
                color = colors.surface,
                radius = 3.dp.toPx(),
                center = Offset(thumbX, centerY),
            )
        }
    }
}
