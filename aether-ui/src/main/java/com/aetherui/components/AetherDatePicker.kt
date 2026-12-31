//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherChevronRight
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherStyleDefaults
import com.aetherui.theme.AetherTheme
import java.util.Calendar

/** A plain Gregorian date, independent of API 26's java.time. */
data class AetherDate(
    val year: Int,
    val month: Int,
    val day: Int,
) : Comparable<AetherDate> {
    init {
        require(year in 1..9999) { "year must be 1..9999" }
        require(month in 1..12) { "month must be 1..12" }
        require(day in 1..daysInMonth(year, month)) { "day is not valid for the month" }
    }

    override fun compareTo(other: AetherDate): Int {
        if (year != other.year) return year.compareTo(other.year)
        if (month != other.month) return month.compareTo(other.month)
        return day.compareTo(other.day)
    }

    override fun toString(): String = "$year-${month.toString().padStart(2, '0')}-${day.toString().padStart(2, '0')}"

    companion object {
        fun today(): AetherDate {
            val calendar = Calendar.getInstance()
            return AetherDate(
                year = calendar.get(Calendar.YEAR),
                month = calendar.get(Calendar.MONTH) + 1,
                day = calendar.get(Calendar.DAY_OF_MONTH),
            )
        }
    }
}

private val DefaultWeekdays = listOf("M", "T", "W", "T", "F", "S", "S")
private val DefaultMonthFormatter: (Int, Int) -> String = { year, month ->
    "$year-${month.toString().padStart(2, '0')}"
}
private val DefaultDateFormatter: (AetherDate) -> String = { it.toString() }

/**
 * Inline month calendar. Weekday labels default to Monday-first English initials; pass
 * localized labels and a formatter in production. Selecting a day calls
 * [onDateSelected] immediately.
 */
@Composable
fun AetherDatePicker(
    selectedDate: AetherDate,
    onDateSelected: (AetherDate) -> Unit,
    modifier: Modifier = Modifier,
    minDate: AetherDate? = null,
    maxDate: AetherDate? = null,
    weekStartsOnMonday: Boolean = true,
    weekdayLabels: List<String> = DefaultWeekdays,
    monthFormatter: (Int, Int) -> String = DefaultMonthFormatter,
    previousMonthContentDescription: String = "Previous month",
    nextMonthContentDescription: String = "Next month",
) {
    var visibleYear by remember { mutableIntStateOf(selectedDate.year) }
    var visibleMonth by remember { mutableIntStateOf(selectedDate.month) }

    LaunchedEffect(selectedDate.year, selectedDate.month) {
        visibleYear = selectedDate.year
        visibleMonth = selectedDate.month
    }

    DatePickerBody(
        visibleYear = visibleYear,
        visibleMonth = visibleMonth,
        selectedDate = selectedDate,
        onDateSelected = onDateSelected,
        onPreviousMonth = {
            if (visibleMonth == 1) {
                visibleYear -= 1
                visibleMonth = 12
            } else {
                visibleMonth -= 1
            }
        },
        onNextMonth = {
            if (visibleMonth == 12) {
                visibleYear += 1
                visibleMonth = 1
            } else {
                visibleMonth += 1
            }
        },
        minDate = minDate,
        maxDate = maxDate,
        weekStartsOnMonday = weekStartsOnMonday,
        weekdayLabels = weekdayLabels,
        monthFormatter = monthFormatter,
        previousMonthContentDescription = previousMonthContentDescription,
        nextMonthContentDescription = nextMonthContentDescription,
        modifier = modifier,
    )
}

/**
 * Modal date picker. [onDateSelected] is called only when the confirm button is pressed;
 * cancel/back/scrim call [onDismissRequest] without selecting. The dialog is composed
 * only while [show] is true.
 */
@Composable
fun AetherDatePickerDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    onDateSelected: (AetherDate) -> Unit,
    modifier: Modifier = Modifier,
    initialDate: AetherDate = AetherDate.today(),
    minDate: AetherDate? = null,
    maxDate: AetherDate? = null,
    title: String = "Select date",
    confirmText: String = "OK",
    dismissText: String = "Cancel",
    todayText: String = "Today",
    weekStartsOnMonday: Boolean = true,
    weekdayLabels: List<String> = DefaultWeekdays,
    monthFormatter: (Int, Int) -> String = DefaultMonthFormatter,
    dateFormatter: (AetherDate) -> String = DefaultDateFormatter,
    previousMonthContentDescription: String = "Previous month",
    nextMonthContentDescription: String = "Next month",
    yearPickerTitle: String = "Select year",
    yearPickerDismissText: String = "Cancel",
    previousYearPageContentDescription: String = "Previous years",
    nextYearPageContentDescription: String = "Next years",
) {
    if (!show) return
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    var pending by remember(show, initialDate) {
        mutableStateOf(initialDate.coerceIn(minDate, maxDate))
    }
    var visibleYear by remember(show, initialDate) { mutableIntStateOf(pending.year) }
    var visibleMonth by remember(show, initialDate) { mutableIntStateOf(pending.month) }
    var showYearPicker by remember(show, initialDate) { mutableStateOf(false) }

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
            text = dateFormatter(pending),
            style = typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(16.dp))
        DatePickerBody(
            visibleYear = visibleYear,
            visibleMonth = visibleMonth,
            selectedDate = pending,
            onDateSelected = { pending = it },
            onPreviousMonth = {
                if (visibleMonth == 1) {
                    visibleYear -= 1
                    visibleMonth = 12
                } else {
                    visibleMonth -= 1
                }
            },
            onNextMonth = {
                if (visibleMonth == 12) {
                    visibleYear += 1
                    visibleMonth = 1
                } else {
                    visibleMonth += 1
                }
            },
            minDate = minDate,
            maxDate = maxDate,
            weekStartsOnMonday = weekStartsOnMonday,
            weekdayLabels = weekdayLabels,
            monthFormatter = monthFormatter,
            previousMonthContentDescription = previousMonthContentDescription,
            nextMonthContentDescription = nextMonthContentDescription,
            onMonthLabelClick = { showYearPicker = true },
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            val today = AetherDate.today()
            val todayEnabled = today.coerceIn(minDate, maxDate) == today
            AetherButton(
                text = todayText,
                onClick = {
                    if (todayEnabled) {
                        pending = today
                        visibleYear = today.year
                        visibleMonth = today.month
                    }
                },
                enabled = todayEnabled,
                variant = AetherButtonVariant.Text,
            )
            Spacer(Modifier.weight(1f))
            AetherButton(
                text = dismissText,
                onClick = onDismissRequest,
                variant = AetherButtonVariant.Text,
            )
            AetherButton(
                text = confirmText,
                onClick = {
                    onDateSelected(pending)
                    onDismissRequest()
                },
                variant = AetherButtonVariant.Primary,
            )
        }
    }

    AetherYearPickerDialog(
        show = showYearPicker,
        onDismissRequest = { showYearPicker = false },
        onYearSelected = { year ->
            visibleYear = year
            showYearPicker = false
        },
        initialYear = visibleYear,
        yearRange = (minDate?.year ?: 1900)..(maxDate?.year ?: 2100),
        title = yearPickerTitle,
        dismissText = yearPickerDismissText,
        previousPageContentDescription = previousYearPageContentDescription,
        nextPageContentDescription = nextYearPageContentDescription,
    )
}

@Composable
private fun DatePickerBody(
    visibleYear: Int,
    visibleMonth: Int,
    selectedDate: AetherDate,
    onDateSelected: (AetherDate) -> Unit,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    minDate: AetherDate?,
    maxDate: AetherDate?,
    weekStartsOnMonday: Boolean,
    weekdayLabels: List<String>,
    monthFormatter: (Int, Int) -> String,
    previousMonthContentDescription: String,
    nextMonthContentDescription: String,
    onMonthLabelClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val labels = if (weekdayLabels.size == 7) weekdayLabels else DefaultWeekdays
    val firstDayOffset = firstDayOffset(visibleYear, visibleMonth, weekStartsOnMonday)
    val dayCount = daysInMonth(visibleYear, visibleMonth)
    val today = AetherDate.today()
    var horizontalDrag by remember { mutableFloatStateOf(0f) }

    Column(
        modifier = modifier.pointerInput(visibleYear, visibleMonth) {
            detectHorizontalDragGestures(
                onDragStart = { horizontalDrag = 0f },
                onDragEnd = {
                    val threshold = 48.dp.toPx()
                    when {
                        horizontalDrag > threshold -> onPreviousMonth()
                        horizontalDrag < -threshold -> onNextMonth()
                    }
                    horizontalDrag = 0f
                },
                onDragCancel = { horizontalDrag = 0f },
                onHorizontalDrag = { change, dragAmount ->
                    change.consume()
                    horizontalDrag += dragAmount
                },
            )
        },
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AetherIconButton(
                onClick = onPreviousMonth,
                contentDescription = previousMonthContentDescription,
                size = 36.dp,
            ) {
                AetherChevronRight(
                    modifier = Modifier.graphicsLayer { rotationZ = 180f },
                    color = colors.onSurfaceVariant,
                )
            }
            if (onMonthLabelClick != null) {
                AetherSurface(
                    modifier = Modifier.weight(1f),
                    shape = AetherTheme.shapes.small,
                    color = Color.Transparent,
                    contentColor = colors.onSurface,
                    onClick = onMonthLabelClick,
                    role = Role.Button,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AetherText(
                            text = monthFormatter(visibleYear, visibleMonth),
                            style = typography.titleMedium,
                            maxLines = 1,
                        )
                        Spacer(Modifier.width(4.dp))
                        AetherChevronRight(
                            modifier = Modifier.graphicsLayer { rotationZ = 90f },
                            color = colors.onSurfaceVariant,
                        )
                    }
                }
            } else {
                AetherText(
                    text = monthFormatter(visibleYear, visibleMonth),
                    style = typography.titleMedium,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
            AetherIconButton(
                onClick = onNextMonth,
                contentDescription = nextMonthContentDescription,
                size = 36.dp,
            ) {
                AetherChevronRight(color = colors.onSurfaceVariant)
            }
        }
        Spacer(Modifier.height(4.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            labels.forEach { label ->
                AetherText(
                    text = label,
                    style = typography.labelSmall,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        val cells = buildList<AetherDate?> {
            repeat(firstDayOffset) { add(null) }
            for (day in 1..dayCount) add(AetherDate(visibleYear, visibleMonth, day))
            while (size < 42) add(null)
        }
        for (row in 0 until 6) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (column in 0..6) {
                    val date = cells.getOrNull(row * 7 + column)
                    if (date == null) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp),
                        )
                    } else {
                        val enabled = date.isWithin(minDate, maxDate)
                        val selected = date == selectedDate
                        val isToday = date == today
                        AetherSurface(
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                                .padding(2.dp),
                            shape = AetherStyleDefaults.dateCellShape(),
                            color = if (selected) colors.primary else Color.Transparent,
                            contentColor = when {
                                selected -> colors.onPrimary
                                isToday -> colors.primary
                                else -> colors.onSurface
                            },
                            border = if (isToday && !selected) {
                                BorderStroke(1.dp, colors.primary)
                            } else {
                                null
                            },
                            onClick = { onDateSelected(date) },
                            enabled = enabled,
                            selected = selected,
                            role = Role.Button,
                            stateLayerColor = colors.primary,
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                AetherText(
                                    text = date.day.toString(),
                                    style = typography.bodyMedium,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun AetherDate.coerceIn(minDate: AetherDate?, maxDate: AetherDate?): AetherDate {
    var result = this
    if (minDate != null && result < minDate) result = minDate
    if (maxDate != null && result > maxDate) result = maxDate
    return result
}

private fun AetherDate.isWithin(minDate: AetherDate?, maxDate: AetherDate?): Boolean =
    (minDate == null || this >= minDate) && (maxDate == null || this <= maxDate)

private fun daysInMonth(year: Int, month: Int): Int {
    val calendar = Calendar.getInstance()
    calendar.clear()
    calendar.set(year, month - 1, 1)
    return calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
}

private fun firstDayOffset(year: Int, month: Int, weekStartsOnMonday: Boolean): Int {
    val calendar = Calendar.getInstance()
    calendar.clear()
    calendar.set(year, month - 1, 1)
    val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) // 1 = Sunday
    return if (weekStartsOnMonday) {
        (dayOfWeek + 5) % 7
    } else {
        dayOfWeek - 1
    }
}
