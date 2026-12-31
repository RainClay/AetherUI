//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.foundation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.LocalAetherContentColor

/** A small drawn chevron, used by settings rows instead of shipping an icon pack. */
@Composable
fun AetherChevronRight(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
) {
    val resolvedColor = when {
        color != Color.Unspecified -> color
        LocalAetherContentColor.current != Color.Unspecified -> LocalAetherContentColor.current
        else -> AetherTheme.colors.onBackground
    }
    Canvas(Modifier.size(16.dp).then(modifier)) {
        val path = Path().apply {
            moveTo(size.width * 0.34f, size.height * 0.20f)
            lineTo(size.width * 0.66f, size.height * 0.50f)
            lineTo(size.width * 0.34f, size.height * 0.80f)
        }
        drawPath(
            path = path,
            color = resolvedColor,
            style = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )
    }
}
