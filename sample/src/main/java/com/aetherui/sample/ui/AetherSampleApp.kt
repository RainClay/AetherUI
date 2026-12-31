//Copyright 2026-2027 RainClay
//SPDX-License-Identifier: Apache-2.0

package com.aetherui.sample.ui

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import com.aetherui.components.AetherAlertDialog
import com.aetherui.components.AetherAvatar
import com.aetherui.components.AetherBottomSheet
import com.aetherui.components.AetherFloatingActionButton
import com.aetherui.components.AetherDatePickerDialog
import com.aetherui.components.AetherIconButton
import com.aetherui.components.AetherNavigationDrawer
import com.aetherui.components.AetherNavigationDrawerItem
import com.aetherui.components.AetherNavigationBar
import com.aetherui.components.AetherNavigationBarItem
import com.aetherui.components.AetherScaffold
import com.aetherui.components.AetherSettingRow
import com.aetherui.components.AetherSettingsDivider
import com.aetherui.components.AetherSidebar
import com.aetherui.components.AetherSidebarHeader
import com.aetherui.components.AetherSidebarItem
import com.aetherui.components.AetherSidebarSection
import com.aetherui.components.AetherSnackbarHost
import com.aetherui.components.AetherTimePickerDialog
import com.aetherui.components.AetherTopAppBar
import com.aetherui.foundation.AetherIcon
import com.aetherui.foundation.AetherText
import com.aetherui.foundation.aetherMicaBackground
import com.aetherui.theme.AetherDynamicColors
import com.aetherui.theme.AetherStyle
import com.aetherui.theme.AetherMotion
import com.aetherui.theme.AetherTheme
import com.aetherui.theme.AetherTypography
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import kotlin.math.roundToInt
import com.aetherui.theme.withFontFamily

private data class SampleTab(
    val label: String,
    val icon: SampleIcon,
)

private val SampleTabs = listOf(
    SampleTab("标本", SampleIcon.Grid),
    SampleTab("校准", SampleIcon.Palette),
    SampleTab("说明", SampleIcon.Info),
)

@Composable
fun AetherSampleApp(
    state: SampleUiState = remember { SampleUiState() },
) {
    val hazeState = remember { HazeState() }
    val componentsListState = rememberLazyListState()
    val showFab by remember {
        derivedStateOf {
            componentsListState.firstVisibleItemIndex == 0 &&
                componentsListState.firstVisibleItemScrollOffset < 16
        }
    }
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (state.themeMode) {
        1 -> false
        2 -> true
        else -> systemDark
    }
    val style = SampleStyles[state.styleIndex.coerceIn(SampleStyles.indices)]
    val wallpaperSeed = AetherDynamicColors.rememberWallpaperSeed()
    val dynamicActive = state.dynamicColor && wallpaperSeed != null
    val effectiveSeed = if (dynamicActive) wallpaperSeed ?: state.seed else state.seed
    val effectiveSeedLabel = if (dynamicActive) "壁纸动态色" else state.seedName
    val effectiveSeedHex = effectiveSeed.toHexString()

    AetherTheme(
        darkTheme = darkTheme,
        seedColor = effectiveSeed,
        contrastLevel = SampleContrastLevels[state.contrastIndex.coerceIn(SampleContrastLevels.indices)],
        variant = SampleVariants[state.variantIndex.coerceIn(SampleVariants.indices)],
        style = style,
        typography = AetherTypography.forStyle(style).withFontFamily(
            if (state.useGoogleSans) SampleFonts.GoogleSans else androidx.compose.ui.text.font.FontFamily.Default,
        ),
        dimensions = state.dimensions,
    ) {
        val colors = AetherTheme.colors
        val view = LocalView.current
        if (!view.isInEditMode) {
            SideEffect {
                val window = (view.context as? Activity)?.window ?: return@SideEffect
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }

        BackHandler(enabled = state.tab != 0) {
            state.tab = 0
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .aetherMicaBackground()
                .drawBehind {
                    val step = 28.dp.toPx()
                    var x = 0f
                    while (x <= size.width) {
                        drawLine(
                            color = colors.outlineVariant.copy(alpha = 0.05f),
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1f,
                        )
                        x += step
                    }
                    var y = 0f
                    while (y <= size.height) {
                        drawLine(
                            color = colors.outlineVariant.copy(alpha = 0.05f),
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1f,
                        )
                        y += step
                    }
                },
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val wide = maxWidth >= 720.dp
                val showSpecimenRail = maxWidth >= 1100.dp

                val topBar: @Composable () -> Unit = {
                    val title: String
                    val subtitle: String
                    when (state.tab) {
                        0 -> {
                            title = "标本台"
                            subtitle = "WinUI / M3 / Miuix"
                        }
                        1 -> {
                            title = "校准"
                            subtitle = "tokens / dimensions / glass"
                        }
                        else -> {
                            title = "说明"
                            subtitle = "sources / license / version"
                        }
                    }
                    AetherTopAppBar(
                        title = title,
                        subtitle = subtitle,
                        largeTitle = style != AetherStyle.WinUI,
                        compact = true,
                        surfaceModifier = if (state.topBarBlur) {
                            Modifier.hazeEffect(state = hazeState) {
                                backgroundColor = colors.surface.copy(alpha = 0.86f)
                                blurRadius = 18.dp
                                noiseFactor = 0.02f
                                fallbackTint = HazeTint(colors.surface.copy(alpha = 0.96f))
                            }
                        } else {
                            Modifier
                        },
                        containerColor = if (state.topBarBlur) {
                            Color.Transparent
                        } else {
                            colors.surface
                        },
                        contentColor = colors.onSurface,
                        showBottomDivider = false,
                        navigationIcon = {
                            AetherIconButton(
                                onClick = {
                                    if (wide) {
                                        state.sidebarCollapsed = !state.sidebarCollapsed
                                    } else {
                                        state.showDrawer = true
                                    }
                                },
                                contentDescription = if (wide) {
                                    if (state.sidebarCollapsed) "展开侧边栏" else "收起侧边栏"
                                } else {
                                    "打开导航抽屉"
                                },
                                size = 40.dp,
                            ) {
                                SampleAssetIcon(SampleIcon.Menu, state.assetPack)
                            }
                        },
                        actions = {
                            AetherIconButton(
                                onClick = {
                                    state.themeMode = if (darkTheme) 1 else 2
                                },
                                contentDescription = if (darkTheme) "切换到浅色模式" else "切换到深色模式",
                            ) {
                                SampleAssetIcon(
                                    icon = if (darkTheme) SampleIcon.LightMode else SampleIcon.DarkMode,
                                    pack = state.assetPack,
                                )
                            }
                        },
                    )
                }

                val bottomBar: (@Composable () -> Unit)? = if (wide) {
                    null
                } else {
                    {
                        AetherNavigationBar(
                            containerColor = colors.surface,
                            compact = true,
                        ) {
                            SampleTabs.forEachIndexed { index, tab ->
                                AetherNavigationBarItem(
                                    selected = state.tab == index,
                                    onClick = { state.tab = index },
                                    icon = { SampleAssetIcon(tab.icon, state.assetPack) },
                                    label = tab.label,
                                )
                            }
                        }
                    }
                }

                val floatingActionButton: (@Composable () -> Unit)? = if (state.tab == 0) {
                    {
                        AnimatedVisibility(
                            visible = showFab,
                            enter = fadeIn(tween(180)) + scaleIn(
                                initialScale = 0.78f,
                                animationSpec = AetherMotion.gentle(),
                            ),
                            exit = fadeOut(tween(120)) + scaleOut(
                                targetScale = 0.78f,
                                animationSpec = tween(120),
                            ),
                        ) {
                            AetherFloatingActionButton(
                                onClick = {
                                    state.sampleItems += 1
                                    val created = state.sampleItems
                                    state.snackbar.show(
                                        message = "已新增第 $created 个示例项",
                                        actionLabel = "撤销",
                                        onAction = {
                                            state.sampleItems = (state.sampleItems - 1).coerceAtLeast(0)
                                        },
                                    )
                                },
                                contentDescription = "新增示例项",
                            ) {
                                SampleAssetIcon(SampleIcon.Add, state.assetPack)
                            }
                        }
                    }
                } else {
                    null
                }

                AetherScaffold(
                    topBar = topBar,
                    bottomBar = bottomBar,
                    snackbarHost = { AetherSnackbarHost(state.snackbar) },
                    floatingActionButton = floatingActionButton,
                    containerColor = Color.Transparent,
                    contentColor = colors.onBackground,
                ) { padding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .then(if (state.topBarBlur) Modifier.hazeSource(state = hazeState) else Modifier),
                    ) {
                        if (wide) {
                            AetherSidebar(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .padding(top = padding.calculateTopPadding()),
                                collapsed = state.sidebarCollapsed,
                                containerColor = colors.surface.copy(alpha = 0.94f),
                                header = {
                                    AetherSidebarHeader(
                                        title = "标本台",
                                        subtitle = "WinUI / M3 / Miuix",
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
                                    if (!state.sidebarCollapsed) {
                                        AetherText(
                                            text = "v0.15.0 / Jetpack Compose",
                                            style = AetherTheme.typography.bodySmall,
                                            color = colors.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp),
                                        )
                                    }
                                },
                            ) {
                                AetherSidebarSection(title = "索引") {
                                    SampleTabs.forEachIndexed { index, tab ->
                                        AetherSidebarItem(
                                            selected = state.tab == index,
                                            onClick = { state.tab = index },
                                            icon = { SampleAssetIcon(tab.icon, state.assetPack) },
                                            label = tab.label,
                                        )
                                    }
                                }
                                AetherSidebarSection(title = "工具") {
                                    AetherSidebarItem(
                                        selected = false,
                                        onClick = { state.showDrawer = true },
                                        icon = { SampleAssetIcon(SampleIcon.Layers, state.assetPack) },
                                        label = "打开抽屉",
                                        supportingText = "检查模态抽屉",
                                    )
                                    AetherSidebarItem(
                                        selected = false,
                                        onClick = {
                                            state.themeMode = if (darkTheme) 1 else 2
                                        },
                                        icon = {
                                            SampleAssetIcon(
                                                icon = if (darkTheme) SampleIcon.LightMode else SampleIcon.DarkMode,
                                                pack = state.assetPack,
                                            )
                                        },
                                        label = "切换主题",
                                    )
                                }
                            }
                        }
                        AnimatedContent(
                            targetState = state.tab,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            transitionSpec = {
                                val direction = if (targetState > initialState) 1 else -1
                                (slideInHorizontally(
                                    animationSpec = tween(320, easing = AetherMotion.StandardEasing),
                                ) { width -> direction * width / 5 } +
                                    fadeIn(tween(260, easing = AetherMotion.StandardEasing)))
                                    .togetherWith(
                                        slideOutHorizontally(
                                            animationSpec = tween(240, easing = AetherMotion.ExitEasing),
                                        ) { width -> -direction * width / 5 } +
                                            fadeOut(tween(180, easing = AetherMotion.ExitEasing)),
                                    )
                                    .using(SizeTransform(clip = true))
                            },
                            label = "sampleTab",
                        ) { tab ->
                            val bottom = padding.calculateBottomPadding()
                            val top = padding.calculateTopPadding()
                            when (tab) {
                                0 -> ComponentsScreen(state, top, bottom, componentsListState)
                                1 -> SettingsScreen(
                                    state = state,
                                    topPadding = top,
                                    bottomPadding = bottom,
                                    wallpaperAvailable = wallpaperSeed != null,
                                )
                                else -> AboutScreen(top, bottom)
                            }
                        }
                        if (showSpecimenRail) {
                            SpecimenRail(
                                modifier = Modifier
                                    .padding(
                                        top = padding.calculateTopPadding() + 12.dp,
                                        bottom = padding.calculateBottomPadding(),
                                    ),
                                state = state,
                            )
                        }
                    }
                }
            }

            if (state.showDialog) {
                AetherAlertDialog(
                    onDismissRequest = { state.showDialog = false },
                    title = "清空示例数据？",
                    text = "示例开关、输入内容与外观偏好会恢复默认，此操作不可撤销。",
                    confirmText = "清空",
                    onConfirm = {
                        state.reset()
                        state.showDialog = false
                        state.snackbar.show("示例数据已清空")
                    },
                    dismissText = "取消",
                    destructive = true,
                    icon = {
                        AetherIcon(
                            imageVector = SampleIcons.Warning,
                            contentDescription = null,
                            tint = colors.error,
                            size = 32.dp,
                        )
                    },
                )
            }

            AetherDatePickerDialog(
                show = state.showDatePicker,
                onDismissRequest = { state.showDatePicker = false },
                onDateSelected = { date ->
                    state.selectedDate = date
                    state.snackbar.show("已选择 ${date.year}年${date.month}月${date.day}日")
                },
                initialDate = state.selectedDate,
                title = "选择日期",
                confirmText = "确定",
                dismissText = "取消",
                todayText = "今天",
                weekdayLabels = listOf("一", "二", "三", "四", "五", "六", "日"),
                monthFormatter = { year, month -> "${year}年${month}月" },
                dateFormatter = { date -> "${date.year}年${date.month}月${date.day}日" },
                previousMonthContentDescription = "上个月",
                nextMonthContentDescription = "下个月",
                yearPickerTitle = "选择年份",
                yearPickerDismissText = "取消",
                previousYearPageContentDescription = "上一页年份",
                nextYearPageContentDescription = "下一页年份",
            )

            AetherTimePickerDialog(
                show = state.showTimePicker,
                onDismissRequest = { state.showTimePicker = false },
                onTimeSelected = { time ->
                    state.selectedTime = time
                    state.snackbar.show("已选择 ${time.hour.toString().padStart(2, '0')}:${time.minute.toString().padStart(2, '0')}")
                },
                initialTime = state.selectedTime,
                title = "选择时间",
                confirmText = "确定",
                dismissText = "取消",
                hourLabel = "时",
                minuteLabel = "分",
                amLabel = "上午",
                pmLabel = "下午",
            )

            AetherNavigationDrawer(
                open = state.showDrawer,
                onDismissRequest = { state.showDrawer = false },
                floating = true,
                header = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(AetherTheme.shapes.card)
                                .background(colors.primary),
                            contentAlignment = Alignment.Center,
                        ) {
                            AetherIcon(
                                imageVector = SampleIcons.Layers,
                                contentDescription = null,
                                tint = colors.onPrimary,
                                size = 22.dp,
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            AetherText(text = "AetherUI", style = AetherTheme.typography.titleMedium)
                            AetherText(
                                text = "WinUI × M3 × Miuix",
                                style = AetherTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant,
                            )
                        }
                    }
                },
            ) {
                SampleTabs.forEachIndexed { index, tab ->
                    AetherNavigationDrawerItem(
                        selected = state.tab == index,
                        onClick = {
                            state.tab = index
                            state.showDrawer = false
                        },
                        icon = { SampleAssetIcon(tab.icon, state.assetPack) },
                        label = tab.label,
                    )
                    Spacer(Modifier.height(4.dp))
                }
                Spacer(Modifier.weight(1f))
                AetherText(
                    text = "v0.15.0 / Jetpack Compose",
                    style = AetherTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }

            ProjectActionsSheet(
                state = state,
                seedLabel = effectiveSeedLabel,
                seedHex = effectiveSeedHex,
            )
        }
    }
}

@Composable
private fun ProjectActionsSheet(
    state: SampleUiState,
    seedLabel: String,
    seedHex: String,
) {
    val context = LocalContext.current
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val systemDark = isSystemInDarkTheme()
    val currentDark = when (state.themeMode) {
        1 -> false
        2 -> true
        else -> systemDark
    }

    AetherBottomSheet(
        show = state.showSheet,
        onDismissRequest = { state.showSheet = false },
    ) {
        Spacer(Modifier.height(4.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
        ) {
            AetherText(text = "项目操作", style = typography.headlineSmall)
            Spacer(Modifier.height(6.dp))
            AetherText(
                text = "当前种子：$seedLabel · $seedHex",
                style = typography.bodyMedium,
                color = colors.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(12.dp))
        AetherSettingRow(
            title = "复制种子色",
            supportingText = seedHex,
            showChevron = true,
            onClick = {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("AetherUI seed", seedHex))
                state.showSheet = false
                state.snackbar.show("已复制 $seedHex")
            },
        )
        AetherSettingsDivider()
        AetherSettingRow(
            title = "切换明暗",
            supportingText = if (currentDark) "当前深色，切换到浅色" else "当前浅色，切换到深色",
            showChevron = true,
            onClick = {
                state.themeMode = if (currentDark) 1 else 2
                state.showSheet = false
                state.snackbar.show(if (currentDark) "已切换到浅色模式" else "已切换到深色模式")
            },
        )
        AetherSettingsDivider()
        AetherSettingRow(
            title = "重置示例状态",
            supportingText = "恢复默认开关、种子色与输入内容",
            showChevron = true,
            onClick = {
                state.reset()
                state.showSheet = false
                state.snackbar.show("示例状态已重置")
            },
        )
        AetherSettingsDivider()
        AetherSettingRow(
            title = "取消",
            onClick = { state.showSheet = false },
        )
        Spacer(Modifier.height(4.dp))
    }
}


@Composable
private fun SpecimenRail(
    modifier: Modifier = Modifier,
    state: SampleUiState,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    val mono = typography.labelSmall.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
    Column(
        modifier = modifier
            .width(196.dp)
            .fillMaxHeight()
            .background(colors.surface.copy(alpha = 0.55f))
            .drawBehind {
                val stroke = 1.dp.toPx()
                drawLine(
                    color = colors.outlineVariant.copy(alpha = 0.35f),
                    start = Offset(stroke / 2, 0f),
                    end = Offset(stroke / 2, size.height),
                    strokeWidth = stroke,
                )
            }
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        AetherText(
            text = "MEASUREMENTS",
            style = mono,
            color = colors.primary,
        )
        RailToken("seed", state.seedHex)
        RailToken("dialect", SampleStyleLabels[state.styleIndex.coerceIn(SampleStyleLabels.indices)])
        RailToken("variant", SampleVariantLabels[state.variantIndex.coerceIn(SampleVariantLabels.indices)])
        RailToken("nav", "${state.navHeight.roundToInt()} dp")
        RailToken("bar gap", "${state.navBottomGap.roundToInt()} dp")
        RailToken("glass", "${state.glassRefractionHeight.roundToInt()} / ${state.glassRefractionAmount.roundToInt()} dp")
        AetherText(
            text = "三套方言共享同一组尺寸与状态语义。",
            style = typography.bodySmall,
            color = colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun RailToken(label: String, value: String) {
    val colors = AetherTheme.colors
    val mono = AetherTheme.typography.labelSmall.copy(
        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
    )
    Column {
        AetherText(text = label, style = mono, color = colors.onSurfaceVariant)
        AetherText(
            text = value,
            style = AetherTheme.typography.labelLarge.copy(
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
            ),
            color = colors.onSurface,
        )
    }
}
