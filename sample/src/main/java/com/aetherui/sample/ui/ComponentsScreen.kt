package com.aetherui.sample.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.components.AetherAcrylicCard
import com.aetherui.components.AetherBadge
import com.aetherui.components.AetherButton
import com.aetherui.components.AetherButtonVariant
import com.aetherui.components.AetherCheckboxRow
import com.aetherui.components.AetherChip
import com.aetherui.components.AetherDropdownMenu
import com.aetherui.components.AetherDropdownMenuItem
import com.aetherui.components.AetherDropdownMenuDivider
import com.aetherui.components.AetherExpander
import com.aetherui.components.AetherCircularProgressIndicator
import com.aetherui.foundation.AetherIcon
import com.aetherui.components.AetherIconButton
import com.aetherui.components.AetherInfoBar
import com.aetherui.components.AetherInfoBarSeverity
import com.aetherui.components.AetherLinearProgressIndicator
import com.aetherui.components.AetherSegmentedControl
import com.aetherui.components.AetherTabRow
import com.aetherui.components.AetherSettingsDivider
import com.aetherui.components.AetherSlider
import com.aetherui.components.AetherSearchBar
import com.aetherui.components.AetherSelectionBar
import com.aetherui.components.AetherSwitchRow
import com.aetherui.components.AetherTooltip
import com.aetherui.components.AetherTextField
import com.aetherui.foundation.AetherHorizontalDivider
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import kotlin.math.roundToInt

private val HeroTags = listOf("Squircle", "Mica", "Tonal")

@Composable
fun ComponentsScreen(
    state: SampleUiState,
    topPadding: Dp,
    bottomPadding: Dp,
    listState: LazyListState,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(
            top = topPadding + 12.dp,
            bottom = bottomPadding + 88.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "hero") { HeroCard(state) }
        item(key = "buttons") { ButtonsSection(state) }
        item(key = "inputs") { InputsSection(state) }
        item(key = "controls") { ControlsSection(state) }
        item(key = "navigation") { NavigationSection(state) }
        item(key = "feedback") { FeedbackSection(state) }
        item(key = "shapes") { ShapesSection() }
    }
}

@Composable
private fun HeroCard(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    AetherAcrylicCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        contentPadding = PaddingValues(20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(AetherTheme.shapes.card)
                    .background(colors.primary),
                contentAlignment = Alignment.Center,
            ) {
                AetherIcon(
                    imageVector = SampleIcons.Layers,
                    contentDescription = null,
                    tint = colors.onPrimary,
                    size = 24.dp,
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                AetherText(text = "AetherUI", style = typography.headlineSmall)
                AetherText(
                    text = "WinUI × Material 3 × Miuix",
                    style = typography.labelLarge,
                    color = colors.primary,
                )
            }
            if (state.sampleItems > 0) {
                AetherBadge(count = state.sampleItems)
            }
        }
        Spacer(Modifier.height(16.dp))
        AetherText(
            text = "一套由种子色驱动的 Compose 组件库：Mica 渐变背景、squircle 形状、分组设置卡、MD3 色阶与状态层。",
            style = typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            HeroTags.forEach { tag ->
                AetherChip(
                    label = tag,
                    selected = tag in state.selectedTags,
                    onClick = { state.toggleTag(tag) },
                )
            }
        }
    }
}

@Composable
private fun ButtonsSection(state: SampleUiState) {
    SampleSection(
        title = "按钮",
        subtitle = "Primary · Tonal · Outline · Text · Destructive",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AetherButton(
                    text = "主要",
                    onClick = { state.snackbar.show("点击了主要按钮") },
                )
                AetherButton(
                    text = "次要",
                    onClick = { state.snackbar.show("点击了次要按钮") },
                    variant = AetherButtonVariant.Tonal,
                )
                AetherButton(
                    text = "轮廓",
                    onClick = { state.snackbar.show("点击了轮廓按钮") },
                    variant = AetherButtonVariant.Outline,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AetherButton(
                    text = "文字",
                    onClick = { state.snackbar.show("点击了文字按钮") },
                    variant = AetherButtonVariant.Text,
                )
                AetherButton(
                    text = "删除",
                    onClick = { state.showDialog = true },
                    variant = AetherButtonVariant.Destructive,
                )
                AetherButton(
                    text = "禁用",
                    onClick = {},
                    enabled = false,
                )
            }
        }
    }
}

@Composable
private fun InputsSection(state: SampleUiState) {
    SampleSection(
        title = "输入",
        subtitle = "SearchBar · TextField",
        contentPadding = PaddingValues(16.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AetherSearchBar(
                value = state.query,
                onValueChange = { state.query = it },
                onSearch = { query ->
                    if (query.isNotBlank()) {
                        state.snackbar.show("搜索：$query")
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = "搜索组件、令牌或示例…",
                clearContentDescription = "清空搜索",
            )
            AetherTextField(
                value = state.email,
                onValueChange = { state.email = it },
                label = "邮箱",
                placeholder = "name@example.com",
                supportingText = "用于接收组件更新，仅保存在本机。",
                errorText = if (state.email.isNotEmpty() && !state.email.contains("@")) {
                    "请输入有效的邮箱地址"
                } else {
                    null
                },
            )
        }
    }
}

@Composable
private fun ControlsSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "选择控件",
        subtitle = "Switch · Checkbox · Slider · Segmented",
        contentPadding = PaddingValues(vertical = 4.dp),
    ) {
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                AetherText(
                    text = "滑块",
                    style = typography.bodyLarge,
                    modifier = Modifier.weight(1f),
                )
                AetherText(
                    text = "${(state.volume * 100f).roundToInt()}%",
                    style = typography.labelLarge,
                    color = colors.primary,
                )
            }
            Spacer(Modifier.height(2.dp))
            AetherSlider(
                value = state.volume,
                onValueChange = { state.volume = it },
            )
        }
        AetherSettingsDivider()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            AetherText(text = "Miuix 选择栏", style = typography.bodyLarge)
            Spacer(Modifier.height(8.dp))
            AetherSelectionBar(
                options = SampleDensityLabels,
                selectedIndex = state.densityIndex,
                onSelected = { state.densityIndex = it },
            )
        }
    }
}

@Composable
private fun NavigationSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val tabDescriptions = listOf(
        "等宽标签 + 动画指示器。",
        "指示器宽度为段宽的 55%，上限 56dp。",
        "选中项使用 Role.Tab 与 selected 语义。",
    )
    SampleSection(
        title = "导航与展开",
        subtitle = "TabRow · DropdownMenu · Expander",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AetherTabRow(
                tabs = listOf("概览", "规格", "更新"),
                selectedIndex = state.tabRowIndex,
                onSelected = { state.tabRowIndex = it },
                compact = true,
            )
            AnimatedContent(
                targetState = state.tabRowIndex.coerceIn(tabDescriptions.indices),
                transitionSpec = {
                    val direction = if (targetState > initialState) 1 else -1
                    (fadeIn(tween(220, easing = AetherMotion.StandardEasing)) +
                        slideInHorizontally(
                            animationSpec = tween(260, easing = AetherMotion.StandardEasing),
                        ) { width -> direction * width / 6 })
                        .togetherWith(
                            fadeOut(tween(140, easing = AetherMotion.ExitEasing)) +
                                slideOutHorizontally(
                                    animationSpec = tween(200, easing = AetherMotion.ExitEasing),
                                ) { width -> -direction * width / 6 },
                        )
                },
                label = "tabRowDescription",
            ) { index ->
                AetherText(
                    text = tabDescriptions[index],
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
            AetherButton(
                text = "打开导航抽屉",
                onClick = { state.showDrawer = true },
                variant = AetherButtonVariant.Text,
            )
            AetherHorizontalDivider()
            AetherExpander(
                title = "高级选项",
                subtitle = "WinUI 风格展开面板",
                expanded = state.expanderExpanded,
                onExpandedChange = { state.expanderExpanded = it },
                stateDescription = if (state.expanderExpanded) "已展开" else "已折叠",
            ) {
                AetherText(
                    text = "内容区使用 expandVertically / shrinkVertically，并被卡片形状裁剪。",
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                AetherText(
                    text = "箭头旋转 90°；整行是唯一的点击目标。",
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
            AetherHorizontalDivider()
            Box {
                AetherButton(
                    text = "打开菜单",
                    onClick = { state.menuExpanded = true },
                    variant = AetherButtonVariant.Tonal,
                )
                AetherDropdownMenu(
                    expanded = state.menuExpanded,
                    onDismissRequest = { state.menuExpanded = false },
                ) {
                    AetherDropdownMenuItem(
                        text = "打开底部抽屉",
                        leadingIcon = { AetherIcon(SampleIcons.Layers, contentDescription = null, size = 18.dp) },
                        onClick = {
                            state.menuExpanded = false
                            state.showSheet = true
                        },
                    )
                    AetherDropdownMenuItem(
                        text = "显示 Snackbar",
                        trailingText = "⏎",
                        onClick = {
                            state.menuExpanded = false
                            state.snackbar.show("来自菜单的操作")
                        },
                    )
                    AetherDropdownMenuDivider()
                    AetherDropdownMenuItem(
                        text = "清空示例数据",
                        leadingIcon = { AetherIcon(SampleIcons.Warning, contentDescription = null, size = 18.dp) },
                        destructive = true,
                        onClick = {
                            state.menuExpanded = false
                            state.showDialog = true
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedbackSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "反馈",
        subtitle = "InfoBar · Tooltip · Dialog · Sheet · Snackbar",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AetherInfoBar(
                title = "已保存",
                message = "外观设置已自动写入本地快照。",
                severity = AetherInfoBarSeverity.Success,
                icon = { AetherIcon(SampleIcons.CheckCircle, contentDescription = null, size = 20.dp) },
            )
            AetherInfoBar(
                title = "HCT 配色",
                message = "主题由 Material Color Utilities 生成，可在外观页切换对比度、配色风格与壁纸种子。",
                severity = AetherInfoBarSeverity.Info,
                icon = { AetherIcon(SampleIcons.Info, contentDescription = null, size = 20.dp) },
            )
            AetherTooltip(
                text = "工具提示：鼠标悬停或长按触发，2.4 秒后自动消失。",
            ) {
                Row(
                    modifier = Modifier
                        .clip(AetherTheme.shapes.small)
                        .background(colors.surfaceContainerHigh)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AetherIcon(SampleIcons.Info, contentDescription = null, size = 18.dp)
                    Spacer(Modifier.width(8.dp))
                    AetherText(
                        text = "长按查看 Tooltip",
                        style = typography.labelMedium,
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AetherButton(
                        text = "选择日期",
                        onClick = { state.showDatePicker = true },
                        variant = AetherButtonVariant.Outline,
                    )
                    AetherButton(
                        text = "选择时间",
                        onClick = { state.showTimePicker = true },
                        variant = AetherButtonVariant.Outline,
                    )
                }
                AetherText(
                    text = "当前：${state.selectedDate} · ${state.selectedTime}",
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AetherButton(
                    text = "对话框",
                    onClick = { state.showDialog = true },
                    variant = AetherButtonVariant.Tonal,
                )
                AetherButton(
                    text = "底部抽屉",
                    onClick = { state.showSheet = true },
                    variant = AetherButtonVariant.Tonal,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AetherButton(
                    text = "Snackbar",
                    onClick = {
                        state.snackbar.show(
                            message = "组件已更新",
                            actionLabel = "查看",
                            onAction = { state.snackbar.show("已打开更新日志") },
                        )
                    },
                    variant = AetherButtonVariant.Outline,
                )
                AetherButton(
                    text = "隐藏提示",
                    onClick = { state.snackbar.dismiss() },
                    variant = AetherButtonVariant.Text,
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                AetherCircularProgressIndicator(progress = 0.68f, diameter = 36.dp)
                AetherCircularProgressIndicator(progress = null, diameter = 36.dp)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AetherLinearProgressIndicator(progress = 0.42f)
                    AetherLinearProgressIndicator(progress = null)
                }
            }
        }
    }
}

@Composable
private fun ShapesSection() {
    val colors = AetherTheme.colors
    SampleSection(
        title = "形状",
        subtitle = "4dp · Squircle · Pill",
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShapeSwatch(
                label = "4dp",
                shape = AetherTheme.shapes.extraSmall,
                color = colors.primaryContainer,
                modifier = Modifier.weight(1f),
            )
            ShapeSwatch(
                label = "Squircle",
                shape = AetherTheme.shapes.card,
                color = colors.secondaryContainer,
                modifier = Modifier.weight(1f),
            )
            ShapeSwatch(
                label = "Pill",
                shape = AetherTheme.shapes.full,
                color = colors.tertiaryContainer,
                modifier = Modifier.weight(1f),
            )
        }
    }
}
