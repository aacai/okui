package zhiqiu.applewidgets.kmp.layout

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/**
 * iOS 悬浮胶囊导航：与 miuix FloatingNavigationBar 对齐，状态机在组件库内实现。
 */
@Composable
fun FloatingNavigationBar(
    onSelect: (Int) -> Unit,
    items: List<String>,
    selectedIndex: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: FloatingNavigationBarColors = FloatingNavigationBarDefaults.colors(),
) {
    if (items.isEmpty()) return
    val styles = AppleWidgetsTheme.componentStyles
    val selected = selectedIndex.coerceIn(0, items.lastIndex)

    Row(
        modifier = modifier
            .defaultMinSize(minWidth = styles.floatingNavMinWidth)
            .height(styles.floatingNavHeight)
            .shadow(8.dp, styles.floatingToolbarShape)
            .clip(styles.floatingToolbarShape)
            .background(colors.containerColor)
            .padding(horizontal = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEachIndexed { index, label ->
            val itemColor by animateColorAsState(
                targetValue = if (index == selected) colors.selectedContentColor else colors.unselectedContentColor,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable(enabled = enabled, role = Role.Tab) { onSelect(index) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = itemColor,
                )
            }
        }
    }
}

object FloatingNavigationBarDefaults {
    @Composable
    fun colors(
        containerColor: Color = AppleWidgetsTheme.colorScheme.secondarySystemGroupedBackground,
        selectedContentColor: Color = AppleWidgetsTheme.colorScheme.label,
        unselectedContentColor: Color = AppleWidgetsTheme.colorScheme.secondaryLabel,
    ): FloatingNavigationBarColors = FloatingNavigationBarColors(
        containerColor,
        selectedContentColor,
        unselectedContentColor,
    )
}

@Immutable
data class FloatingNavigationBarColors(
    val containerColor: Color,
    val selectedContentColor: Color,
    val unselectedContentColor: Color,
)
