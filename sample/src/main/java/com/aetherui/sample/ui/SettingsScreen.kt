//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.components.AetherSlider
import kotlin.math.roundToInt
import com.aetherui.components.AetherCheckboxRow
import com.aetherui.components.AetherRadioRow
import com.aetherui.components.AetherSegmentedControl
import com.aetherui.components.AetherSelectionBar
import com.aetherui.components.AetherSettingRow
import com.aetherui.components.AetherSettingsDivider
import com.aetherui.components.AetherSettingsGroup
import com.aetherui.components.AetherSwitchRow
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

@Composable
fun SettingsScreen(
    state: SampleUiState,
    topPadding: Dp,
    bottomPadding: Dp,
    wallpaperAvailable: Boolean,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            top = topPadding + 12.dp,
            bottom = bottomPadding + 24.dp,
        ),
    ) {
        item(key = "tokens") {
            AetherSettingsGroup(title = "当前令牌") {
                TokenRow(label = "seed", value = state.seedHex)
                AetherSettingsDivider()
                TokenRow(label = "dialect", value = SampleStyleLabels[state.styleIndex.coerceIn(SampleStyleLabels.indices)])
                AetherSettingsDivider()
                TokenRow(label = "variant", value = SampleVariantLabels[state.variantIndex.coerceIn(SampleVariantLabels.indices)])
                AetherSettingsDivider()
                TokenRow(label = "contrast", value = SampleContrastLabels[state.contrastIndex.coerceIn(SampleContrastLabels.indices)])
                AetherSettingsDivider()
                TokenRow(label = "nav", value = "${state.navHeight.roundToInt()} dp")
            }
        }
        item(key = "style") {
            AetherSettingsGroup(title = "方言") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "设计体系", style = typography.bodyLarge)
                    AetherText(
                        text = "切换形状阶梯与排版：WinUI 紧凑直角、M3 圆角胶囊、Miuix 大圆角。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    AetherSelectionBar(
                        options = SampleStyleLabels,
                        selectedIndex = state.styleIndex,
                        onSelected = { state.styleIndex = it },
                    )
                }
            }
        }
        item(key = "appearance") {
            AetherSettingsGroup(title = "光学与配色") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "主题模式", style = typography.bodyLarge)
                    AetherText(
                        text = "跟随系统、始终浅色或始终深色。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    AetherSegmentedControl(
                        options = listOf("跟随系统", "浅色", "深色"),
                        selectedIndex = state.themeMode,
                        onSelected = { state.themeMode = it },
                    )
                }
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "种子色", style = typography.bodyLarge)
                    AetherText(
                        text = "由一颗种子生成 primary / secondary / tertiary 与中性色阶。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                }
                SampleSeeds.forEachIndexed { index, option ->
                    AetherRadioRow(
                        title = option.name,
                        supportingText = option.description,
                        selected = state.seedIndex == index,
                        onClick = { state.seedIndex = index },
                        leadingIcon = {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(option.color)
                                    .border(1.dp, colors.outlineVariant, CircleShape),
                            )
                        },
                    )
                    if (index < SampleSeeds.lastIndex) {
                        AetherSettingsDivider()
                    }
                }
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "动态取色（壁纸）",
                    supportingText = if (wallpaperAvailable) {
                        "读取壁纸主色作为种子；开启后覆盖上方种子色"
                    } else {
                        "当前设备无法读取壁纸颜色，继续使用手动种子色"
                    },
                    checked = state.dynamicColor && wallpaperAvailable,
                    onCheckedChange = { state.dynamicColor = it },
                    enabled = wallpaperAvailable,
                )
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "对比度", style = typography.bodyLarge)
                    AetherText(
                        text = "Material You 风格的对比度档位，越高文字与背景反差越大。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    AetherSegmentedControl(
                        options = SampleContrastLabels,
                        selectedIndex = state.contrastIndex,
                        onSelected = { state.contrastIndex = it },
                    )
                }
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "配色风格", style = typography.bodyLarge)
                    AetherText(
                        text = "HCT 色度分配方式；默认是 Material 3 的 Tonal Spot。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    AetherSegmentedControl(
                        options = SampleVariantLabels,
                        selectedIndex = state.variantIndex,
                        onSelected = { state.variantIndex = it },
                    )
                }
            }
        }
        item(key = "tuning") {
            AetherSettingsGroup(title = "实时校准") {
                TuningSlider(
                    title = "底栏高度",
                    value = state.navHeight,
                    valueRange = 56f..96f,
                    valueText = "${state.navHeight.roundToInt()} dp",
                    onValueChange = { state.navHeight = it },
                )
                AetherSettingsDivider()
                TuningSlider(
                    title = "底栏底部间距",
                    value = state.navBottomGap,
                    valueRange = 0f..32f,
                    valueText = "${state.navBottomGap.roundToInt()} dp",
                    onValueChange = { state.navBottomGap = it },
                )
                AetherSettingsDivider()
                TuningSlider(
                    title = "导航指示器高度",
                    value = state.navIndicatorHeight,
                    valueRange = 24f..48f,
                    valueText = "${state.navIndicatorHeight.roundToInt()} dp",
                    onValueChange = { state.navIndicatorHeight = it },
                )
                AetherSettingsDivider()
                TuningSlider(
                    title = "按钮高度",
                    value = state.buttonHeightMedium,
                    valueRange = 32f..56f,
                    valueText = "${state.buttonHeightMedium.roundToInt()} dp",
                    onValueChange = { state.buttonHeightMedium = it },
                )
                AetherSettingsDivider()
                TuningSlider(
                    title = "玻璃折射高度",
                    value = state.glassRefractionHeight,
                    valueRange = 0f..24f,
                    valueText = "${state.glassRefractionHeight.roundToInt()} dp",
                    onValueChange = { state.glassRefractionHeight = it },
                )
                AetherSettingsDivider()
                TuningSlider(
                    title = "玻璃折射量",
                    value = state.glassRefractionAmount,
                    valueRange = 0f..36f,
                    valueText = "${state.glassRefractionAmount.roundToInt()} dp",
                    onValueChange = { state.glassRefractionAmount = it },
                )
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "玻璃深度",
                    supportingText = "透镜边缘的深度感",
                    checked = state.glassDepth,
                    onCheckedChange = { state.glassDepth = it },
                )
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "色散",
                    supportingText = "折射边缘的轻微色散",
                    checked = state.glassChromatic,
                    onCheckedChange = { state.glassChromatic = it },
                )
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "Google Sans",
                    supportingText = "关闭后使用系统 sans",
                    checked = state.useGoogleSans,
                    onCheckedChange = { state.useGoogleSans = it },
                )
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "素材包", style = typography.bodyLarge)
                    AetherText(
                        text = "切换导航、FAB、顶栏和按钮解析的图标素材包。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    AetherSegmentedControl(
                        options = SampleAssetPack.entries.map { it.label },
                        selectedIndex = state.assetPack.ordinal,
                        onSelected = { state.assetPack = SampleAssetPack.entries[it] },
                    )
                }
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AetherText(text = "按钮图标", style = typography.bodyLarge)
                    AetherText(
                        text = "运行时切换按钮 leadingIcon；也可以传任意 painterResource / Image。",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    AetherSegmentedControl(
                        options = listOf("无", "网格", "调色", "信息"),
                        selectedIndex = state.buttonIconIndex,
                        onSelected = { state.buttonIconIndex = it },
                    )
                }
                AetherSettingsDivider()
                AetherSettingRow(
                    title = "恢复默认调参",
                    supportingText = "导航、按钮与玻璃参数回到默认值",
                    showChevron = true,
                    onClick = {
                        state.navHeight = 76f
                        state.navBottomGap = 12f
                        state.navIndicatorHeight = 32f
                        state.buttonHeightMedium = 40f
                        state.glassRefractionHeight = 12f
                        state.glassRefractionAmount = 18f
                        state.glassDepth = true
                        state.glassChromatic = true
                        state.useGoogleSans = true
                        state.buttonIconIndex = 0
                        state.assetPack = SampleAssetPack.Material
                        state.snackbar.show("调参已恢复默认")
                    },
                )
            }
        }
        item(key = "preferences") {
            AetherSettingsGroup(title = "校准开关") {
                AetherSwitchRow(
                    title = "通知",
                    supportingText = "新版本与组件更新",
                    checked = state.notifications,
                    onCheckedChange = { state.notifications = it },
                )
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "触感反馈",
                    supportingText = "开关与滑块使用轻触反馈",
                    checked = state.haptics,
                    onCheckedChange = { state.haptics = it },
                )
                AetherSettingsDivider()
                AetherSwitchRow(
                    title = "顶栏模糊",
                    supportingText = "Haze 背景模糊；高饱和内容可能透色",
                    checked = state.topBarBlur,
                    onCheckedChange = { state.topBarBlur = it },
                )
                AetherSettingsDivider()
                AetherCheckboxRow(
                    title = "同步主题",
                    supportingText = "随系统明暗自动切换",
                    checked = state.syncTheme,
                    onCheckedChange = { state.syncTheme = it },
                )
                AetherSettingsDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                ) {
                    AetherText(text = "密度", style = typography.bodyLarge)
                    AetherText(
                        text = "控件与列表的间距档位",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    AetherSelectionBar(
                        options = SampleDensityLabels,
                        selectedIndex = state.densityIndex,
                        onSelected = { state.densityIndex = it },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
        item(key = "reset") {
            AetherSettingsGroup(title = "复位") {
                AetherSettingRow(
                    title = "重置示例状态",
                    supportingText = "恢复默认开关、种子色与输入内容",
                    showChevron = true,
                    onClick = {
                        state.reset()
                        state.snackbar.show("示例状态已重置")
                    },
                )
            }
        }
        item(key = "footnote") {
            AetherText(
                text = "更改会立即应用，并保存在示例进程内。",
                style = typography.bodySmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun TuningSlider(
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    valueText: String,
    onValueChange: (Float) -> Unit,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AetherText(
                text = title,
                style = typography.bodyLarge,
                modifier = Modifier.weight(1f),
            )
            AetherText(
                text = valueText,
                style = typography.labelLarge,
                color = colors.primary,
            )
        }
        Spacer(Modifier.height(4.dp))
        AetherSlider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun TokenRow(label: String, value: String) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AetherText(
            text = label,
            style = typography.labelSmall.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace),
            color = colors.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        AetherText(
            text = value,
            style = typography.labelLarge.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace),
            color = colors.primary,
        )
    }
}
