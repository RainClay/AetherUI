//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * Circular avatar for an image or short initials. The image is cropped to the circle;
 * text initials use labelLarge and the supplied container/content colors.
 */
@Composable
fun AetherAvatar(
    modifier: Modifier = Modifier,
    initials: String? = null,
    painter: Painter? = null,
    size: Dp = 40.dp,
    contentDescription: String? = null,
    containerColor: Color = AetherTheme.colors.primaryContainer,
    contentColor: Color = AetherTheme.colors.onPrimaryContainer,
) {
    val semanticsModifier = if (contentDescription != null) {
        Modifier.semantics { this.contentDescription = contentDescription }
    } else {
        Modifier
    }
    AetherSurface(
        modifier = modifier
            .size(size)
            .then(semanticsModifier),
        shape = CircleShape,
        color = containerColor,
        contentColor = contentColor,
    ) {
        when {
            painter != null -> Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )

            initials != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                AetherText(
                    text = initials.take(2).uppercase(),
                    style = AetherTheme.typography.labelLarge,
                    maxLines = 1,
                )
            }
        }
    }
}
