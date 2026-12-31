//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.theme

/**
 * Main design-system flavor. It swaps the shape ladder and type scale; colors, HCT
 * variants and contrast levels remain independent.
 *
 * - [WinUI]: Fluent-like tight radii, compact body text, semibold headings.
 * - [Material3]: MD3-like 4/12/28dp radii, normal-weight display/headline text,
 *   pill buttons.
 * - [Miuix]: HyperOS-like superellipse cards/buttons and semibold headings.
 */
enum class AetherStyle {
    WinUI,
    Material3,
    Miuix,
}
