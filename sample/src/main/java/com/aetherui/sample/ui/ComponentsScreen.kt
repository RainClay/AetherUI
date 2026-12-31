//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.components.AetherAnimatedCounter
import com.aetherui.components.AetherAvatar
import com.aetherui.components.AetherGauge
import com.aetherui.components.AetherLiveIndicator
import com.aetherui.components.AetherMarquee
import com.aetherui.components.AetherBanner
import com.aetherui.components.AetherCommandBar
import com.aetherui.components.AetherPagination
import com.aetherui.components.AetherButton
import com.aetherui.components.AetherButtonVariant
import com.aetherui.components.AetherCheckboxRow
import com.aetherui.components.AetherDropdownMenu
import com.aetherui.components.AetherDropdownMenuItem
import com.aetherui.components.AetherDropdownMenuDivider
import com.aetherui.components.AetherExpander
import com.aetherui.components.AetherCircularProgressIndicator
import com.aetherui.foundation.AetherIcon
import com.aetherui.components.AetherIconButton
import com.aetherui.components.AetherInfoBar
import com.aetherui.components.AetherLiquidGlassPanel
import com.aetherui.components.AetherInfoBarSeverity
import com.aetherui.components.AetherLinearProgressIndicator
import com.aetherui.components.AetherSegmentedControl
import com.aetherui.components.AetherTabRow
import com.aetherui.components.AetherSettingsDivider
import com.aetherui.components.AetherSidebar
import com.aetherui.components.AetherSidebarHeader
import com.aetherui.components.AetherSidebarItem
import com.aetherui.components.AetherSidebarSection
import com.aetherui.components.AetherSkeleton
import com.aetherui.components.AetherStep
import com.aetherui.components.AetherStepper
import com.aetherui.components.AetherStepperOrientation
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
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(key = "hero") { BenchHero(state) }
        item(key = "dialects") { DialectStrip(state) }
        item(key = "buttons") { ButtonsSection(state) }
        item(key = "inputs") { InputsSection(state) }
        item(key = "controls") { ControlsSection(state) }
        item(key = "navigation") { NavigationSection(state) }
        item(key = "sidebar") { SidebarSection(state) }
        item(key = "stepper") { StepperSection(state) }
        item(key = "skeleton") { SkeletonSection() }
        item(key = "advanced") { AdvancedSection(state) }
        item(key = "dynamic") { DynamicSection(state) }
        item(key = "feedback") { FeedbackSection(state) }
        item(key = "shapes") { ShapesSection() }
    }
}

@Composable
private fun BenchHero(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val ink = Color(0xFF101417)
    val dark = colors.background.luminance() < 0.5f
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(370.dp)
            .clip(AetherTheme.shapes.large)
            .background(ink)
            .border(1.dp, Color.White.copy(alpha = 0.08f), AetherTheme.shapes.large),
    ) {
        Canvas(Modifier.matchParentSize()) {
            val step = 24.dp.toPx()
            var x = 0f
            while (x <= size.width) {
                drawLine(
                    color = Color.White.copy(alpha = 0.06f),
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 1f,
                )
                x += step
            }
            var y = 0f
            while (y <= size.height) {
                drawLine(
                    color = Color.White.copy(alpha = 0.06f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f,
                )
                y += step
            }
            drawCircle(
                color = colors.primary.copy(alpha = if (dark) 0.14f else 0.22f),
                radius = size.minDimension * 0.46f,
                center = Offset(size.width * 0.18f, size.height * 0.24f),
            )
            drawCircle(
                color = colors.tertiary.copy(alpha = if (dark) 0.12f else 0.18f),
                radius = size.minDimension * 0.38f,
                center = Offset(size.width * 0.88f, size.height * 0.78f),
            )
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.Transparent,
                        colors.primary.copy(alpha = 0.14f),
                        colors.tertiary.copy(alpha = 0.12f),
                        Color.Transparent,
                    ),
                    start = Offset(0f, size.height * 0.15f),
                    end = Offset(size.width, size.height * 0.85f),
                ),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AetherText(
                    text = "SPECIMEN 00",
                    style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                    color = Color.White.copy(alpha = 0.55f),
                )
                Spacer(Modifier.weight(1f))
                AetherText(
                    text = "SURFACE",
                    style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                    color = Color.White.copy(alpha = 0.55f),
                )
            }
            Spacer(Modifier.weight(1f))
            AetherText(text = "AetherUI", style = typography.displaySmall, color = Color.White)
            Spacer(Modifier.height(6.dp))
            AetherText(
                text = "三套语法，一张标本台。",
                style = typography.titleMedium,
                color = Color.White.copy(alpha = 0.82f),
            )
            Spacer(Modifier.height(4.dp))
            AetherText(
                text = "WinUI / Material 3 / Miuix",
                style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                color = Color.White.copy(alpha = 0.55f),
            )
            Spacer(Modifier.height(16.dp))
            AetherLiquidGlassPanel(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp),
                backdrop = { BenchLensBackdrop() },
                refractionHeight = state.glassRefractionHeight.dp,
                refractionAmount = state.glassRefractionAmount.dp,
                depthEffect = state.glassDepth,
                chromaticAberration = state.glassChromatic,
                contentPadding = PaddingValues(16.dp),
            ) {
                AetherText(text = "Liquid Glass", style = typography.titleLarge, color = Color.White)
                Spacer(Modifier.height(4.dp))
                AetherText(
                    text = "refraction ${state.glassRefractionHeight.roundToInt()} / ${state.glassRefractionAmount.roundToInt()} dp",
                    style = typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                    color = Color.White.copy(alpha = 0.72f),
                )
            }
        }
    }
}

@Composable
private fun DialectStrip(state: SampleUiState) {
    val colors = AetherTheme.colors
    SampleSection(
        title = "三种方言",
        code = "DIALECT",
        subtitle = "r 4 / 20 / 28",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SampleStyles.forEachIndexed { index, dialect ->
                val itemModifier = Modifier.weight(1f)
                AetherTheme(colors = colors, style = dialect) {
                    val nested = AetherTheme.colors
                    Column(modifier = itemModifier) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .clip(AetherTheme.shapes.large)
                                .background(
                                    when (index) {
                                        0 -> nested.primary
                                        1 -> nested.secondary
                                        else -> nested.tertiary
                                    },
                                )
                                .border(
                                    width = 1.dp,
                                    color = colors.outlineVariant.copy(alpha = 0.5f),
                                    shape = AetherTheme.shapes.large,
                                ),
                        )
                        Spacer(Modifier.height(8.dp))
                        AetherText(
                            text = SampleStyleLabels[index],
                            style = AetherTheme.typography.titleSmall,
                        )
                        AetherText(
                            text = when (index) {
                                0 -> "r 4dp"
                                1 -> "r 20dp"
                                else -> "r 28dp"
                            },
                            style = AetherTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = colors.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxScope.BenchLensBackdrop() {
    val colors = AetherTheme.colors
    val dark = colors.background.luminance() < 0.5f
    Box(
        modifier = Modifier
            .matchParentSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF0E1418),
                        colors.primary.copy(alpha = if (dark) 0.28f else 0.55f),
                        colors.tertiary.copy(alpha = if (dark) 0.20f else 0.42f),
                    ),
                ),
            ),
    ) {
        Canvas(Modifier.matchParentSize()) {
            val step = 22.dp.toPx()
            var x = 0f
            while (x <= size.width) {
                drawLine(
                    color = Color.White.copy(alpha = 0.10f),
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 1f,
                )
                x += step
            }
            var y = 0f
            while (y <= size.height) {
                drawLine(
                    color = Color.White.copy(alpha = 0.10f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f,
                )
                y += step
            }
        }
    }
}

@Composable
private fun ButtonsSection(state: SampleUiState) {
    SampleSection(
        title = "动作",
        code = "ACTION",
        subtitle = "h 40 / r 20",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AetherButton(
                    text = "主要",
                    onClick = { state.snackbar.show("点击了主要按钮") },
                    leadingIcon = when (state.buttonIconIndex) {
                        1 -> { { SampleAssetIcon(SampleIcon.Grid, state.assetPack, size = 18.dp) } }
                        2 -> { { SampleAssetIcon(SampleIcon.Palette, state.assetPack, size = 18.dp) } }
                        3 -> { { SampleAssetIcon(SampleIcon.Info, state.assetPack, size = 18.dp) } }
                        else -> null
                    },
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
        code = "INPUT",
        subtitle = "h 56 / r 28",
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
        code = "CONTROL",
        subtitle = "rows 44 / r full",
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
        code = "NAV",
        subtitle = "bar 76 / rail 80",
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
private fun SidebarSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "侧边栏",
        code = "SIDEBAR",
        subtitle = "w 264 / 76",
        contentPadding = PaddingValues(12.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(AetherTheme.shapes.card)
                .background(colors.surfaceContainerLow),
        ) {
            AetherSidebar(
                width = 220.dp,
                containerColor = colors.surfaceContainerHigh,
                header = {
                    AetherSidebarHeader(
                        title = "工作区",
                        subtitle = "AetherUI",
                        leadingIcon = {
                            AetherAvatar(
                                initials = "AE",
                                size = 32.dp,
                                containerColor = colors.primary,
                                contentColor = colors.onPrimary,
                            )
                        },
                    )
                },
                footer = {
                    AetherText(
                        text = "v0.15.0 · 预览",
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp),
                    )
                },
            ) {
                AetherSidebarSection(title = "导航") {
                    AetherSidebarItem(
                        selected = true,
                        onClick = {},
                        icon = { SampleAssetIcon(SampleIcon.Grid, state.assetPack, size = 20.dp) },
                        label = "组件",
                    )
                    AetherSidebarItem(
                        selected = false,
                        onClick = {},
                        icon = { SampleAssetIcon(SampleIcon.Palette, state.assetPack, size = 20.dp) },
                        label = "外观",
                    )
                    AetherSidebarItem(
                        selected = false,
                        onClick = {},
                        icon = { SampleAssetIcon(SampleIcon.Info, state.assetPack, size = 20.dp) },
                        label = "关于",
                    )
                }
                AetherSidebarSection(title = "工具") {
                    AetherSidebarItem(
                        selected = false,
                        onClick = {},
                        icon = { SampleAssetIcon(SampleIcon.Search, state.assetPack, size = 20.dp) },
                        label = "搜索",
                        supportingText = "命令面板",
                    )
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                AetherText(text = "内容区", style = typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                AetherText(
                    text = "侧边栏是常驻布局组件；窄屏仍使用模态 Drawer。",
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun AdvancedSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "高级",
        code = "ADVANCED",
        subtitle = "banner / command / pager",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (state.bannerVisible) {
                AetherBanner(
                    message = "新版本已就绪：加入 Banner、CommandBar 与分页组件。",
                    severity = AetherInfoBarSeverity.Info,
                    icon = { SampleAssetIcon(SampleIcon.Info, state.assetPack, size = 20.dp) },
                    actionLabel = "查看",
                    onAction = { state.snackbar.show("查看更新说明") },
                    dismissible = true,
                    onDismiss = { state.bannerVisible = false },
                )
            } else {
                AetherText(
                    text = "Banner 已关闭",
                    style = typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
                AetherButton(
                    text = "重新显示 Banner",
                    onClick = { state.bannerVisible = true },
                    variant = AetherButtonVariant.Text,
                )
            }
            AetherCommandBar(
                title = "已选择 3 项",
                subtitle = "批量操作",
                navigationIcon = {
                    AetherIconButton(
                        onClick = {},
                        contentDescription = "关闭选择",
                        size = 40.dp,
                    ) {
                        SampleAssetIcon(SampleIcon.Close, state.assetPack)
                    }
                },
                actions = {
                    AetherIconButton(
                        onClick = { state.snackbar.show("已标记") },
                        contentDescription = "标记",
                        size = 40.dp,
                    ) {
                        SampleAssetIcon(SampleIcon.Info, state.assetPack)
                    }
                    AetherIconButton(
                        onClick = { state.snackbar.show("已删除") },
                        contentDescription = "删除",
                        size = 40.dp,
                    ) {
                        SampleAssetIcon(SampleIcon.Warning, state.assetPack)
                    }
                },
                overflow = {
                    AetherIconButton(
                        onClick = {},
                        contentDescription = "更多操作",
                        size = 40.dp,
                    ) {
                        SampleAssetIcon(SampleIcon.Menu, state.assetPack)
                    }
                },
            )
            AetherPagination(
                page = state.page,
                pageCount = 8,
                onPageChange = { state.page = it },
                modifier = Modifier.fillMaxWidth(),
            )
            AetherText(
                text = "当前第 ${state.page + 1} 页 / 共 8 页",
                style = typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun DynamicSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "动态",
        code = "DYNAMIC",
        subtitle = "counter / gauge / ticker",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AetherAnimatedCounter(
                    value = state.goalValue,
                    style = typography.headlineMedium,
                    color = colors.primary,
                    suffix = " dp",
                    modifier = Modifier.weight(1f),
                )
                AetherButton(
                    text = "+16",
                    onClick = { state.goalValue += 16 },
                    variant = AetherButtonVariant.Tonal,
                )
                Spacer(Modifier.width(8.dp))
                AetherButton(
                    text = "−8",
                    onClick = { state.goalValue = (state.goalValue - 8).coerceAtLeast(0) },
                    variant = AetherButtonVariant.Text,
                )
            }
            AetherGauge(
                progress = state.gaugeValue,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                size = 120.dp,
            )
            AetherLiveIndicator(
                label = "live / 每 1.1s 刷新",
                color = colors.success,
            )
            AetherMarquee(
                text = "单行跑马灯：用于标题溢出、状态播报或长文本提示，点击按钮可切换内容。",
                style = typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FeedbackSection(state: SampleUiState) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    SampleSection(
        title = "反馈",
        code = "FEEDBACK",
        subtitle = "snack / info / progress",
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
private fun StepperSection(state: SampleUiState) {
    val typography = AetherTheme.typography
    val steps = listOf(
        AetherStep("选择种子", "确定主色"),
        AetherStep("校准令牌", "尺寸与玻璃"),
        AetherStep("完成", "导出主题"),
    )
    SampleSection(
        title = "步骤",
        code = "STEPPER",
        subtitle = "3 steps / horizontal",
    ) {
        AetherStepper(
            steps = steps,
            currentStep = state.stepperStep,
            onStepClick = { state.stepperStep = it },
            stateDescription = { index ->
                when {
                    index < state.stepperStep -> "已完成"
                    index == state.stepperStep -> "当前步骤"
                    else -> "未开始"
                }
            },
        )
        Spacer(Modifier.height(16.dp))
        AetherText(
            text = "当前步骤 ${state.stepperStep + 1} / ${steps.size}；点击可跳转。",
            style = typography.bodySmall,
            color = AetherTheme.colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(12.dp))
        AetherStepper(
            steps = steps,
            currentStep = state.stepperStep,
            orientation = AetherStepperOrientation.Vertical,
            onStepClick = { state.stepperStep = it },
        )
    }
}

@Composable
private fun SkeletonSection() {
    val colors = AetherTheme.colors
    SampleSection(
        title = "骨架屏",
        code = "SKELETON",
        subtitle = "shimmer / static",
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AetherSkeleton(
                modifier = Modifier.size(48.dp),
                shape = androidx.compose.foundation.shape.CircleShape,
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                AetherSkeleton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(16.dp),
                )
                Spacer(Modifier.height(8.dp))
                AetherSkeleton(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(12.dp),
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        AetherSkeleton(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),
            shape = AetherTheme.shapes.medium,
        )
        Spacer(Modifier.height(8.dp))
        Spacer(Modifier.height(10.dp))
        AetherSkeleton(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .height(12.dp),
            animated = false,
        )
        Spacer(Modifier.height(8.dp))
        AetherText(
            text = "animated = false 时保持静态，可用于减少动画偏好。",
            style = AetherTheme.typography.bodySmall,
            color = colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun ShapesSection() {
    val colors = AetherTheme.colors
    SampleSection(
        title = "形状",
        code = "SHAPE",
        subtitle = "4 / 20 / full",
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
