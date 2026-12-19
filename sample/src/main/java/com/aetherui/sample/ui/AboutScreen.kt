package com.aetherui.sample.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aetherui.components.AetherAcrylicCard
import com.aetherui.foundation.AetherIcon
import com.aetherui.components.AetherInfoBar
import com.aetherui.components.AetherInfoBarSeverity
import com.aetherui.foundation.AetherText
import com.aetherui.theme.AetherTheme

private val ComponentGroups = listOf(
    "主题：AetherTheme · 主要风格（WinUI/M3/Miuix）· 种子色阶 · 排版 · 形状 · 动效令牌",
    "表面：AetherSurface · Mica 背景 · Acrylic 卡片 · Squircle",
    "按钮：AetherButton · IconButton · FAB · Extended FAB",
    "导航：TopAppBar · NavigationBar · NavigationRail · NavigationDrawer · TabRow · Scaffold",
    "输入：SearchBar · TextField · SelectionBar · SegmentedControl · Switch/Checkbox/Radio 行 · Slider · Chip",
    "列表：SettingsGroup · SettingRow · Divider · Badge",
    "日期与时间：DatePicker · DatePickerDialog · TimePicker · TimePickerDialog",
    "浮层与反馈：Dialog · AlertDialog · BottomSheet · DropdownMenu · Tooltip · Expander · Snackbar · InfoBar · Linear/Circular Progress",
)

@Composable
fun AboutScreen(
    topPadding: Dp,
    bottomPadding: Dp,
) {
    val colors = AetherTheme.colors
    val typography = AetherTheme.typography
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            top = topPadding + 12.dp,
            bottom = bottomPadding + 24.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "hero") {
            AetherAcrylicCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                contentPadding = PaddingValues(20.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(AetherTheme.shapes.card)
                            .background(colors.primary),
                        contentAlignment = Alignment.Center,
                    ) {
                        AetherIcon(
                            imageVector = SampleIcons.Layers,
                            contentDescription = null,
                            tint = colors.onPrimary,
                            size = 26.dp,
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        AetherText(text = "AetherUI", style = typography.headlineSmall)
                        AetherText(
                            text = "0.6.0 · Android · Jetpack Compose",
                            style = typography.labelLarge,
                            color = colors.primary,
                        )
                    }
                }
                Spacer(Modifier.size(16.dp))
                AetherText(
                    text = "把 WinUI 的层次、Material 3 的色阶与 Miuix 的柔和表面放进同一套令牌里。组件只读取语义角色，不绑定任何一套设计体系。",
                    style = typography.bodyMedium,
                    color = colors.onSurfaceVariant,
                )
            }
        }
        item(key = "sources") {
            SampleSection(
                title = "设计来源",
                subtitle = "三种体系各取所长",
            ) {
                SampleBullet(
                    term = "WinUI / Fluent",
                    text = "强调色条、InfoBar、焦点环、紧凑顶栏、导航栏选中标记、Mica 式层次背景与 Haze 栏位模糊。",
                )
                SampleBullet(
                    term = "Material 3",
                    text = "HCT 种子色色阶、对比度档位与配色风格、语义颜色角色、状态层、FAB、导航栏/导航轨、分段控件与形状阶梯。",
                )
                SampleBullet(
                    term = "Miuix / HyperOS",
                    text = "Superellipse（squircle）圆角、12dp 卡片外边距 + 16dp 内边距的设置分组、28dp 分组标题缩进、大标题页头、半透明卡片。",
                )
            }
        }
        item(key = "components") {
            SampleSection(
                title = "组件清单",
                subtitle = "aether-ui 0.6.0",
            ) {
                ComponentGroups.forEachIndexed { index, line ->
                    AetherText(
                        text = line,
                        style = typography.bodySmall,
                        color = colors.onSurface,
                        modifier = Modifier.padding(vertical = 4.dp),
                    )
                }
            }
        }
        item(key = "limits") {
            SampleSection(
                title = "已知限制",
                subtitle = "当前版本的边界",
            ) {
                AetherInfoBar(
                    title = "不是完整的 Fluent / M3 实现",
                    message = "这是可用的最小体系，不是逐像素复刻。",
                    severity = AetherInfoBarSeverity.Info,
                    icon = { AetherIcon(SampleIcons.Info, contentDescription = null, size = 20.dp) },
                )
                Spacer(Modifier.size(10.dp))
                SampleBullet(
                    term = "Mica / Acrylic",
                    text = "Mica 渐变 + 可选 Haze 顶栏模糊（默认关闭，避免文字透出）；Acrylic 卡片仍是半透明渐变，不采样壁纸。",
                )
                SampleBullet(
                    term = "动态取色",
                    text = "动态取色读取壁纸主色作为种子并监听壁纸颜色变化，但不使用系统缓存的 Material You 调色板；部分 OEM 可能返回 null。",
                )
                SampleBullet(
                    term = "交互范围",
                    text = "底部抽屉支持拖动把手关闭，Snackbar 支持左右滑动关闭；暂无 TimePicker、年份快速跳转与图标库。",
                )
                SampleBullet(
                    term = "平台",
                    text = "Android 单平台，minSdk 24；未提供 iOS/Desktop 目标。",
                )
            }
        }
        item(key = "license") {
            AetherText(
                text = "示例图标路径来自 Material Icons（Apache 2.0）；HCT 色阶由 MaterialKolor material-color-utilities（MIT）生成；栏位模糊由 Haze（Apache 2.0）提供。AetherUI 库代码按 Apache 2.0 发布。",
                style = typography.bodySmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 4.dp),
            )
        }
    }
}
