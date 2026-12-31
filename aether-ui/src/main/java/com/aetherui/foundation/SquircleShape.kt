//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.runtime.Immutable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sign
import kotlin.math.sin

/**
 * A superellipse ("squircle") rounded rectangle.
 *
 * With [power] = 2 the corners are circular; larger values (4 is the default, close to
 * the continuous corners used by HyperOS/Miuix) make the transition from edge to edge
 * smoother and are the reason cards and buttons feel "soft" without looking like pills.
 */
@Immutable
data class SquircleShape(
    val cornerRadius: Dp = 16.dp,
    val power: Float = 4f,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val radius = with(density) { cornerRadius.toPx() }
            .coerceAtMost(minOf(size.width, size.height) / 2f)
        if (radius <= 0f) return Outline.Rectangle(Rect(Offset.Zero, size))

        val exponent = 2f / power.coerceAtLeast(2f)
        val width = size.width
        val height = size.height
        val path = Path().apply {
            moveTo(radius, 0f)
            lineTo(width - radius, 0f)
            corner(width - radius, radius, radius, -90f, 0f, exponent)
            lineTo(width, height - radius)
            corner(width - radius, height - radius, radius, 0f, 90f, exponent)
            lineTo(radius, height)
            corner(radius, height - radius, radius, 90f, 180f, exponent)
            lineTo(0f, radius)
            corner(radius, radius, radius, 180f, 270f, exponent)
            close()
        }
        return Outline.Generic(path)
    }

    private fun Path.corner(
        cx: Float,
        cy: Float,
        radius: Float,
        startDegrees: Float,
        endDegrees: Float,
        exponent: Float,
    ) {
        val steps = 16
        for (i in 1..steps) {
            val angle = Math.toRadians(
                startDegrees + (endDegrees - startDegrees) * i / steps.toDouble(),
            )
            val c = cos(angle).toFloat()
            val s = sin(angle).toFloat()
            val x = cx + radius * sign(c) * abs(c).pow(exponent)
            val y = cy + radius * sign(s) * abs(s).pow(exponent)
            lineTo(x, y)
        }
    }
}
