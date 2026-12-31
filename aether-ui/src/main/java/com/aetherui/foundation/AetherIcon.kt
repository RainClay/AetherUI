//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/**
 * Draws an [ImageVector] tinted by the ambient Aether content color. Pass a color
 * explicitly for severity icons inside info bars or accent surfaces.
 */
@Composable
fun AetherIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
    size: Dp = 24.dp,
) {
    val resolvedTint = when {
        tint != Color.Unspecified -> tint
        LocalAetherContentColor.current != Color.Unspecified -> LocalAetherContentColor.current
        else -> AetherTheme.colors.onBackground
    }
    Image(
        painter = rememberVectorPainter(imageVector),
        contentDescription = contentDescription,
        modifier = modifier.size(size),
        colorFilter = ColorFilter.tint(resolvedTint),
    )
}
