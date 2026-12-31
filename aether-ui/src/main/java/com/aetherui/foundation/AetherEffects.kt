//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme

/**
 * A Mica-inspired backdrop: a neutral base, three low-chroma radial glows tinted by
 * the current seed, and a top sheen. It is intentionally a self-contained gradient
 * mesh rather than real wallpaper sampling, so it works on every Android version.
 *
 * Place it on the root container, then let translucent cards and the top app bar
 * sit on top of it.
 */
@Composable
fun Modifier.aetherMicaBackground(
    baseColor: Color = AetherTheme.colors.background,
    glowStrength: Float = 1f,
): Modifier {
    val colors = AetherTheme.colors
    val dark = colors.background.luminance() < 0.5f
    val primaryAlpha = (if (dark) 0.24f else 0.16f) * glowStrength
    val tertiaryAlpha = (if (dark) 0.16f else 0.12f) * glowStrength
    val secondaryAlpha = (if (dark) 0.12f else 0.10f) * glowStrength
    return drawBehind {
        drawRect(color = baseColor)
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(baseColor, colors.surfaceContainerLow),
            ),
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(colors.primary.copy(alpha = primaryAlpha), Color.Transparent),
                center = Offset(size.width * 0.12f, size.height * 0.06f),
                radius = size.width * 0.95f,
            ),
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(colors.tertiary.copy(alpha = tertiaryAlpha), Color.Transparent),
                center = Offset(size.width * 0.96f, size.height * 0.24f),
                radius = size.width * 0.78f,
            ),
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(colors.secondary.copy(alpha = secondaryAlpha), Color.Transparent),
                center = Offset(size.width * 0.22f, size.height * 0.96f),
                radius = size.width * 0.85f,
            ),
        )
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (dark) 0.035f else 0.22f),
                    Color.Transparent,
                ),
                endY = size.height * 0.42f,
            ),
        )
    }
}

/**
 * Translucent, softly bordered surface. Combine with [aetherMicaBackground] for an
 * Acrylic-like card; the border is brighter on the top edge to mimic a light source.
 */
@Composable
fun Modifier.aetherAcrylic(
    shape: Shape = AetherTheme.shapes.card,
    tint: Color = AetherTheme.colors.surfaceContainer,
    alpha: Float = 0.82f,
): Modifier {
    val colors = AetherTheme.colors
    val dark = colors.background.luminance() < 0.5f
    val topBorder = Color.White.copy(alpha = if (dark) 0.12f else 0.60f)
    val bottomBorder = Color.White.copy(alpha = if (dark) 0.03f else 0.22f)
    return this
        .clip(shape)
        .background(
            Brush.verticalGradient(
                listOf(
                    tint.copy(alpha = alpha.coerceIn(0f, 1f)),
                    tint.copy(alpha = (alpha * 0.86f).coerceIn(0f, 1f)),
                ),
            ),
        )
        .border(
            width = 1.dp,
            brush = Brush.verticalGradient(listOf(topBorder, bottomBorder)),
            shape = shape,
        )
}


/**
 * Liquid-glass surface: translucent tint, a soft moving specular highlight, a bottom
 * lens shadow and a bright optical edge. It is a self-contained optical effect (no
 * backdrop sampling), so it works on every Android version. Combine it with a colorful
 * backdrop or with Haze at the app level if you also want real background blur.
 */
@Composable
fun Modifier.aetherLiquidGlass(
    shape: Shape = AetherTheme.shapes.card,
    tint: Color = AetherTheme.colors.surface,
    intensity: Float = 1f,
    animated: Boolean = true,
): Modifier {
    val colors = AetherTheme.colors
    val dark = colors.background.luminance() < 0.5f
    val strength = intensity.coerceIn(0f, 1.5f)
    val tintAlpha = tint.alpha.coerceIn(0f, 1f)
    val transition = rememberInfiniteTransition(label = "liquidGlass")
    val sheen: State<Float> = if (animated) {
        transition.animateFloat(
            initialValue = 0.12f,
            targetValue = 0.88f,
            animationSpec = infiniteRepeatable(
                animation = tween(4600, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "liquidGlassSheen",
        )
    } else {
        remember { mutableStateOf(0.35f) }
    }
    val topAlpha = (if (dark) 0.14f else 0.22f) * strength * tintAlpha
    val bottomAlpha = (if (dark) 0.05f else 0.06f) * strength * tintAlpha
    val highlightAlpha = (if (dark) 0.22f else 0.34f) * strength
    val edgeAlpha = (if (dark) 0.55f else 0.85f) * strength

    return this
        .clip(shape)
        .background(
            Brush.verticalGradient(
                listOf(
                    tint.copy(alpha = topAlpha),
                    tint.copy(alpha = bottomAlpha),
                ),
            ),
        )
        .drawBehind {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = highlightAlpha),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * sheen.value, -size.height * 0.18f),
                    radius = size.width * 0.95f,
                ),
            )
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.White.copy(alpha = 0.14f * strength),
                        Color.Transparent,
                    ),
                    start = Offset(size.width * (sheen.value - 0.55f), 0f),
                    end = Offset(size.width * (sheen.value + 0.15f), size.height),
                ),
            )
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.Black.copy(alpha = 0.06f * strength),
                    ),
                    startY = size.height * 0.62f,
                    endY = size.height,
                ),
            )
        }
        .border(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = edgeAlpha),
                    Color.White.copy(alpha = 0.08f),
                    Color.White.copy(alpha = edgeAlpha * 0.62f),
                ),
            ),
            shape = shape,
        )
}
