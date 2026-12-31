//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.math.abs

/** A 24-hour time value. */
data class AetherTime(
    val hour: Int,
    val minute: Int,
) {
    init {
        require(hour in 0..23) { "hour must be 0..23" }
        require(minute in 0..59) { "minute must be 0..59" }
    }

    override fun toString(): String =
        "${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}"

    companion object {
        fun now(): AetherTime {
            val calendar = Calendar.getInstance()
            return AetherTime(
                hour = calendar.get(Calendar.HOUR_OF_DAY),
                minute = calendar.get(Calendar.MINUTE),
            )
        }
    }
}

/**
 * Wheel-based time picker: two vertically scrolling, snapping columns. Tap an item to
 * jump to it, or swipe and release; the centered item becomes the value. An optional
 * AM/PM selection bar is shown in 12-hour mode.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AetherTimePicker(
    time: AetherTime,
    onTimeChange: (AetherTime) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    is24Hour: Boolean = true,
    minuteStep: Int = 1,
    hourLabel: String = "Hour",
    minuteLabel: String = "Minute",
    amLabel: String = "AM",
    pmLabel: String = "PM",
) {
    val colors = AetherTheme.colors
    val shapes = AetherTheme.shapes
    val typography = AetherTheme.typography
    val step = minuteStep.coerceIn(1, 30)
    val isPm = time.hour >= 12
    val hourValues = if (is24Hour) (0..23).toList() else (1..12).toList()
    val hourValue = if (is24Hour) time.hour else (time.hour + 11) % 12 + 1
    val minuteValues = (0 until 60 step step).toList()
    val minuteValue = time.minute.coerceIn(0, 59)
    val hourIndex = nearestIndex(hourValues, hourValue)
    val minuteIndex = nearestIndex(minuteValues, minuteValue)

    AetherSurface(
        modifier = modifier,
        shape = shapes.large,
        color = colors.surfaceContainerLow,
        contentColor = colors.onSurface,
        border = AetherStyleDefaults.cardBorder(),
        tonalElevation = AetherStyleDefaults.cardTonalElevation(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                TimeWheelColumn(
                    label = hourLabel,
                    values = hourValues,
                    selectedIndex = hourIndex,
                    enabled = enabled,
                    onSelectedIndex = { index ->
                        val value = hourValues[index]
                        val hour = when {
                            is24Hour -> value
                            isPm -> if (value == 12) 12 else value + 12
                            else -> if (value == 12) 0 else value
                        }
                        onTimeChange(time.copy(hour = hour))
                    },
                )
                AetherText(
                    text = ":",
                    style = typography.displaySmall,
                    color = colors.onSurface,
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
                TimeWheelColumn(
                    label = minuteLabel,
                    values = minuteValues,
                    selectedIndex = minuteIndex,
                    enabled = enabled,
                    onSelectedIndex = { index ->
                        onTimeChange(time.copy(minute = minuteValues[index]))
                    },
                )
            }
            if (!is24Hour) {
                Spacer(Modifier.height(8.dp))
                AetherSegmentedControl(
                    options = listOf(amLabel, pmLabel),
                    selectedIndex = if (isPm) 1 else 0,
                    onSelected = { index ->
                        val base = time.hour % 12
                        onTimeChange(time.copy(hour = if (index == 1) base + 12 else base))
                    },
                    enabled = enabled,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TimeWheelColumn(
    label: String,
    values: List<Int>,
    selectedIndex: Int,
    enabled: Boolean,
    onSelectedIndex: (Int) -> Unit,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val state = rememberLazyListState(
        initialFirstVisibleItemIndex = selectedIndex.coerceIn(0, (values.size - 1).coerceAtLeast(0)),
    )
    val scope = rememberCoroutineScope()
    val currentIndex by remember { derivedStateOf { centeredItemIndex(state) } }
    val itemHeight = 40.dp
    val viewportHeight = 180.dp
    val verticalPadding = (viewportHeight - itemHeight) / 2

    LaunchedEffect(selectedIndex) {
        val target = selectedIndex.coerceIn(0, (values.size - 1).coerceAtLeast(0))
        if (!state.isScrollInProgress && state.firstVisibleItemIndex != target) {
            state.scrollToItem(target)
        }
    }
    LaunchedEffect(state, values) {
        snapshotFlow { state.isScrollInProgress to centeredItemIndex(state) }
            .collect { (scrolling, index) ->
                if (!scrolling && index != selectedIndex && index in values.indices) {
                    onSelectedIndex(index)
                }
            }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AetherText(
            text = label,
            style = typography.labelMedium,
            color = colors.onSurfaceVariant,
        )
        Box(
            modifier = Modifier
                .width(84.dp)
                .height(viewportHeight),
        ) {
            LazyColumn(
                state = state,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = verticalPadding),
                flingBehavior = rememberSnapFlingBehavior(state),
                horizontalAlignment = Alignment.CenterHorizontally,
                userScrollEnabled = enabled,
            ) {
                itemsIndexed(values) { index, value ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(itemHeight)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                enabled = enabled,
                            ) {
                                scope.launch { state.animateScrollToItem(index) }
                                onSelectedIndex(index)
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        AetherText(
                            text = value.toString().padStart(2, '0'),
                            style = if (index == currentIndex) {
                                typography.headlineMedium
                            } else {
                                typography.bodyMedium
                            },
                            color = if (index == currentIndex) {
                                colors.primary
                            } else {
                                colors.onSurfaceVariant.copy(alpha = 0.55f)
                            },
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height(verticalPadding)
                    .background(
                        Brush.verticalGradient(
                            listOf(colors.surfaceContainerLow, Color.Transparent),
                        ),
                    ),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(verticalPadding)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, colors.surfaceContainerLow),
                        ),
                    ),
            )
        }
    }
}

private fun centeredItemIndex(state: androidx.compose.foundation.lazy.LazyListState): Int {
    val info = state.layoutInfo
    val visible = info.visibleItemsInfo
    if (visible.isEmpty()) return 0
    val center = (info.viewportStartOffset + info.viewportEndOffset) / 2
    return visible.minByOrNull { item ->
        abs(item.offset + item.size / 2 - center)
    }?.index ?: 0
}

private fun nearestIndex(values: List<Int>, value: Int): Int {
    if (values.isEmpty()) return 0
    val exact = values.indexOf(value)
    if (exact >= 0) return exact
    return values.indices.minBy { abs(values[it] - value) }
}

/**
 * Time picker dialog. [onTimeSelected] is only called from the confirm button; the
 * dialog is composed only while [show] is true.
 */
@Composable
fun AetherTimePickerDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    onTimeSelected: (AetherTime) -> Unit,
    modifier: Modifier = Modifier,
    initialTime: AetherTime = AetherTime.now(),
    title: String = "Select time",
    confirmText: String = "OK",
    dismissText: String = "Cancel",
    is24Hour: Boolean = true,
    minuteStep: Int = 1,
    hourLabel: String = "Hour",
    minuteLabel: String = "Minute",
    amLabel: String = "AM",
    pmLabel: String = "PM",
) {
    if (!show) return
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    var pending by remember(show, initialTime) { mutableStateOf(initialTime) }
    val displayTime = if (is24Hour) {
        pending.toString()
    } else {
        val hour = (pending.hour + 11) % 12 + 1
        "$hour:${pending.minute.toString().padStart(2, '0')} ${if (pending.hour >= 12) pmLabel else amLabel}"
    }

    AetherDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
    ) {
        AetherText(
            text = title,
            style = typography.headlineSmall,
            maxLines = 1,
        )
        Spacer(Modifier.height(4.dp))
        AetherText(
            text = displayTime,
            style = typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(12.dp))
        AetherTimePicker(
            time = pending,
            onTimeChange = { pending = it },
            is24Hour = is24Hour,
            minuteStep = minuteStep,
            hourLabel = hourLabel,
            minuteLabel = minuteLabel,
            amLabel = amLabel,
            pmLabel = pmLabel,
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AetherButton(
                text = dismissText,
                onClick = onDismissRequest,
                variant = AetherButtonVariant.Text,
            )
            AetherButton(
                text = confirmText,
                onClick = {
                    onTimeSelected(pending)
                    onDismissRequest()
                },
                variant = AetherButtonVariant.Primary,
            )
        }
    }
}
