//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.AetherSurface
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme

enum class AetherStepperOrientation { Horizontal, Vertical }

@Immutable
data class AetherStep(
    val label: String,
    val supportingText: String? = null,
)

/**
 * Step indicator with completed/current/upcoming states. Completed steps show a check,
 * the current step is emphasised, and the remaining ones are muted. When [onStepClick]
 * is supplied every step is a button; otherwise the whole stepper is read-only.
 */
@Composable
fun AetherStepper(
    steps: List<AetherStep>,
    currentStep: Int,
    modifier: Modifier = Modifier,
    onStepClick: ((Int) -> Unit)? = null,
    orientation: AetherStepperOrientation = AetherStepperOrientation.Horizontal,
    stateDescription: ((Int) -> String)? = null,
) {
    if (steps.isEmpty()) return
    val current = currentStep.coerceIn(0, steps.lastIndex)
    when (orientation) {
        AetherStepperOrientation.Horizontal -> HorizontalStepper(steps, current, modifier, onStepClick, stateDescription)
        AetherStepperOrientation.Vertical -> VerticalStepper(steps, current, modifier, onStepClick, stateDescription)
    }
}

@Composable
private fun HorizontalStepper(
    steps: List<AetherStep>,
    current: Int,
    modifier: Modifier,
    onStepClick: ((Int) -> Unit)?,
    stateDescription: ((Int) -> String)?,
) {
    val colors = AetherTheme.colors
    Row(modifier = modifier.fillMaxWidth()) {
        steps.forEachIndexed { index, step ->
            val itemModifier = Modifier.weight(1f)
            val completed = index < current
            val active = index == current
            val circleColor by animateColorAsState(
                targetValue = when {
                    completed -> colors.primary
                    active -> colors.primaryContainer
                    else -> colors.surfaceContainerHighest
                },
                animationSpec = AetherMotion.standard(),
                label = "stepCircle",
            )
            val contentColor = when {
                completed -> colors.onPrimary
                active -> colors.onPrimaryContainer
                else -> colors.onSurfaceVariant
            }
            AetherSurface(
                modifier = itemModifier,
                shape = AetherTheme.shapes.medium,
                color = Color.Transparent,
                contentColor = colors.onSurface,
                onClick = onStepClick?.let { { it(index) } },
                role = if (onStepClick != null) Role.Button else null,
                pressScale = 0.97f,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (stateDescription != null) {
                                Modifier.semantics { this.stateDescription = stateDescription(index) }
                            } else {
                                Modifier
                            },
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(2.dp)
                                .background(
                                    when {
                                        index == 0 -> Color.Transparent
                                        index <= current -> colors.primary
                                        else -> colors.outlineVariant
                                    },
                                ),
                        )
                        AetherSurface(
                            shape = CircleShape,
                            color = circleColor,
                            contentColor = contentColor,
                            border = BorderStroke(
                                1.dp,
                                if (active) colors.primary else colors.outlineVariant.copy(alpha = 0.7f),
                            ),
                        ) {
                            Box(
                                modifier = Modifier.size(28.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                AetherText(
                                    text = if (completed) "✓" else "${index + 1}",
                                    style = AetherTheme.typography.labelMedium,
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(2.dp)
                                .background(
                                    when {
                                        index == steps.lastIndex -> Color.Transparent
                                        index < current -> colors.primary
                                        else -> colors.outlineVariant
                                    },
                                ),
                        )
                    }
                    AetherText(
                        text = step.label,
                        style = AetherTheme.typography.labelLarge,
                        color = if (active) colors.primary else colors.onSurface,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                    if (step.supportingText != null) {
                        AetherText(
                            text = step.supportingText,
                            style = AetherTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VerticalStepper(
    steps: List<AetherStep>,
    current: Int,
    modifier: Modifier,
    onStepClick: ((Int) -> Unit)?,
    stateDescription: ((Int) -> String)?,
) {
    val colors = AetherTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        steps.forEachIndexed { index, step ->
            val completed = index < current
            val active = index == current
            val circleColor by animateColorAsState(
                targetValue = when {
                    completed -> colors.primary
                    active -> colors.primaryContainer
                    else -> colors.surfaceContainerHighest
                },
                animationSpec = AetherMotion.standard(),
                label = "stepCircle",
            )
            val contentColor = when {
                completed -> colors.onPrimary
                active -> colors.onPrimaryContainer
                else -> colors.onSurfaceVariant
            }
            AetherSurface(
                modifier = Modifier.fillMaxWidth(),
                shape = AetherTheme.shapes.medium,
                color = Color.Transparent,
                contentColor = colors.onSurface,
                onClick = onStepClick?.let { { it(index) } },
                role = if (onStepClick != null) Role.Button else null,
                pressScale = 0.98f,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .then(
                            if (stateDescription != null) {
                                Modifier.semantics { this.stateDescription = stateDescription(index) }
                            } else {
                                Modifier
                            },
                        ),
                ) {
                    Column(
                        modifier = Modifier
                            .width(32.dp)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        AetherSurface(
                            shape = CircleShape,
                            color = circleColor,
                            contentColor = contentColor,
                            border = BorderStroke(
                                1.dp,
                                if (active) colors.primary else colors.outlineVariant.copy(alpha = 0.7f),
                            ),
                        ) {
                            Box(
                                modifier = Modifier.size(28.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                AetherText(
                                    text = if (completed) "✓" else "${index + 1}",
                                    style = AetherTheme.typography.labelMedium,
                                )
                            }
                        }
                        if (index < steps.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .weight(1f)
                                    .background(
                                        if (index < current) colors.primary else colors.outlineVariant,
                                    ),
                            )
                        }
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp, bottom = 18.dp),
                    ) {
                        AetherText(
                            text = step.label,
                            style = AetherTheme.typography.labelLarge,
                            color = if (active) colors.primary else colors.onSurface,
                        )
                        if (step.supportingText != null) {
                            AetherText(
                                text = step.supportingText,
                                style = AetherTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
