//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * A specimen sheet: code, title and measurement readout above a flat, hairline-bordered
 * surface. The sheet is deliberately not an acrylic card — the bench, not the card, is
 * the sample's visual system.
 */
@Composable
fun SampleSection(
    title: String,
    modifier: Modifier = Modifier,
    code: String? = null,
    subtitle: String? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 2.dp, end = 2.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (code != null) {
                AetherText(
                    text = code,
                    style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                    color = colors.primary,
                )
                Spacer(Modifier.width(10.dp))
            }
            AetherText(
                text = title,
                style = typography.titleSmall,
                maxLines = 1,
            )
            if (subtitle != null) {
                Spacer(Modifier.weight(1f))
                AetherText(
                    text = subtitle,
                    style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                    color = colors.onSurfaceVariant,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
            }
        }
        AetherSurface(
            modifier = Modifier.fillMaxWidth(),
            shape = AetherTheme.shapes.large,
            color = colors.surface.copy(alpha = 0.78f),
            contentColor = colors.onSurface,
            border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.55f)),
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content,
            )
        }
    }
}

@Composable
fun ShapeSwatch(
    label: String,
    shape: Shape,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(shape)
                .background(color),
        )
        Spacer(Modifier.height(6.dp))
        AetherText(
            text = label,
            style = AetherTheme.typography.labelSmall,
            color = AetherTheme.colors.onSurfaceVariant,
        )
    }
}

@Composable
fun SampleBullet(
    term: String,
    text: String,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .padding(top = 7.dp)
                .size(6.dp)
                .clip(CircleShape)
                .background(colors.primary),
        )
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            AetherText(text = term, style = typography.titleSmall)
            AetherText(
                text = text,
                style = typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}
