//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * Notification badge. Pass a count for a numbered pill, or null for an 8dp dot.
 */
@Composable
fun AetherBadge(
    modifier: Modifier = Modifier,
    count: Int? = null,
    containerColor: Color = AetherTheme.colors.error,
    contentColor: Color = AetherTheme.colors.onError,
) {
    val shape = AetherTheme.shapes.full
    if (count == null) {
        Box(
            modifier = modifier
                .size(8.dp)
                .clip(shape)
                .background(containerColor),
        )
        return
    }
    Box(
        modifier = modifier
            .defaultMinSize(minWidth = 18.dp, minHeight = 18.dp)
            .clip(shape)
            .background(containerColor)
            .padding(horizontal = 5.dp),
        contentAlignment = Alignment.Center,
    ) {
        AetherText(
            text = if (count > 99) "99+" else count.toString(),
            style = AetherTheme.typography.labelSmall,
            color = contentColor,
            maxLines = 1,
        )
    }
}
