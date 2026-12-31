//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

/**
 * Motion tokens tuned for a calmer feel: longer color fades and a softer, more
 * damped spatial spring instead of a fast snap.
 *
 * - color / state changes: 150–380ms tweens
 * - spatial movement (thumb, tab indicator, press scale): spring(0.9, 260)
 * - exit: a faster 200–240ms curve so dismissal still feels responsive
 */
object AetherMotion {
    const val FastMillis = 150
    const val StandardMillis = 260
    const val SlowMillis = 380

    val StandardEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    val EmphasizedEasing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    val ExitEasing = CubicBezierEasing(0.4f, 0f, 1f, 1f)

    fun <T> standard(): TweenSpec<T> = tween(StandardMillis, easing = StandardEasing)
    fun <T> quick(): TweenSpec<T> = tween(FastMillis, easing = LinearOutSlowInEasing)
    fun <T> slow(): TweenSpec<T> = tween(SlowMillis, easing = EmphasizedEasing)

    /** Spatial movement: gently damped, no visible overshoot. */
    fun <T> emphasized(): SpringSpec<T> = spring(dampingRatio = 0.9f, stiffness = 260f)

    /** Large surfaces (dialogs, sheets) benefit from an even softer spring. */
    fun <T> gentle(): SpringSpec<T> = spring(dampingRatio = 0.95f, stiffness = 200f)
}
