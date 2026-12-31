//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor
import com.aetherui.theme.LocalAetherTypography

/**
 * Text with AetherUI defaults: bodyMedium, content color inherited from the nearest
 * [AetherSurface] (or onBackground at screen level). No Material dependency.
 */
@Composable
fun AetherText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalAetherTypography.current.bodyMedium,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    val resolvedColor = when {
        color != Color.Unspecified -> color
        LocalAetherContentColor.current != Color.Unspecified -> LocalAetherContentColor.current
        else -> AetherTheme.colors.onBackground
    }
    val resolvedStyle = style.copy(
        color = resolvedColor,
        textAlign = textAlign ?: style.textAlign,
    )
    BasicText(
        text = text,
        modifier = modifier,
        style = resolvedStyle,
        overflow = overflow,
        softWrap = true,
        maxLines = maxLines,
    )
}
