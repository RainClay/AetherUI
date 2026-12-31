//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import com.materialkolor.dynamiccolor.DynamicColor
import com.materialkolor.dynamiccolor.MaterialDynamicColors
import com.materialkolor.hct.Hct
import com.materialkolor.palettes.TonalPalette
import com.materialkolor.scheme.DynamicScheme
import com.materialkolor.scheme.SchemeContent
import com.materialkolor.scheme.SchemeExpressive
import com.materialkolor.scheme.SchemeFidelity
import com.materialkolor.scheme.SchemeMonochrome
import com.materialkolor.scheme.SchemeNeutral
import com.materialkolor.scheme.SchemeTonalSpot
import com.materialkolor.scheme.SchemeVibrant
import kotlin.math.roundToInt

/** The seed that gives AetherUI its default Fluent/M3 blue. */
val AetherDefaultSeed = Color(0xFF2F6BFF)

/**
 * Semantic color roles, shaped like Material 3 but with extra roles for WinUI-style
 * info bars (info / success / warning) and the AetherUI surface ladder.
 *
 * Components only read roles; they never hard-code a color. Use [fromSeed] to generate
 * a coherent light or dark scheme, or [copy] a role to brand a single surface.
 */
@Immutable
data class AetherColorScheme(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceContainerLowest: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val outline: Color,
    val outlineVariant: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
    val inverseSurface: Color,
    val inverseOnSurface: Color,
    val inversePrimary: Color,
    val scrim: Color,
) {
    /** Best readable content color for [background]; prefers exact role pairs. */
    fun contentColorFor(background: Color): Color = when {
        background.alpha == 0f -> onSurface
        else -> when (background) {
        primary -> onPrimary
        primaryContainer -> onPrimaryContainer
        secondary -> onSecondary
        secondaryContainer -> onSecondaryContainer
        tertiary -> onTertiary
        tertiaryContainer -> onTertiaryContainer
        background -> onBackground
        surface,
        surfaceContainerLowest,
        surfaceContainerLow,
        surfaceContainer,
        surfaceContainerHigh,
        surfaceContainerHighest,
        -> onSurface
        surfaceVariant -> onSurfaceVariant
        error -> onError
        errorContainer -> onErrorContainer
        success -> onSuccess
        successContainer -> onSuccessContainer
        warning -> onWarning
        warningContainer -> onWarningContainer
        info -> onInfo
        infoContainer -> onInfoContainer
            inverseSurface -> inverseOnSurface
            else -> readableOn(background)
        }
    }

    companion object {
        /**
         * Generates a Material 3 HCT scheme from one seed.
         *
         * @param contrastLevel adjusts tonal contrast like Material You's contrast setting.
         * @param variant controls how chroma is distributed (tonal spot is the M3 default).
         */
        fun fromSeed(
            seed: Color,
            dark: Boolean,
            contrastLevel: AetherContrastLevel = AetherContrastLevel.Standard,
            variant: AetherColorVariant = AetherColorVariant.TonalSpot,
        ): AetherColorScheme {
            val source = Hct.fromInt(seed.toArgb())
            val scheme: DynamicScheme = when (variant) {
                AetherColorVariant.TonalSpot -> SchemeTonalSpot(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Vibrant -> SchemeVibrant(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Expressive -> SchemeExpressive(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Content -> SchemeContent(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Neutral -> SchemeNeutral(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Monochrome -> SchemeMonochrome(source, dark, contrastLevel.level.toDouble())
                AetherColorVariant.Fidelity -> SchemeFidelity(source, dark, contrastLevel.level.toDouble())
            }
            val mdc = MaterialDynamicColors()
            fun dynamicColor(color: DynamicColor): Color = Color(color.getArgb(scheme))

            // Success / warning / info are not M3 roles; derive them from HCT palettes and
            // keep the same contrast guarantee as the M3 roles.
            val successContainer = hctColor(145.0, 20.0, if (dark) 30.0 else 90.0)
            val success = ensureContrastHct(
                hue = 145.0,
                chroma = 24.0,
                preferredTone = if (dark) 80.0 else 40.0,
                background = successContainer,
                lighten = dark,
            )
            val warningContainer = hctColor(85.0, 60.0, if (dark) 30.0 else 90.0)
            val warning = ensureContrastHct(
                hue = 85.0,
                chroma = 60.0,
                preferredTone = if (dark) 80.0 else 40.0,
                background = warningContainer,
                lighten = dark,
            )
            val infoContainer = hctColor(240.0, 18.0, if (dark) 30.0 else 90.0)
            val info = ensureContrastHct(
                hue = 240.0,
                chroma = 24.0,
                preferredTone = if (dark) 80.0 else 40.0,
                background = infoContainer,
                lighten = dark,
            )

            return AetherColorScheme(
                primary = dynamicColor(mdc.primary()),
                onPrimary = dynamicColor(mdc.onPrimary()),
                primaryContainer = dynamicColor(mdc.primaryContainer()),
                onPrimaryContainer = dynamicColor(mdc.onPrimaryContainer()),
                secondary = dynamicColor(mdc.secondary()),
                onSecondary = dynamicColor(mdc.onSecondary()),
                secondaryContainer = dynamicColor(mdc.secondaryContainer()),
                onSecondaryContainer = dynamicColor(mdc.onSecondaryContainer()),
                tertiary = dynamicColor(mdc.tertiary()),
                onTertiary = dynamicColor(mdc.onTertiary()),
                tertiaryContainer = dynamicColor(mdc.tertiaryContainer()),
                onTertiaryContainer = dynamicColor(mdc.onTertiaryContainer()),
                background = dynamicColor(mdc.background()),
                onBackground = dynamicColor(mdc.onBackground()),
                surface = dynamicColor(mdc.surface()),
                onSurface = dynamicColor(mdc.onSurface()),
                surfaceVariant = dynamicColor(mdc.surfaceVariant()),
                onSurfaceVariant = dynamicColor(mdc.onSurfaceVariant()),
                surfaceContainerLowest = dynamicColor(mdc.surfaceContainerLowest()),
                surfaceContainerLow = dynamicColor(mdc.surfaceContainerLow()),
                surfaceContainer = dynamicColor(mdc.surfaceContainer()),
                surfaceContainerHigh = dynamicColor(mdc.surfaceContainerHigh()),
                surfaceContainerHighest = dynamicColor(mdc.surfaceContainerHighest()),
                outline = dynamicColor(mdc.outline()),
                outlineVariant = dynamicColor(mdc.outlineVariant()),
                error = dynamicColor(mdc.error()),
                onError = dynamicColor(mdc.onError()),
                errorContainer = dynamicColor(mdc.errorContainer()),
                onErrorContainer = dynamicColor(mdc.onErrorContainer()),
                success = success,
                onSuccess = readableOn(success),
                successContainer = successContainer,
                onSuccessContainer = readableOn(successContainer),
                warning = warning,
                onWarning = readableOn(warning),
                warningContainer = warningContainer,
                onWarningContainer = readableOn(warningContainer),
                info = info,
                onInfo = readableOn(info),
                infoContainer = infoContainer,
                onInfoContainer = readableOn(infoContainer),
                inverseSurface = dynamicColor(mdc.inverseSurface()),
                inverseOnSurface = dynamicColor(mdc.inverseOnSurface()),
                inversePrimary = dynamicColor(mdc.inversePrimary()),
                scrim = dynamicColor(mdc.scrim()),
            )
        }
    }
}

private fun hctColor(hue: Double, chroma: Double, tone: Double): Color =
    Color(TonalPalette.fromHueAndChroma(hue, chroma).tone(tone.roundToInt()))

/**
 * Adjusts an HCT tone until it reaches [minContrast] against [background]. HCT tone is
 * roughly perceptual lightness, so stepping by one is a predictable nudge.
 */
private fun ensureContrastHct(
    hue: Double,
    chroma: Double,
    preferredTone: Double,
    background: Color,
    lighten: Boolean,
    minContrast: Float = 4.5f,
): Color {
    val palette = TonalPalette.fromHueAndChroma(hue, chroma)
    var tone = preferredTone.roundToInt().coerceIn(0, 100)
    var candidate = Color(palette.tone(tone))
    var guard = 0
    while (contrastRatio(candidate, background) < minContrast && guard < 100) {
        tone = (tone + if (lighten) 1 else -1).coerceIn(0, 100)
        candidate = Color(palette.tone(tone))
        guard++
        if (tone == 0 || tone == 100) break
    }
    return candidate
}

private fun contrastRatio(a: Color, b: Color): Float {
    val la = a.luminance()
    val lb = b.luminance()
    val high = maxOf(la, lb)
    val low = minOf(la, lb)
    return (high + 0.05f) / (low + 0.05f)
}

/** Picks whichever of white/black has the higher WCAG contrast against [background]. */
fun readableOn(background: Color): Color {
    val luminance = background.luminance()
    val whiteContrast = 1.05f / (luminance + 0.05f)
    val darkContrast = (luminance + 0.05f) / 0.05f
    return if (whiteContrast >= darkContrast) Color.White else Color.Black
}
