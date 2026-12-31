//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.aetherui.foundation.SquircleShape

/**
 * Shape ladder. The preset is selected by [AetherStyle]: WinUI uses tight Fluent
 * radii, Material3 uses the MD3 4/12/28 ladder and pill buttons, Miuix uses
 * superellipses for cards, buttons and fields.
 */
@Immutable
data class AetherShapes(
    val extraSmall: Shape = RoundedCornerShape(4.dp),
    val small: Shape = RoundedCornerShape(8.dp),
    val medium: Shape = RoundedCornerShape(12.dp),
    val large: Shape = RoundedCornerShape(16.dp),
    val extraLarge: Shape = RoundedCornerShape(24.dp),
    val full: Shape = RoundedCornerShape(percent = 50),
    val search: Shape = RoundedCornerShape(percent = 50),
    val chip: Shape = RoundedCornerShape(percent = 50),
    val segmented: Shape = RoundedCornerShape(percent = 50),
    val drawer: Shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp),
    val card: Shape = SquircleShape(20.dp),
    val button: Shape = SquircleShape(14.dp),
    val field: Shape = SquircleShape(14.dp),
    val dialog: Shape = SquircleShape(28.dp),
    val sheet: Shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
) {
    companion object {
        /** Backward-compatible default: the Miuix superellipse ladder. */
        val Default = AetherShapes()
        val Miuix = Default

        val WinUI = AetherShapes(
            extraSmall = RoundedCornerShape(2.dp),
            small = RoundedCornerShape(4.dp),
            medium = RoundedCornerShape(4.dp),
            large = RoundedCornerShape(6.dp),
            extraLarge = RoundedCornerShape(8.dp),
            full = RoundedCornerShape(percent = 50),
            search = RoundedCornerShape(4.dp),
            chip = RoundedCornerShape(4.dp),
            segmented = RoundedCornerShape(4.dp),
            drawer = RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp),
            card = RoundedCornerShape(8.dp),
            button = RoundedCornerShape(4.dp),
            field = RoundedCornerShape(4.dp),
            dialog = RoundedCornerShape(8.dp),
            sheet = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
        )

        val Material3 = AetherShapes(
            extraSmall = RoundedCornerShape(4.dp),
            small = RoundedCornerShape(8.dp),
            medium = RoundedCornerShape(12.dp),
            large = RoundedCornerShape(16.dp),
            extraLarge = RoundedCornerShape(28.dp),
            full = RoundedCornerShape(percent = 50),
            search = RoundedCornerShape(percent = 50),
            chip = RoundedCornerShape(8.dp),
            segmented = RoundedCornerShape(percent = 50),
            drawer = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp),
            card = RoundedCornerShape(12.dp),
            button = RoundedCornerShape(percent = 50),
            field = RoundedCornerShape(4.dp),
            dialog = RoundedCornerShape(28.dp),
            sheet = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        )

        fun forStyle(style: AetherStyle): AetherShapes = when (style) {
            AetherStyle.WinUI -> WinUI
            AetherStyle.Material3 -> Material3
            AetherStyle.Miuix -> Miuix
        }
    }
}
