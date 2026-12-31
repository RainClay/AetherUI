//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.theme.AetherTheme
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.InnerShadow

/**
 * A real backdrop-sampled liquid glass panel, powered by the Backdrop library's
 * runtime-shader lens. The caller supplies [backdrop] as a normal composable filling
 * the panel; it is captured into a layer and the glass surface samples that layer with
 * edge refraction, slight magnification and optional chromatic aberration. The glass
 * itself stays transparent, so the backdrop remains visible rather than being covered
 * by a frosted tint.
 *
 * [lensShape] must be a shape Backdrop's lens supports (`RoundedCornerShape` or a
 * corner-based shape); the outer panel uses [shape]. On devices without runtime-shader
 * support the lens gracefully degrades to the unmodified backdrop.
 */
@Composable
fun AetherLiquidGlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = AetherTheme.shapes.card,
    lensShape: Shape = RoundedCornerShape(24.dp),
    inset: Dp = 16.dp,
    refractionHeight: Dp = 12.dp,
    refractionAmount: Dp = 18.dp,
    depthEffect: Boolean = true,
    chromaticAberration: Boolean = true,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(20.dp),
    backdrop: @Composable BoxScope.() -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val backdropState = rememberLayerBackdrop()
    val interactionSource = remember { MutableInteractionSource() }
    val interaction = if (onClick != null) {
        Modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = onClick,
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier.clip(shape),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .layerBackdrop(backdropState),
        ) {
            backdrop()
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(inset)
                .drawBackdrop(
                    backdrop = backdropState,
                    shape = { lensShape },
                    effects = {
                        lens(
                            refractionHeight = refractionHeight.toPx(),
                            refractionAmount = refractionAmount.toPx(),
                            depthEffect = depthEffect,
                            chromaticAberration = chromaticAberration,
                        )
                    },
                    highlight = { Highlight.Default },
                    innerShadow = { InnerShadow(radius = 12.dp) },
                )
                .then(interaction)
                .padding(contentPadding),
        ) {
            Column(content = content)
        }
    }
}
