//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalAetherColors = staticCompositionLocalOf {
    AetherColorScheme.fromSeed(AetherDefaultSeed, dark = false)
}
val LocalAetherTypography = staticCompositionLocalOf { AetherTypography.Default }
val LocalAetherShapes = staticCompositionLocalOf { AetherShapes.Default }
val LocalAetherStyle = staticCompositionLocalOf { AetherStyle.Miuix }
val LocalAetherDimensions = staticCompositionLocalOf { AetherDimensions.Default }

/**
 * Content color inherited by text and icons. AetherUI keeps its own local instead of
 * depending on Material, so the library has no Material runtime dependency.
 */
val LocalAetherContentColor = compositionLocalOf { Color.Unspecified }

/**
 * Entry point:
 * ```
 * AetherTheme(
 *     darkTheme = isSystemInDarkTheme(),
 *     seedColor = AetherDefaultSeed,
 *     contrastLevel = AetherContrastLevel.Standard,
 *     variant = AetherColorVariant.TonalSpot,
 *     style = AetherStyle.Miuix,
 * ) {
 *     App()
 * }
 * ```
 */
@Composable
fun AetherTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    seedColor: Color = AetherDefaultSeed,
    contrastLevel: AetherContrastLevel = AetherContrastLevel.Standard,
    variant: AetherColorVariant = AetherColorVariant.TonalSpot,
    style: AetherStyle = AetherStyle.Miuix,
    colors: AetherColorScheme? = null,
    typography: AetherTypography = AetherTypography.forStyle(style),
    shapes: AetherShapes = AetherShapes.forStyle(style),
    dimensions: AetherDimensions = AetherDimensions.Default,
    content: @Composable () -> Unit,
) {
    val resolvedColors = colors ?: remember(seedColor, darkTheme, contrastLevel, variant) {
        AetherColorScheme.fromSeed(seedColor, darkTheme, contrastLevel, variant)
    }
    CompositionLocalProvider(
        LocalAetherColors provides resolvedColors,
        LocalAetherTypography provides typography,
        LocalAetherShapes provides shapes,
        LocalAetherStyle provides style,
        LocalAetherDimensions provides dimensions,
        LocalAetherContentColor provides resolvedColors.onBackground,
        content = content,
    )
}

/** Theme accessors, mirroring `MaterialTheme.colorScheme` / `MiuixTheme.colorScheme`. */
object AetherTheme {
    val colors: AetherColorScheme
        @Composable @ReadOnlyComposable get() = LocalAetherColors.current

    val typography: AetherTypography
        @Composable @ReadOnlyComposable get() = LocalAetherTypography.current

    val shapes: AetherShapes
        @Composable @ReadOnlyComposable get() = LocalAetherShapes.current

    val style: AetherStyle
        @Composable @ReadOnlyComposable get() = LocalAetherStyle.current

    val dimensions: AetherDimensions
        @Composable @ReadOnlyComposable get() = LocalAetherDimensions.current

    val contentColor: Color
        @Composable @ReadOnlyComposable get() = LocalAetherContentColor.current
}
