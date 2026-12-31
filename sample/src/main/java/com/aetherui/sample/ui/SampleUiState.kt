//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.aetherui.components.AetherDate
import com.aetherui.components.AetherTime
import com.aetherui.components.AetherSnackbarHostState
import com.aetherui.theme.AetherColorVariant
import com.aetherui.theme.AetherStyle
import com.aetherui.theme.AetherContrastLevel
import com.aetherui.theme.AetherDimensions
import androidx.compose.ui.unit.dp

data class SampleSeed(
    val name: String,
    val description: String,
    val color: Color,
)

val SampleSeeds = listOf(
    SampleSeed("铜绿", "标本台默认：氧化铜绿，接近光学仪器外壳", Color(0xFF2F6F68)),
    SampleSeed("Fluent 蓝", "WinUI 强调色，偏工程蓝", Color(0xFF2F6BFF)),
    SampleSeed("松石青", "冷静、偏工具感的青绿色", Color(0xFF00897B)),
    SampleSeed("曜石橙", "高饱和暖色，适合内容型应用", Color(0xFFE86A33)),
    SampleSeed("暮光紫", "介于 MD3 默认紫与霓虹紫之间", Color(0xFF7C4DFF)),
)

val SampleDensityLabels = listOf("紧凑", "标准", "宽松")

val SampleStyleLabels = listOf("WinUI", "M3", "Miuix")
val SampleStyles = listOf(AetherStyle.WinUI, AetherStyle.Material3, AetherStyle.Miuix)

val SampleContrastLabels = listOf("标准", "中", "高")
val SampleContrastLevels = listOf(
    AetherContrastLevel.Standard,
    AetherContrastLevel.Medium,
    AetherContrastLevel.High,
)

val SampleVariantLabels = listOf("默认", "鲜艳", "表现", "内容")
val SampleVariants = listOf(
    AetherColorVariant.TonalSpot,
    AetherColorVariant.Vibrant,
    AetherColorVariant.Expressive,
    AetherColorVariant.Content,
)

/**
 * All mutable demo state in one place. The sample activity handles config changes
 * itself, so plain `remember { SampleUiState() }` is sufficient.
 */
@Stable
class SampleUiState {
    var tab by mutableIntStateOf(0)
    var themeMode by mutableIntStateOf(0) // 0 system, 1 light, 2 dark
    var seedIndex by mutableIntStateOf(0)
    var notifications by mutableStateOf(true)
    var haptics by mutableStateOf(false)
    var syncTheme by mutableStateOf(true)
    var query by mutableStateOf("")
    var email by mutableStateOf("hello@aetherui.dev")
    var densityIndex by mutableIntStateOf(1)
    var volume by mutableFloatStateOf(0.4f)
    var selectedTags by mutableStateOf(listOf("Squircle"))
    var showDialog by mutableStateOf(false)
    var showSheet by mutableStateOf(false)
    var sampleItems by mutableIntStateOf(0)
    var dynamicColor by mutableStateOf(false)
    var contrastIndex by mutableIntStateOf(0)
    var variantIndex by mutableIntStateOf(0)
    var tabRowIndex by mutableIntStateOf(0)
    var menuExpanded by mutableStateOf(false)
    var expanderExpanded by mutableStateOf(true)
    var showDrawer by mutableStateOf(false)
    var showDatePicker by mutableStateOf(false)
    var selectedDate by mutableStateOf(AetherDate.today())
    var showTimePicker by mutableStateOf(false)
    var selectedTime by mutableStateOf(AetherTime(9, 30))
    var topBarBlur by mutableStateOf(false)
    var styleIndex by mutableIntStateOf(2)

    // Live tuning values (sample only).
    var navHeight by mutableFloatStateOf(76f)
    var navBottomGap by mutableFloatStateOf(12f)
    var navIndicatorHeight by mutableFloatStateOf(32f)
    var buttonHeightMedium by mutableFloatStateOf(40f)
    var glassRefractionHeight by mutableFloatStateOf(12f)
    var glassRefractionAmount by mutableFloatStateOf(18f)
    var glassDepth by mutableStateOf(true)
    var glassChromatic by mutableStateOf(true)
    var useGoogleSans by mutableStateOf(true)
    var buttonIconIndex by mutableIntStateOf(0)
    var assetPack by mutableStateOf(SampleAssetPack.Material)
    var sidebarCollapsed by mutableStateOf(false)
    var stepperStep by mutableIntStateOf(1)
    var page by mutableIntStateOf(2)
    var bannerVisible by mutableStateOf(true)
    var gaugeValue by mutableFloatStateOf(0.62f)
    var goalValue by mutableIntStateOf(128)

    val dimensions: AetherDimensions
        get() = AetherDimensions.Default.copy(
            navigationBarHeight = navHeight.dp,
            navigationBarBottomGap = navBottomGap.dp,
            navigationBarIndicatorHeight = navIndicatorHeight.dp,
            buttonHeightMedium = buttonHeightMedium.dp,
        )

    val snackbar = AetherSnackbarHostState()

    val seed: Color
        get() = SampleSeeds[seedIndex.coerceIn(SampleSeeds.indices)].color

    val seedName: String
        get() = SampleSeeds[seedIndex.coerceIn(SampleSeeds.indices)].name

    val seedHex: String
        get() = seed.toHexString()

    fun toggleTag(tag: String) {
        selectedTags = if (tag in selectedTags) selectedTags - tag else selectedTags + tag
    }

    fun reset() {
        themeMode = 0
        seedIndex = 0
        notifications = true
        haptics = false
        syncTheme = true
        query = ""
        email = "hello@aetherui.dev"
        densityIndex = 1
        volume = 0.4f
        selectedTags = listOf("Squircle")
        sampleItems = 0
        dynamicColor = false
        contrastIndex = 0
        variantIndex = 0
        tabRowIndex = 0
        menuExpanded = false
        expanderExpanded = true
        showDrawer = false
        showDatePicker = false
        selectedDate = AetherDate.today()
        showTimePicker = false
        selectedTime = AetherTime(9, 30)
        topBarBlur = false
        styleIndex = 2
        navHeight = 76f
        navBottomGap = 12f
        navIndicatorHeight = 32f
        buttonHeightMedium = 40f
        glassRefractionHeight = 12f
        glassRefractionAmount = 18f
        glassDepth = true
        glassChromatic = true
        useGoogleSans = true
        buttonIconIndex = 0
        assetPack = SampleAssetPack.Material
        sidebarCollapsed = false
        stepperStep = 1
        page = 2
        bannerVisible = true
        gaugeValue = 0.62f
        goalValue = 128
    }
}

fun Color.toHexString(): String {
    val argb = android.graphics.Color.argb(
        (alpha * 255f + 0.5f).toInt(),
        (red * 255f + 0.5f).toInt(),
        (green * 255f + 0.5f).toInt(),
        (blue * 255f + 0.5f).toInt(),
    )
    return "#%06X".format(0xFFFFFF and argb)
}
