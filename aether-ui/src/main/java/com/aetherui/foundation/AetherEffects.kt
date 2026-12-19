package com.aetherui.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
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
