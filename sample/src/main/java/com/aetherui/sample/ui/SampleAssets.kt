//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherIcon
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/** Logical icons that the sample can resolve through different asset packs. */
enum class SampleIcon(val material: ImageVector, val glyph: String) {
    Grid(SampleIcons.Grid, "▦"),
    Palette(SampleIcons.Palette, "◈"),
    Info(SampleIcons.Info, "ℹ"),
    Search(SampleIcons.Search, "⌕"),
    Close(SampleIcons.Close, "✕"),
    Add(SampleIcons.Add, "＋"),
    Menu(SampleIcons.Menu, "☰"),
    Layers(SampleIcons.Layers, "▤"),
    DarkMode(SampleIcons.DarkMode, "☾"),
    LightMode(SampleIcons.LightMode, "☀"),
    Warning(SampleIcons.Warning, "⚠"),
}

enum class SampleAssetPack(val label: String) {
    Material("Material"),
    Glyph("符号"),
}

/**
 * Resolves [icon] through [pack]. Material uses the bundled vector paths; Glyph renders
 * a text symbol instead, demonstrating a runtime asset swap without changing call sites.
 */
@Composable
fun SampleAssetIcon(
    icon: SampleIcon,
    pack: SampleAssetPack,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    tint: Color = Color.Unspecified,
    size: Dp = 24.dp,
) {
    when (pack) {
        SampleAssetPack.Material -> AetherIcon(
            imageVector = icon.material,
            contentDescription = contentDescription,
            modifier = modifier.size(size),
            tint = tint,
        )

        SampleAssetPack.Glyph -> {
            val density = LocalDensity.current
            val fontSize = with(density) { size.toSp() }
            Box(
                modifier = modifier.size(size),
                contentAlignment = Alignment.Center,
            ) {
                AetherText(
                    text = icon.glyph,
                    style = AetherTheme.typography.titleLarge.copy(
                        fontSize = fontSize,
                        lineHeight = fontSize,
                    ),
                    color = tint,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
        }
    }
}
