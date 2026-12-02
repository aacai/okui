package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** 标签栏视觉变体：Plain 为下划线指示，Contoured 为轮廓胶囊。 */
enum class TabRowStyle {
    Plain,
    Contoured,
}

@Composable
fun TabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: TabRowStyle = TabRowStyle.Plain,
    colors: TabRowColors = TabRowDefaults.colors(),
) {
    val impl = LocalTabRowImpl.current
    if (impl != null) {
        impl(TabRowParams(tabs, selectedIndex, onSelect, modifier, enabled, style, colors))
        return
    }
    val styles = AppleWidgetsTheme.componentStyles
    Column(modifier = modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth()) {
            tabs.forEachIndexed { index, title ->
                val selected = index == selectedIndex
                val contour = if (style == TabRowStyle.Contoured && selected) {
                    Modifier
                        .padding(horizontal = 4.dp, vertical = 4.dp)
                        .clip(styles.tabContourShape)
                        .background(colors.indicatorColor.copy(alpha = 0.14f))
                } else {
                    Modifier
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .then(contour)
                        .clickable(enabled = enabled) { onSelect(index) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = title,
                        style = AppleWidgetsTheme.textStyles.body,
                        color = if (selected) colors.selectedContentColor else colors.unselectedContentColor,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
        if (style == TabRowStyle.Plain) {
            Box(Modifier.fillMaxWidth().height(styles.dividerThickness).background(colors.dividerColor))
            Row(Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(styles.indicatorHeight)
                            .background(
                                if (index == selectedIndex) {
                                    colors.indicatorColor
                                } else {
                                    colors.indicatorColor.copy(alpha = 0f)
                                },
                            ),
                    )
                }
            }
        }
    }
}

object TabRowDefaults {
    @Composable
    fun colors(
        selectedContentColor: Color = AppleWidgetsTheme.colorScheme.label,
        unselectedContentColor: Color = AppleWidgetsTheme.colorScheme.secondaryLabel,
        indicatorColor: Color = AppleWidgetsTheme.colorScheme.accent,
        dividerColor: Color = AppleWidgetsTheme.colorScheme.separator,
    ): TabRowColors = TabRowColors(
        selectedContentColor,
        unselectedContentColor,
        indicatorColor,
        dividerColor,
    )
}

@Immutable
data class TabRowColors(
    val selectedContentColor: Color,
    val unselectedContentColor: Color,
    val indicatorColor: Color,
    val dividerColor: Color,
)

/** 标签栏实现覆盖参数。 */
@Immutable
data class TabRowParams(
    val tabs: List<String>,
    val selectedIndex: Int,
    val onSelect: (Int) -> Unit,
    val modifier: Modifier,
    val enabled: Boolean,
    val style: TabRowStyle,
    val colors: TabRowColors,
)

/** 主题可替换的标签栏实现；null 表示使用组件库默认实现。 */
val LocalTabRowImpl = compositionLocalOf<(@Composable (TabRowParams) -> Unit)?> { null }
