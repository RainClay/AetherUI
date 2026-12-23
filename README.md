# AetherUI

[![CI](https://github.com/RainClay/AetherUI/actions/workflows/ci.yml/badge.svg)](https://github.com/RainClay/AetherUI/actions/workflows/ci.yml)

一个参考 **WinUI (Fluent)**、**Material Design 3** 与 **Miuix (HyperOS)** 的 Android Jetpack Compose UI 库。v0.15.0 提供 HCT 色阶驱动的主题令牌、20 余个可组合组件，以及一个可直接安装的示例 App。

> 假设：目标平台为 Android 单平台、Kotlin + Jetpack Compose、`minSdk 24`、`compileSdk 37.2`；库本身不依赖 Material 组件，Material 3 只作为设计参考。

---

## 1. 它是什么，不是什么

**是：**

- 一个可编译的 Gradle 库模块 `:aether-ui`，可直接作为本地模块引用，也可以自行发布到 Maven。
- 一套语义化主题：`AetherColorScheme`（45 个颜色角色，由 HCT 生成）、`AetherTypography`、`AetherShapes`、间距与尺寸令牌、`AetherMotion`。
- 三种主要风格：`AetherStyle.WinUI` / `AetherStyle.Material3` / `AetherStyle.Miuix`，切换形状阶梯与排版，颜色/对比度/配色风格保持独立。
- Material You 风格选项：3 档对比度、7 种配色风格（Tonal Spot / Vibrant / Expressive / Content / Neutral / Monochrome / Fidelity）、可选壁纸主色种子。
- 一个统一的表面原语 `AetherSurface`：背景、圆角裁剪、色调叠加、按压/悬停/焦点状态层、焦点环、按压缩放和点击/选中语义都在这里处理。示例使用 Google Sans，可通过 `AetherTypography.withFontFamily` 替换。
- 常驻导航：可折叠 `AetherSidebar` + header/section/item，适合平板与桌面；圆形 `AetherAvatar` 支持图片或首字母。
- 一个透明液态玻璃效果：`Modifier.aetherLiquidGlass` / `AetherLiquidGlassCard`，以及会把背景轻微放大的 `AetherLiquidGlassPanel`；带动态高光、边缘折射和底部透镜阴影。
- 一套按场景组织的组件：顶栏、导航栏/导航轨/导航抽屉/侧边栏、Scaffold、按钮、头像、SearchBar、输入框、选择栏、DatePicker、TimePicker、对话框、底部抽屉、Snackbar、InfoBar、进度条。
- 一个“标本台”示例 App：石墨/铜绿实验室配色、单体标本页、等宽尺寸读数、宽屏侧边栏与测量栏，以及明暗/种子色/对比度/配色风格/主要风格切换、壁纸动态色和 Haze 顶栏。

**不是：**

- 不是 WinUI 或 Material 3 的逐像素复刻。
- 不是 Compose Multiplatform 库；目前只提供 Android 目标。
- 不内置图标库（示例中的图标来自 Material Icons 路径，仅用于演示）。
- 动态取色只把壁纸主色当作种子，不直接使用系统 Material You 调色板。
- Haze 背景模糊目前接入在示例 App 的顶栏；Android 12+ 使用 RenderEffect，低版本退化为半透明 tint。底栏改为浮动 compact 表面，AcrylicCard 还没有模糊其背后的内容。
- 不包含完整设计系统里的大而全组件：暂无日期范围选择、表盘式 TimePicker、完整搜索建议等。

---

## 2. 三种体系如何分工

| 来源 | 吸收的内容 | 在 AetherUI 中的落点 |
| --- | --- | --- |
| **WinUI / Fluent** | 强调色与焦点表达、紧凑控件、InfoBar、导航选中标记、大标题、Mica 层次感 | 焦点环（2dp content color）、InfoBar 左侧 4dp 严重性色条、导航轨 3dp 强调条、56dp 紧凑顶栏、`aetherMicaBackground` + Haze 栏位模糊 |
| **Material 3** | HCT 种子色 → 色调板、对比度档位、配色风格、语义颜色角色、状态层、FAB、导航栏/导航轨、分段控件、形状阶梯、动效 | `AetherColorScheme.fromSeed`、`AetherContrastLevel`、`AetherColorVariant`、45 个颜色角色、`AetherSurface` 状态层、`AetherFloatingActionButton`、`AetherNavigationBar/Rail`、`AetherSegmentedControl`、`AetherShapes` |
| **Miuix / HyperOS** | Squircle 圆角、分组设置卡、大标题页头、半透明卡片、克制的边框与阴影、选择栏、抽屉 | `SquircleShape`、`AetherShapes.card/button/field/dialog`、`AetherSettingsGroup`（12dp 外边距 + 16dp 内边距 + 28dp 标题缩进）、`AetherAcrylicCard`、`AetherSelectionBar`、`AetherNavigationDrawer` |

`AetherStyle` 把这三套体系收敛为运行时可切换的形状/排版预设：WinUI 使用 8dp 卡片、4dp 按钮/Chip/SearchBar/分段控件、1dp 清晰边框与紧凑 24sp 标题；M3 使用 12dp 卡片、28dp 对话框、全圆角按钮、无边框 tonal 表面和常规字重；Miuix 保留 20dp squircle、半粗标题与 Acrylic 卡片。颜色角色和 HCT 配色不受风格切换影响。

### 关键数值（不是随手写的）

| 位置 | 数值 |
| --- | --- |
| 页面水平栅格 | 卡片外边距 12dp；卡片内边距 16dp；分组标题缩进 28dp（= 12 + 16，与卡片文字对齐） |
| 卡片 | 20dp squircle；1dp `outlineVariant` 55% 边框；默认 1dp 色调叠加；无重阴影 |
| 按钮 | 高度 32 / 40 / 48dp；14dp squircle；`labelLarge`；按压缩放 0.97；Destructive 使用 `errorContainer` 柔和填充 |
| 输入框 | 最小高度 56dp；14dp squircle；常态 1dp `outlineVariant` 55% 边框，聚焦 2dp 强调色；标签在输入框上方（WinUI 习惯） |
| SearchBar | 52dp 高；全圆角；聚焦边框 2dp；内置搜索/清空图标与 IME Search |
| 顶栏 | 紧凑 56dp；大标题页头 48dp + 28sp 标题 + 12dp 底部留白；`compact` 浮动 28dp 圆角卡（12dp 边距 + 6dp 顶部间距）；`statusBarsPadding` 自处理 |
| 底部导航 | 内容高 64dp + 系统导航栏 inset；选中指示器 64×32dp 胶囊；`navigationBarsPadding` 自处理 |
| 导航轨 | 宽 80dp；选中指示器 56×32dp；左侧 3×24dp 强调条；`navigationBarsPadding` 自处理 |
| 开关 | 52×32dp 轨道；24dp 滑块；关 4dp / 开 24dp 偏移；关闭态为 `surface` 滑块 + `outlineVariant` 描边 |
| 复选框 / 单选框 | 20dp 视觉尺寸；48dp 触控区域 |
| 分段控件 | 36dp 段高 + 3dp 容器内边距；全圆角胶囊；单例选中胶囊在段间滑动，选中段使用 `surface` 角色 |
| Miuix 选择栏 | 44dp 高（4dp 内边距 + 36dp 段高）；`primaryContainer` 选中胶囊；选中标签 SemiBold |
| DatePicker | 月历 6×7 网格；日期 40dp 单元；选中 `primary` 圆形单元；今天 1dp 描边；最大对话框宽 400dp |
| NavigationDrawer | 宽 300dp；`floating=true` 时左右/上下 12dp 外边距 + 全圆角（跟 dialog 形状），否则全高贴边、只圆右侧（`drawer` 形状）；scrim 32% |
| 紧凑导航 | 顶栏浮动 28dp 圆角卡（12dp 边距）；底栏浮动胶囊：76dp 高、左右 16dp + 8dp 垂直，最大 420dp；TabRow compact：96dp/项居中 |
| 动效 | 快 150ms、标准 260ms、慢 380ms；空间变化用 `spring(0.9, 260)`；退场 160–240ms |

---

## 3. 目录结构

```text
aether-ui/
  src/main/java/com/aetherui/
    theme/
      AetherColorScheme.kt   # 颜色角色 + HCT 方案 + readableOn
      AetherColorOptions.kt  # 对比度档位 / 配色风格枚举
      AetherDynamicColors.kt # 壁纸主色种子（Android 8.1+）
      AetherTypography.kt    # 排版
      AetherShapes.kt        # 形状阶梯
      AetherMotion.kt        # 动效令牌
      AetherTheme.kt         # AetherTheme + CompositionLocal
      AetherTokens.kt        # 间距 / 尺寸
    foundation/
      SquircleShape.kt       # superellipse Shape
      AetherSurface.kt       # 统一表面原语
      AetherText.kt          # BasicText 封装
      AetherIcon.kt          # ImageVector + 主题 tint
      AetherChevron.kt       # 手绘 chevron
      AetherEffects.kt       # Mica 背景 / Acrylic / Liquid Glass 表面
      AetherDivider.kt       # 分隔线
    theme/
      AetherStyle.kt         # WinUI / Material3 / Miuix 形状与排版预设
    components/
      AetherButton.kt        # Button / IconButton / FAB / Extended FAB
      AetherCard.kt          # Card / AcrylicCard / LiquidGlassCard
      AetherLiquidGlass.kt   # 透明玻璃 + 背景放大透镜面板
      AetherTopAppBar.kt
      AetherNavigation.kt    # NavigationBar / NavigationRail
      AetherNavigationDrawer.kt # 模态导航抽屉 / DrawerItem
      AetherTabRow.kt        # 等宽标签 + 动画指示器 / compact 居中
      AetherSelectionBar.kt  # Miuix 选择栏
      AetherScaffold.kt
      AetherTextField.kt
      AetherSearchBar.kt     # SearchBar / clear / IME Search
      AetherDatePicker.kt    # 内联月历 / DatePickerDialog / 年份跳转
      AetherYearPicker.kt    # 年份网格
      AetherTimePicker.kt    # 步进式 TimePicker / TimePickerDialog
      AetherExpander.kt      # 展开面板：spring 高度 + 同步箭头
      AetherSkeleton.kt      # 骨架屏占位
      AetherStepper.kt       # 横向/纵向步骤指示
      AetherAdvanced.kt      # Banner / CommandBar / Pagination
      AetherDynamic.kt       # AnimatedCounter / LiveIndicator / Gauge / Marquee
      AetherSidebar.kt       # 常驻/可折叠侧边栏 + section/item/header
      AetherAvatar.kt        # 圆形头像（图片或首字母）
      AetherSwitch.kt        # Switch / SwitchRow
      AetherCheckbox.kt
      AetherRadioButton.kt
      AetherSlider.kt
      AetherSegmentedControl.kt
      AetherChip.kt
      AetherSettings.kt      # SettingsGroup / SettingRow / Divider
      AetherBadge.kt
      AetherDialog.kt        # Dialog / AlertDialog
      AetherBottomSheet.kt
      AetherDropdownMenu.kt  # DropdownMenu / MenuItem / Divider
      AetherTooltip.kt       # hover / long-press tooltip
      AetherExpander.kt      # 展开面板
      AetherSnackbar.kt      # SnackbarHostState / Host
      AetherInfoBar.kt
      AetherProgress.kt      # Linear / Circular
  src/test/java/com/aetherui/theme/
    AetherColorSchemeTest.kt  # 对比度 / 明暗 / 风格与对比度档位
sample/
  src/main/res/font/
    google_sans_regular.ttf
    google_sans_medium.ttf
    google_sans_semibold.ttf
  src/main/java/com/aetherui/sample/ui/SampleFonts.kt
  src/test/java/com/aetherui/sample/ui/
    StyleScreenshotTest.kt   # Robolectric 截图基线（x86_64/macOS）
    HostAwareRobolectricRunner.kt
  src/test/screenshots/      # 首次运行自动生成
  src/main/java/com/aetherui/sample/
    MainActivity.kt
    ui/AetherSampleApp.kt
    ui/ComponentsScreen.kt
    ui/SettingsScreen.kt
    ui/AboutScreen.kt
    ui/SampleCommon.kt
    ui/SampleUiState.kt
    ui/AetherSampleIcons.kt
```

---

## 4. 快速开始

### 4.1 作为本地模块

在 `settings.gradle.kts` 中：

```kotlin
include(":aether-ui")
```

在 App 模块中：

```kotlin
dependencies {
    implementation(project(":aether-ui"))
}
```

如果要把库发布到 Maven，自行应用 `maven-publish` 并配置 publication 即可；库的 group/version 已设为 `com.aetherui:aether-ui:0.15.0`。

### 4.2 最小页面

```kotlin
@Composable
fun App() {
    AetherTheme(
        darkTheme = isSystemInDarkTheme(),
        seedColor = AetherDefaultSeed,
    ) {
        val snackbar = remember { AetherSnackbarHostState() }
        val colors = AetherTheme.colors

        AetherScaffold(
            topBar = {
                AetherTopAppBar(
                    title = "AetherUI",
                    subtitle = "WinUI × Material 3 × Miuix",
                    largeTitle = true,
                    containerColor = colors.surface.copy(alpha = 0.96f),
                )
            },
            snackbarHost = { AetherSnackbarHost(snackbar) },
            floatingActionButton = {
                AetherFloatingActionButton(
                    onClick = { snackbar.show("已保存", "撤销", onAction = { /* undo */ }) },
                    contentDescription = "保存",
                ) {
                    AetherText("+", style = AetherTheme.typography.headlineSmall)
                }
            },
            containerColor = Color.Transparent, // 让 Mica 背景透出来
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = padding.calculateTopPadding(),
                    bottom = padding.calculateBottomPadding() + 24.dp,
                ),
            ) {
                item {
                    AetherSettingsGroup(title = "外观") {
                        AetherSwitchRow(
                            title = "通知",
                            supportingText = "新版本与组件更新",
                            checked = true,
                            onCheckedChange = { /* update */ },
                        )
                        AetherSettingsDivider()
                        AetherSettingRow(
                            title = "主题",
                            supportingText = "跟随系统",
                            showChevron = true,
                            onClick = { /* navigate */ },
                        )
                    }
                }
            }
        }
    }
}
```

完整可运行版本见 `sample/`。

### 4.3 自定义主题

```kotlin
// 1. 换种子色 + 对比度 + 配色风格
AetherTheme(
    seedColor = Color(0xFF00897B),
    contrastLevel = AetherContrastLevel.High,
    variant = AetherColorVariant.Vibrant,
) { /* ... */ }

// 2. 使用壁纸主色作为种子（读不到时返回 null，自行回退）
val wallpaper = AetherDynamicColors.rememberWallpaperSeed()
AetherTheme(seedColor = wallpaper ?: AetherDefaultSeed) { /* ... */ }

// 3. 覆盖单个角色
val base = AetherColorScheme.fromSeed(AetherDefaultSeed, dark = false)
AetherTheme(colors = base.copy(primary = Color(0xFF0F6CBD), onPrimary = Color.White)) { /* ... */ }

// 4. 覆盖排版 / 形状
AetherTheme(
    typography = AetherTypography.Default.copy(titleLarge = TextStyle(fontSize = 20.sp)),
    shapes = AetherShapes.Default.copy(card = SquircleShape(24.dp)),
) { /* ... */ }
```

颜色不是用 HSL 手算的：M3 角色由 MaterialKolor 的 `material-color-utilities`（HCT）按 `contrastLevel` 和 `variant` 生成，`on*` 对由 HCT 方案给出。`success` / `warning` / `info` 不属于 M3，从 HCT 调色板派生并把强调色调整到在容器上至少 4.5:1。对比度档位只暴露 Standard / Medium / High；Material 3 的 Reduced（-1）会明显拉低正文对比度，因此没有开放。单测覆盖 8 个种子 × 明暗，以及 7 种配色风格 × 3 档对比度 × 明暗。

`AetherTheme` 同时提供对象访问器：

```kotlin
AetherTheme.colors.primary
AetherTheme.typography.titleLarge
AetherTheme.shapes.card
AetherTheme.contentColor
```

`AetherSurface` 会向下提供 `LocalAetherContentColor`，因此 `AetherText` / `AetherIcon` 在卡片、按钮、InfoBar 里自动获得正确内容色；库不依赖 `androidx.compose.material` 或 `material3` 的 `LocalContentColor`。

---

## 5. 组件速查

| 类别 | API | 说明 |
| --- | --- | --- |
| 主题 | `AetherTheme` | 明暗、种子色、对比度、配色风格、颜色/排版/形状覆盖 |
| 主题 | `AetherColorScheme.fromSeed(seed, dark, contrastLevel, variant)` | 用 HCT 生成完整语义色阶 |
| 主题 | `AetherContrastLevel` / `AetherColorVariant` | 对比度档位 / 配色风格 |
| 主题 | `AetherDynamicColors.wallpaperSeed(context)` / `rememberWallpaperSeed()` | 读取壁纸主色作为种子；失败返回 null |
| 主题 | `AetherTypography` / `AetherShapes` / `AetherSpacing` / `AetherDimensions` / `AetherMotion` | 令牌；尺寸可通过 `AetherTheme(dimensions = ...)` 覆盖 |
| 基础 | `AetherSurface` | 背景、裁剪、状态层、焦点环、按压缩放、点击/选中语义 |
| 基础 | `AetherText` / `AetherIcon` / `AetherChevronRight` | 文本 / 图标 / 箭头 |
| 主题 | `AetherTheme(style = ...)` / `AetherStyle` | WinUI / Material3 / Miuix 形状与排版切换 |
| 基础 | `Modifier.aetherMicaBackground()` | Mica 式渐变光晕背景 |
| 基础 | `Modifier.aetherAcrylic(shape, tint, alpha)` | 半透明渐变表面 + 顶部高光边框 |
| 基础 | `Modifier.aetherLiquidGlass(shape, tint, intensity, animated)` | 液态玻璃：动态高光 + 边缘折射 + 透镜阴影 |
| 卡片 | `AetherLiquidGlassCard` | 透明液态玻璃内容卡；可点击、可关闭动画 |
| 卡片 | `AetherLiquidGlassPanel(backdrop, lensShape, refractionHeight, refractionAmount, ...)` | 真实背景采样透镜：边缘折射、轻微放大、可选色散 |
| 基础 | `AetherHorizontalDivider` / `AetherVerticalDivider` | 分隔线 |
| 按钮 | `AetherButton(text, onClick, variant, size, ...)` | Primary / Tonal / Outline / Text / Destructive |
| 按钮 | `AetherIconButton` / `AetherFloatingActionButton` / `AetherExtendedFloatingActionButton` | 图标按钮 / FAB / 扩展 FAB |
| 卡片 | `AetherCard` / `AetherAcrylicCard` / `AetherLiquidGlassCard` | 标准卡 / 半透明 Acrylic 卡 / 液态玻璃卡 |
| 顶栏 | `AetherTopAppBar` | 紧凑或大标题；`compact` 浮动圆角卡；`surfaceModifier` 可挂 Haze |
| 导航 | `AetherNavigationBar` + `AetherNavigationBarItem` | 底部导航；item 为 `RowScope` 扩展，自带权重；`compact` 浮动居中 |
| 导航 | `AetherNavigationRail` + `AetherNavigationRailItem` | 宽屏导航轨；选中项带强调条 |
| 内容 | `AetherAvatar` | 圆形头像；图片裁切或首字母 |
| 内容 | `AetherSkeleton` | 加载占位；shimmer 或静态 |
| 内容 | `AetherStepper` | 步骤指示；横向/纵向、可点击、自定义状态语义 |
| 高级 | `AetherBanner` / `AetherCommandBar` / `AetherPagination` | 页级提示、批量操作条、分页 |
| 动态 | `AetherAnimatedCounter` / `AetherLiveIndicator` / `AetherGauge` / `AetherMarquee` | 数值缓动、实时状态点、环形仪表、跑马灯 |
| 导航 | `AetherNavigationDrawer` + `AetherNavigationDrawerItem` | 模态抽屉；`floating` 浮动面板；scrim、滑入/滑出、48dp 行 |
| 导航 | `AetherSidebar` / `AetherSidebarHeader` / `AetherSidebarSection` / `AetherSidebarItem` | 常驻侧边栏；宽 264dp、折叠 76dp、宽度 spring 动画；item 44dp |
| 内容 | `AetherAvatar` | 圆形头像；图片裁切或首字母；40dp 默认 |
| 导航 | `AetherTabRow` | 等宽标签、动画 2dp 指示器、Role.Tab 语义；`compact` 固定 96dp 居中 |
| 容器 | `AetherScaffold` | 顶栏/底栏/SNACKBAR/FAB 布局与内容 padding |
| 输入 | `AetherSearchBar` | 52dp 全圆角；搜索/清空图标、IME Search、前后插槽、聚焦边框 |
| 输入 | `AetherTextField` | 标签、占位、前后图标、辅助/错误文案、聚焦边框 |
| 日期 | `AetherDatePicker` / `AetherDatePickerDialog` | 月历网格、月份导航、点击月份打开年份网格、最小/最大日期、今天按钮 |
| 日期 | `AetherYearPickerDialog` | 12 年/页、上一页/下一页、选择后关闭 |
| 时间 | `AetherTimePicker` / `AetherTimePickerDialog` | 24/12 小时、步进器、AM/PM 选择栏、分钟步长 |
| 选择 | `AetherSwitch` / `AetherSwitchRow` | 独立开关 / 整行可点的开关行 |
| 选择 | `AetherCheckbox` / `AetherCheckboxRow` | 独立复选框 / 整行可点的复选行（48dp 触控区域） |
| 选择 | `AetherRadioButton` / `AetherRadioRow` | 独立单选框 / 整行可点的单选行（48dp 触控区域） |
| 选择 | `AetherSlider` | 自定义轨道、滑块、刻度与语义 |
| 选择 | `AetherSegmentedControl` / `AetherSelectionBar` / `AetherChip` | 胶囊分段 / Miuix 选择栏 / 过滤 Chip |
| 设置 | `AetherSettingsGroup` / `AetherSettingRow` / `AetherSettingsDivider` | Miuix 风格分组设置 |
| 反馈 | `AetherDialog` / `AetherAlertDialog` | 通用对话框 / 确认对话框 |
| 反馈 | `AetherBottomSheet` | 带进入动画的底部抽屉 |
| 浮层 | `AetherDropdownMenu` / `AetherDropdownMenuItem` / `AetherDropdownMenuDivider` | 锚定菜单；自动翻转/夹取位置；破坏性项 |
| 浮层 | `AetherTooltip` | hover / 长按触发；自动上翻/夹取；2.4 秒自动消失 |
| 浮层 | `AetherExpander` | WinUI 风格展开面板，chevron 旋转 + 高度动画 |
| 反馈 | `AetherSnackbarHostState` / `AetherSnackbarHost` | 非挂起 `show()`，4 秒自动消失；左右滑动关闭 |
| 反馈 | `AetherInfoBar` | Info / Success / Warning / Error |
| 反馈 | `AetherLinearProgressIndicator` / `AetherCircularProgressIndicator` | 确定 / 不确定进度 |
| 杂项 | `AetherBadge` | 数字角标或 8dp 圆点 |

---

## 6. 尺寸令牌

`AetherDimensions` 把原先写死在组件里的主要尺寸收进主题：

- 顶栏：`topAppBarHeight`、`largeTopAppBarHeaderHeight`
- 导航：`navigationBarHeight`、`navigationRailWidth`、`sidebarWidth`、`sidebarCollapsedWidth`、`sidebarItemHeight`、指示胶囊宽高、上下 padding、图标/文字间距、`navigationBarBottomGap`
- 按钮：`buttonHeightSmall/Medium/Large`
- 输入/列表：`textFieldMinHeight`、`listRowMinHeight`
- 开关：`switchWidth/Height/Thumb`
- FAB：`fabSize`、`extendedFabHeight`、`extendedFabIconSize`

覆盖方式：

```kotlin
AetherTheme(
    dimensions = AetherDimensions.Default.copy(
        navigationBarHeight = 84.dp,
        navigationBarIndicatorHeight = 36.dp,
        buttonHeightLarge = 52.dp,
    ),
) {
    App()
}
```

`AetherNavigationBar(height = ...)` 仍可按实例覆盖单个底栏；`AetherSizes` 保留为 deprecated 兼容门面。

---

## 7. 行为约定

### 颜色与对比度

- M3 角色来自 `MaterialDynamicColors` + 对应 `DynamicScheme`；额外严重性角色来自 HCT 调色板。
- Standard / Medium / High 下，`on*` 对、正文、`primary` 在 surface 上、以及 success / warning / info 在各自容器上都至少 4.5:1；单测覆盖 7 种风格 × 3 档 × 明暗。
- `AetherDynamicColors.wallpaperSeed` 在 Android 8.1+ 读取系统壁纸颜色；先读系统壁纸，再回退锁屏壁纸；任何异常返回 null。`rememberWallpaperSeed(observeChanges = true)` 会注册 `OnColorsChangedListener` 并在壁纸变化时更新种子，但不读取系统 Material You 调色板缓存。
- `AetherContrastLevel` 不提供 Reduced：Material 3 的 -1 档会把部分正文对拉低到 2.5:1 左右，不符合本库的无障碍目标。

### AetherSurface

- 默认形状 `AetherTheme.shapes.large`（16dp）；组件会传入自己的形状。
- `tonalElevation`：每 1dp 叠加约 2% 的 `primary` 色调，上限 20%。
- `onClick != null` 时：
  - 收集 press / hover / focus 状态，叠加 10% / 6% / 8% 状态层；
  - 焦点时绘制 2dp 内容色焦点环；
  - 按压缩放由 `pressScale` 控制，默认 1（不缩放），按钮传 0.97。
- `selected != null` 时使用 `selectable` 语义而不是 `clickable`，用于导航、分段控件、Chip。
- `enabled = false` 时内容色乘 0.38；容器色由调用方决定（按钮会切到 `onSurface` 12%）。

### AetherScaffold

- 顶栏、底栏、FAB、Snackbar 都是覆盖层，内容以全屏约束测量，拿到 `PaddingValues(top, bottom)`。
- 内置 `AetherTopAppBar`、`AetherNavigationBar`、`AetherNavigationRail` 自己处理系统栏 inset 和背景。
- 如果省略顶栏/底栏，Scaffold 会把对应系统栏 inset 加进内容 padding。
- 内容滚动容器应把 `padding.calculateTopPadding()` / `padding.calculateBottomPadding()` 作为 `contentPadding`；否则内容会被栏遮住。
- Snackbar 在底栏之上；存在 FAB 时再抬高一个 FAB 高度。

### 弹层

- `AetherDialog` / `AetherAlertDialog`：点击遮罩或返回键关闭；卡片本身消费点击，不会误触遮罩。
- `AetherAlertDialog` 的 `onConfirm` 不会自动关闭；调用方在回调里设置状态，方便做校验或异步操作。
- Destructive 按钮使用 `errorContainer` / `onErrorContainer` 的柔和红，而不是高饱和 `error` 实心红。
- InfoBar 的 Success / Info 色相降低 chroma（success 20/24，info 18/24），避免亮绿/亮蓝在卡片里过跳。
- `AetherBottomSheet`：进入/退场都有动画；`show` 变 false 时先播放 slideOut + fadeOut，再移除 Dialog；向下拖动顶部把手超过 96dp 即可关闭，未过阈值会弹回；内容区是可滚动 Column，不要嵌套 LazyColumn。
- `AetherDropdownMenu` 与锚点放在同一个 `Box` 中；弹层会自动夹取到窗口内，空间不足时翻到锚点上方，并以 fade + scale 出现。菜单项不会自动关闭，调用方在 `onClick` 里把 `expanded` 设为 false。
- `AetherExpander` 只有 header 是点击目标；`stateDescription` 由调用方提供本地化文案；展开使用 180/220 的低刚度 spring + 短淡入，箭头也改用 spring，避免 tween 的急停感。
- `AetherTooltip` 的锚点应当是非交互内容（信息图标、提示标签）：长按检测会消费手势；如果锚点必须可点击，请把 Tooltip 放在单独的信息图标上。鼠标悬停时显示，触摸长按 2.4 秒后自动隐藏；弹层会被限制在窗口内。
- `AetherDatePickerDialog` 只在确认时回调；取消/返回/scrim 不选中。日期用 `java.util.Calendar` 计算，minSdk 24 不需要 desugaring。点击月份标题打开 `AetherYearPickerDialog`，选择年份后回到同一月份；月历区域支持左右滑动切月。
- `AetherTimePickerDialog` 只在确认时回调；`AetherTimePicker` 是上下滚动并吸附的轮盘，不是表盘，点击某一项可直接跳转；`minuteStep` 会在 1..30 之间夹取；12 小时模式会把显示值转换为 `AetherTime` 的 24 小时存储。
- `AetherNavigationDrawer` 需要宿主用 `open` 控制；抽屉滑出动画期间 Dialog 保持组合，内容区可用 `Spacer(weight(1f))` 把页脚压到底部。`floating = true` 会留出系统栏与 12dp 边距并使用全圆角；示例启用浮动版。
- `AetherShapes.drawer` 控制贴边抽屉的末端圆角；WinUI 4dp、M3 16dp、Miuix 28dp。
- `AetherTabRow(compact = true)` 每项固定 96dp（窄屏自动收缩）并居中；`AetherNavigationBar(compact = true)` 变成浮动胶囊，忽略 `showTopDivider`；`AetherTopAppBar(compact = true)` 变成浮动 28dp 圆角卡，`showBottomDivider` 被忽略，Haze 通过 `surfaceModifier` 挂到卡片上。
- `AetherSnackbarHostState.show()` 是非挂起函数；重复调用会重置 4 秒计时器。Snackbar 支持左右滑动关闭，滑动距离超过 120dp 时消失，否则弹回。

### 输入与选择

- `AetherTextField` 使用 `BasicTextField`；`singleLine = false` 时最小 3 行；常态边框使用 `outlineVariant` 55%，避免浅色主题下描边发黑。
- `AetherSearchBar` 是受控组件；IME Search 回调携带当前文本；清空按钮在值非空时淡入，点击后归还焦点。`leadingIcon` 默认内置搜索字形，传空 lambda 可隐藏；自定义尾部内容时可用 `showClearButton` 决定是否保留清空按钮。
- `AetherSwitchRow`、`AetherCheckboxRow` 整行可点，视觉开关/复选框不单独接收点击或无障碍焦点，避免嵌套点击目标；行本身有 `toggleableState` 语义。
- `AetherRadioRow` 整行使用 `selectable` + `Role.RadioButton` 语义；视觉单选框只负责绘制。
- `AetherSlider` 的 `steps` 表示端点之间的离散档位数；`steps = 0` 为连续。支持拖动和点按轨道。
- 图标没有默认内容描述：`AetherIcon` 的 `contentDescription` 由调用方提供；`AetherIconButton` / FAB 通过参数提供按钮级描述。

### 动效

- 颜色/状态：`AetherSurface`、`AetherTextField`、导航项、Chip、分段控件统一走 260ms 标准曲线；按压/悬停/焦点状态层也走同一条曲线，不再有 120ms 的突跳。
- 主要风格同时替换 `AetherShapes`、`AetherTypography` 与少量表面决策（卡片边框/tonal 高度、WinUI 图标按钮、导航底栏、Tab 指示器、DatePicker 日期格）。WinUI 下大标题顶栏会退化为紧凑 56dp，Chip/SearchBar/SegmentedControl 也统一变成 4dp 直角；M3 使用无边框 tonal 卡片；Miuix 保留大标题、squircle 与 Acrylic。
- 库的默认排版仍使用 Android sans；示例通过 `AetherTypography.withFontFamily` 切换到 Google Sans。需要精确字体时由调用方传入自定义 `AetherTypography`。
- 深色主题的 Destructive 在 `errorContainer` 基础上混入 18% `surface`，避免亮红；标本页的 FAB 在列表滚动后淡出，回到顶部再出现。
- 开关关闭态：轨道 `surfaceContainerHighest` + `outlineVariant` 描边，滑块 `surface` + `outlineVariant` 描边；避免浅色主题下“深灰滑块 + 浅灰轨道”的脏灰观感。
- 空间变化：Tab 指示器、分段控件选中胶囊、开关滑块、按压缩放、顶部标题切换使用 `spring(0.9, 260)` 或更柔和的 `spring(0.95, 200)`。
- 弹层：Dialog 以 fade + 0.94→1 缩放进入；BottomSheet 进入/退场都保留 Dialog 直到动画结束；DropdownMenu 以 fade + 0.96→1 从锚点展开。
- Expander：展开 420ms、收起 320ms，chevron 旋转 360ms；比普通颜色过渡更慢，避免“啪”地弹开。
- 页面：示例 App 的 Tab 内容使用方向感知的 slideIn/slideOut + fade（320ms/240ms），顶栏标题使用 Crossfade，切页不再硬切。

---

## 8. Mica 与 Acrylic 的实现边界

`Modifier.aetherMicaBackground()` 做的是：

1. 用 `background` 色铺底；
2. 叠加一条从 `background` 到 `surfaceContainerLow` 的纵向渐变；
3. 在左上、右上、左下叠加三团低透明度径向光晕（primary / tertiary / secondary）；
4. 顶部加一条很淡的白色高光。

`Modifier.aetherAcrylic()` 做的是：

1. 按形状裁剪；
2. 用 `tint` 的两段半透明纵向渐变填充；
3. 加 1dp 顶部更亮、底部更暗的描边。

`aetherMicaBackground` 本身仍然是渐变 + 径向光晕，不负责真正的背景模糊。

示例 App 的顶栏另外接入了 [Haze](https://github.com/chrisbanes/haze)：

- 顶栏是浮动 28dp 圆角卡（左右 12dp），不再铺满宽度；
- 模糊层通过 `Modifier.clip(shape)` 裁到圆角内；
- 开启时使用 18dp 模糊半径 + 86% `surface` 色调，降低高饱和色块透出的强度；
- **默认关闭**：顶栏使用不透明 `surface` 实体卡，避免滚动文字从标题后面透出形成“重影”；
- 外观设置里可打开“顶栏模糊”；Android 12+ 使用 `RenderEffect`，低版本退化为 `fallbackTint`；
- 内容通过 `LazyColumn` 的 `contentPadding` 滚到顶栏下面；底栏是 compact 浮动胶囊，不使用 Haze。
- 宽屏时内容左侧使用常驻 `AetherSidebar`；顶栏菜单按钮切换折叠。窄屏仍使用 `AetherNavigationDrawer`。
- 「实时调参」直接修改 `SampleUiState.dimensions`、玻璃参数与素材包；`AetherTheme` 重新下发，无需重启 Activity。
- 素材包提供 Material 与符号两套解析；导航、FAB、顶栏、按钮都走同一个 `SampleAssetIcon`。
- 按钮的 `leadingIcon` / `trailingIcon` / `AetherIconButton` 的 `content` 都是 Composable 槽位，可以放任意 `ImageVector`、`painterResource` 或 `Image`；库不内置图标/贴图包。

当前边界：Haze 是示例 App 的依赖，不是 `:aether-ui` 库的强制依赖；`AetherAcrylicCard` 仍只做半透明渐变，没有模糊卡片背后的内容。把 Haze 扩展到卡片/FAB 时需要额外的 `hazeSource`/`hazeEffect` 分层，避免卡片自我采样。

---

## 9. 无障碍与交互

已处理：

- 按钮 `Role.Button`；导航项 / 分段控件 `Role.Tab` + `selected`；Chip `Role.Checkbox`；开关 `Role.Switch`；复选框 `Role.Checkbox`；单选框 `Role.RadioButton`。
- 独立复选框、单选框 48dp 触控区域；行式复选框/单选框/开关整行最小高度 56dp；开关视觉 52×32dp。
- 焦点环（2dp 内容色）和按压/悬停状态层，对键盘/鼠标/D-pad 可见。
- 滑块提供 `ProgressBarRangeInfo` 与 `setProgress` 语义。
- 图标按钮和 FAB 要求显式 `contentDescription`。

需要调用方补的：

- `AetherIcon` 的 `contentDescription`（装饰性图标传 `null`）。
- 对话框标题/正文的语义由传入文案承担；没有额外的标题语义节点。
- 表单错误通过 `errorText` 可见文案给出，但未自动关联 `error` 语义；如需严格无障碍，可在调用方加 `semantics { error(errorText) }`。

---

## 10. 示例 App

`sample/` 是一个“标本台”：

- 三页：标本、校准、说明；
- 默认种子色为铜绿 `#2F6F68`，背景叠加细网格；首屏是深色光学台与真实液态玻璃透镜；
- 每个分组是一张“标本页”：等宽代号（`ACTION` / `INPUT` / `NAV` 等）+ 等宽尺寸读数 + 平面细描边表面，不再重复使用 Acrylic 卡片；
- “三种方言”分组并排展示 WinUI / M3 / Miuix 同一按钮的形状差异；
- 窄屏底部导航 / 宽屏（≥720dp）可折叠常驻侧边栏 / 超宽屏（≥1100dp）右侧测量栏；
- 明暗模式（跟随系统 / 浅色 / 深色）、5 个种子色、3 档对比度、4 种配色风格；
- 动态取色开关（壁纸主色种子；设备读不到时禁用并说明原因）；
- 标本页：深色光学台 + 液态玻璃透镜、三种方言形状对照，以及 SearchBar、TextField、开关、复选框、滑块、分段控件、Chip、TabRow、DropdownMenu、Tooltip、Expander、Stepper、Skeleton、Banner、CommandBar、Pagination、InfoBar、进度条、对话框、底部抽屉、Snackbar、DatePicker/TimePicker 入口；
- 校准页：「实时调参」可动态调底栏高度/底部间距、导航指示器、按钮高度、玻璃折射高度/折射量、深度、色散、Google Sans，以及素材包/按钮图标。
- 校准页：主要风格、明暗、种子色、壁纸动态色、对比度、配色风格、组件偏好，以及当前令牌读数。
- 顶栏切换明暗；FAB 新增示例项并可 Snackbar 撤销；
- 设置页使用 `AetherSettingsGroup`，包含主题、种子色、动态取色、对比度、配色风格；关于页说明设计来源与限制；
- 所有示例数据状态集中在 `SampleUiState`。

构建产物：

- `sample/build/outputs/apk/debug/sample-debug.apk`
- `aether-ui/build/outputs/aar/aether-ui-debug.aar`

---

## 11. 构建与验证

环境要求：

- JDK 17+
- Android SDK Platform 37.2
- Build-Tools 37.0.0
- Gradle Wrapper 9.9.4（已随仓库提供）

命令：

```bash
./gradlew :aether-ui:assembleDebug :sample:assembleDebug
./gradlew :aether-ui:testDebugUnitTest
./gradlew :aether-ui:lintDebug :sample:lintDebug
```

本仓库实际验证结果：

| 项 | 版本 / 结果 |
| --- | --- |
| 库版本 | 0.15.0 |
| Gradle | 9.9.4 |
| Android Gradle Plugin | 9.5.3（内置 Kotlin） |
| Kotlin | 2.5.0 |
| Compose BOM | 2026.12.00（ui / foundation / animation 1.13.1） |
| 颜色 | `com.materialkolor:material-color-utilities:2.1.1`（HCT） |
| 液态玻璃 | `io.github.kyant0:backdrop:2.0.2`（库依赖；真实 AGSL 透镜） |
| 底栏 | `AetherDimensions.navigationBarHeight = 76dp`、`navigationBarBottomGap = 12dp`（可通过主题覆盖） |
| 字体 | 示例 Google Sans（400/500/600），库通过 `withFontFamily` 注入 |
| 实时调参 | 校准页可动态调尺寸/玻璃/字体/素材包/按钮图标；状态仅保存在示例进程内 |
| 模糊 | `dev.chrisbanes.haze:haze:1.5.3`（示例 App；固定版本） |
| compileSdk / targetSdk | 37.2 / 37 |
| minSdk | 24 |
| `:aether-ui:assembleDebug` | 通过 |
| `:sample:assembleDebug` | 通过，生成 13.0 MB debug APK |
| `:aether-ui:testDebugUnitTest` | 通过（19 个测试：对比度、明暗表面、7 风格 × 3 档 × 明暗、日期校验/排序/格式化、时间校验/格式化、风格形状/排版预设、compact Tab 布局数学、尺寸令牌、Stepper 数据、动态数值格式化） |
| `:sample:testDebugUnitTest` | 通过；x86_64/macOS 上运行 4 个 Robolectric 截图测试，Linux aarch64 自动跳过（native graphics 不支持） |
| `:aether-ui:lintDebug` | 0 errors（仅剩 wrapper 版本提示） |
| `:sample:lintDebug` | 0 errors（依赖版本提示） |

注：Haze 固定为 1.5.3；示例只为顶栏接入模糊，液态玻璃改用 Backdrop 的真实透镜，不再用 Haze 模拟。

说明：`local.properties` 未纳入版本控制；在 Android Studio 中打开会自动生成。命令行构建时确保 `ANDROID_HOME` / `ANDROID_SDK_ROOT` 指向包含 Platform 37.2 与 Build-Tools 37.0.0 的 SDK。

---

## 12. 液态玻璃

`aetherLiquidGlass` 是自包含的透明高光表面，适合不需要真实背景采样的卡片：

- 极低不透明度的 `tint` 基底；
- 一条沿表面缓慢移动的白色高光；
- 底部透镜阴影和明亮边缘；
- `intensity` 控制强度，`tint` 的 alpha 参与透明度计算。

`AetherLiquidGlassCard` 是直接使用该效果的卡片。

`AetherLiquidGlassPanel` 是真实透镜版本，基于 [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) 的 `io.github.kyant0:backdrop:2.0.2`：

- 调用方提供 `backdrop`，Panel 用 `layerBackdrop` 把它录进 GraphicsLayer；
- 玻璃表面用 `drawBackdrop` + `lens(...)` 采样该层；
- `refractionHeight` / `refractionAmount` 控制边缘折射和放大；
- `depthEffect` 与 `chromaticAberration` 可选；
- 玻璃本身不覆盖磨砂白，背景保持可见；
- 在 API < 33 或没有 runtime shader 时退化为未处理的 backdrop。

`lensShape` 必须是 Backdrop 支持的圆角形状（`RoundedCornerShape` 或 corner-based shape）；外层面板仍使用 `shape`。示例用网格、色块和 `AETHER` 水印展示边缘折射。

> 这个版本已升级到 AGP 9.5.3 / Kotlin 2.5 / Compose 1.13 / compileSdk 37.2，因此可以直接依赖 Backdrop 2.0.2。

---

## 13. 视觉回归测试

`sample/src/test/java/com/aetherui/sample/ui/StyleScreenshotTest.kt` 覆盖：

- WinUI / M3 / Miuix 浅色组件页各一张；
- Miuix 深色组件页一张；
- 固定 `411dp × 891dp @ xxhdpi`，Robolectric `GraphicsMode.NATIVE` + Compose `captureToImage()`。

行为：

- 基线存放在 `sample/src/test/screenshots/`；缺失时自动写入并打印路径，下一次运行开始比较。
- 比较采用逐通道容差 8、差异像素比例上限 0.4%。
- 首次在支持的主机上运行会“记录基线”；提交基线后，后续变更会失败并指出差异比例。
- `settings.gradle.kts` 不再强制使用镜像仓库；本机环境通过预置 `~/.m2` 的 `android-all-instrumented` 与 test JVM 的 `user.home`/`java.io.tmpdir` 适配 Termux。
- Robolectric native graphics 不支持 **Linux aarch64**，`HostAwareRobolectricRunner` 会在该主机上让截图套件没有子测试，避免环境初始化失败；截图回归放到 x86_64 CI 或 macOS 上跑。

命令：

```bash
./gradlew :aether-ui:testDebugUnitTest :sample:testDebugUnitTest
```

### CI

`.github/workflows/ci.yml` 在 `ubuntu-latest`（x86_64）上跑两个 job：

- `build`：`:aether-ui:testDebugUnitTest`、`:aether-ui:lintDebug`、`:sample:lintDebug`，然后产出 APK/AAR 并上传为 `aetherui-apk-aar`。
- `screenshots`：只跑 `StyleScreenshotTest`。有基线时逐像素校验；没有基线时自动记录并上传 `screenshot-baselines`。

首次启用截图校验的流程：

1. 触发一次 CI（push 或手动 `workflow_dispatch`）；
2. 下载 `screenshot-baselines` 产物；
3. 把 4 张 PNG 提交到 `sample/src/test/screenshots/`；
4. 下一次 CI 开始比对，视觉回归会以像素差异比例失败。

`gradlew` 已在索引中标记为可执行（`100755`），CI 可直接 `./gradlew`。本机 Termux 仍可用 `sh gradlew`。

CI 不使用 `android-actions/setup-android`（它的默认安装会尝试已下架的 `tools` 包并失败）；改为直接使用 runner 预装的 `/usr/local/lib/android/sdk`，用 `sdkmanager --channel=3` 安装 `platforms;android-37.2` / `build-tools;37.0.0`，并在 `gradle.properties` 里设置 `android.sdk.channel=3`，让 AGP 也能按 canary 渠道补齐预览版 SDK。

---

## 14. 已知限制与下一步

**当前限制：**

- Haze 模糊目前只覆盖示例的顶栏；底栏改成 compact 浮动表面后不再模糊。AcrylicCard/FAB 仍未模糊，低版本只有 tint 降级。
- 动态取色读取壁纸主色作为种子，并在 `observeChanges = true` 时监听壁纸颜色变化；仍不使用系统 Material You 调色板缓存。部分 OEM 可能返回 null。
- 没有 RTL 专门适配（Compose 的 RTL 基础设施可用，但部分手绘图形未镜像）。
- Scaffold 只处理顶部/底部系统栏 inset；横屏刘海、侧边导航栏等水平 inset 需要调用方自行处理。
- 没有滚动结束触感；FAB 只在标本页做了滚动收起。
- DatePicker 已支持年份跳转和左右滑动切月，但还没有日期范围选择；TimePicker 是滚动轮盘，没有表盘手势。
- 主要风格不改变颜色角色；且未打包 Segoe UI / MiSans，字体观感仍受系统 sans 影响。
- 没有内置图标包。
- JVM 契约测试覆盖颜色、日期、时间、风格与 compact Tab；截图测试位于 `sample/src/test`，但 Linux aarch64 上会跳过 Robolectric native graphics。
- 示例 App 状态使用 `remember`，依赖 Activity 的 `configChanges` 处理旋转；进程被杀后不保留。

**建议的下一步：**

1. 把 Haze 模糊扩展到 AcrylicCard/FAB，并提供性能开关与低版本降级策略。
2. 补日期范围选择、表盘式 TimePicker 与搜索建议。
3. 给 FAB/Snackbar 加可选的 Haze 模糊，并补滚动结束触感。
4. 接入系统 Material You 调色板缓存，避免每次都从壁纸颜色重新生成种子。
5. 在 x86_64 CI 上生成并提交 Robolectric 截图基线。
6. 增加 `aether-ui` 的 Maven publication 与 API 文档。

---

## 15. 许可

- AetherUI 库代码：Apache License 2.0，见 [LICENSE](LICENSE)。
- 示例 App 中的图标路径来自 Material Icons，Apache License 2.0。
- HCT 色阶由 [MaterialKolor](https://github.com/jordond/materialkolor) 的 `material-color-utilities` 生成，MIT License。
- 示例中的 Google Sans 字体由 Google 以 SIL Open Font License 1.1 发布，见 [FONT-LICENSE.md](FONT-LICENSE.md)。
- 液态玻璃的 Backdrop 层采样与 AGSL 透镜由 [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) 提供，Apache License 2.0。
- 栏位背景模糊由 [Haze](https://github.com/chrisbanes/haze) 提供，Apache License 2.0。
