package com.aetherui.sample.ui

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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aetherui.components.AetherAcrylicCard
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * Section header + acrylic card, using the 12dp gutter / 16dp text indent recipe.
 * Each section gets its own card so the sample also exercises Mica + Acrylic layering.
 */
@Composable
fun SampleSection(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            AetherText(
                text = title,
                style = typography.labelLarge,
                color = colors.primary,
            )
            if (subtitle != null) {
                Spacer(Modifier.width(8.dp))
                AetherText(
                    text = subtitle,
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        AetherAcrylicCard(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = contentPadding,
            content = content,
        )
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
