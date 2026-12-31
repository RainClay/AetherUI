//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

/**
 * Material You-style contrast levels; values match Material 3's contrastLevel API.
 * Reduced contrast (-1) is intentionally omitted: it drops some text pairs below AA.
 */
enum class AetherContrastLevel(val level: Float) {
    Standard(0f),
    Medium(0.5f),
    High(1f),
}

/** Chroma-distribution variants exposed by the HCT palette generator. */
enum class AetherColorVariant {
    TonalSpot,
    Vibrant,
    Expressive,
    Content,
    Neutral,
    Monochrome,
    Fidelity,
}
