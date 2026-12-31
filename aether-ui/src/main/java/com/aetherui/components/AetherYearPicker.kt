//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherChevronRight
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

/**
 * Year grid used by [AetherDatePickerDialog] as a quick jump. Shows 12 years per page,
 * clamped to [yearRange]; clicking a year selects it and dismisses the dialog.
 */
@Composable
fun AetherYearPickerDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    onYearSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    initialYear: Int = AetherDate.today().year,
    yearRange: IntRange = 1900..2100,
    title: String = "Select year",
    dismissText: String = "Cancel",
    previousPageContentDescription: String = "Previous years",
    nextPageContentDescription: String = "Next years",
) {
    if (!show) return
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val first = yearRange.first
    val last = yearRange.last
    if (first > last) return
    val safeYear = initialYear.coerceIn(first, last)
    val initialPage = ((safeYear - first) / 12) * 12 + first
    var pageStart by remember(show, safeYear, first, last) { mutableIntStateOf(initialPage) }
    val pageEnd = (pageStart + 11).coerceAtMost(last)

    AetherDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        AetherText(
            text = title,
            style = typography.headlineSmall,
            maxLines = 1,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AetherIconButton(
                onClick = { pageStart = (pageStart - 12).coerceAtLeast(first) },
                contentDescription = previousPageContentDescription,
                enabled = pageStart > first,
                size = 36.dp,
            ) {
                AetherChevronRight(
                    modifier = Modifier.graphicsLayer { rotationZ = 180f },
                    color = colors.onSurfaceVariant,
                )
            }
            AetherText(
                text = "$pageStart–$pageEnd",
                style = typography.titleMedium,
                modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                maxLines = 1,
            )
            AetherIconButton(
                onClick = { pageStart = (pageStart + 12).coerceAtMost(last - 11).coerceAtLeast(first) },
                contentDescription = nextPageContentDescription,
                enabled = pageStart + 12 <= last,
                size = 36.dp,
            ) {
                AetherChevronRight(color = colors.onSurfaceVariant)
            }
        }
        Spacer(Modifier.height(8.dp))
        for (row in 0 until 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                for (column in 0 until 3) {
                    val year = pageStart + row * 3 + column
                    if (year > last) {
                        Spacer(Modifier.weight(1f))
                    } else {
                        val selected = year == safeYear
                        AetherSurface(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = AetherTheme.shapes.small,
                            color = if (selected) colors.primary else colors.surfaceContainerHigh,
                            contentColor = if (selected) colors.onPrimary else colors.onSurface,
                            onClick = {
                                onYearSelected(year)
                                onDismissRequest()
                            },
                            selected = selected,
                            role = androidx.compose.ui.semantics.Role.Button,
                            stateLayerColor = colors.primary,
                        ) {
                            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                AetherText(
                                    text = year.toString(),
                                    style = typography.bodyMedium,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            AetherButton(
                text = dismissText,
                onClick = onDismissRequest,
                variant = AetherButtonVariant.Text,
            )
        }
    }
}
