package zhiqiu.applewidgets.kmp.layout

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/**
 * 顶栏滚动状态机：fraction 0f=展开，1f=折叠。纯逻辑，便于 commonTest 覆盖。
 */
@Stable
class AppBarScrollBehavior {
    var fraction by mutableStateOf(0f)
        private set

    fun onScroll(delta: Float) {
        fraction = (fraction + delta).coerceIn(0f, 1f)
    }

    fun reset() {
        fraction = 0f
    }
}

@Composable
fun rememberAppBarScrollBehavior(): AppBarScrollBehavior = remember { AppBarScrollBehavior() }

/**
 * iOS 大标题顶栏：随 [scrollBehavior] 在展开高度与折叠高度间过渡。
 */
@Composable
fun TopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    scrollBehavior: AppBarScrollBehavior? = null,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    colors: TopAppBarColors = TopAppBarDefaults.colors(),
) {
    val styles = AppleWidgetsTheme.componentStyles
    val fraction = scrollBehavior?.fraction ?: 0f
    val targetHeight = styles.appBarExpandedHeight - (styles.appBarExpandedHeight - styles.appBarCollapsedHeight) * fraction
    val animatedHeight by animateDpAsState(targetValue = targetHeight, animationSpec = spring())

    AppBarContent(
        title = title,
        modifier = modifier,
        height = animatedHeight,
        expanded = fraction < 0.5f,
        navigationIcon = navigationIcon,
        actions = actions,
        colors = colors,
    )
}

/**
 * iOS 紧凑顶栏：始终使用折叠高度。
 */
@Composable
fun SmallTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    colors: TopAppBarColors = TopAppBarDefaults.colors(),
) {
    AppBarContent(
        title = title,
        modifier = modifier,
        height = AppleWidgetsTheme.componentStyles.appBarCollapsedHeight,
        expanded = false,
        navigationIcon = navigationIcon,
        actions = actions,
        colors = colors,
    )
}

@Composable
private fun AppBarContent(
    title: String,
    modifier: Modifier,
    height: androidx.compose.ui.unit.Dp,
    expanded: Boolean,
    navigationIcon: (@Composable () -> Unit)?,
    actions: (@Composable RowScope.() -> Unit)?,
    colors: TopAppBarColors,
) {
    val styles = AppleWidgetsTheme.componentStyles
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(colors.containerColor)
            .padding(horizontal = styles.appBarHorizontalPadding),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (navigationIcon != null) {
                Box(Modifier.padding(end = styles.appBarHorizontalPadding)) { navigationIcon() }
            }
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                Text(
                    text = title,
                    style = if (expanded) {
                        AppleWidgetsTheme.textStyles.title1
                    } else {
                        AppleWidgetsTheme.textStyles.headline
                    },
                    color = colors.contentColor,
                    textAlign = TextAlign.Start,
                )
            }
            if (actions != null) {
                Row { actions() }
            }
        }
    }
}

object TopAppBarDefaults {
    @Composable
    fun colors(
        containerColor: Color = AppleWidgetsTheme.colorScheme.systemBackground,
        contentColor: Color = AppleWidgetsTheme.colorScheme.label,
    ): TopAppBarColors = TopAppBarColors(containerColor, contentColor)
}

@Immutable
data class TopAppBarColors(
    val containerColor: Color,
    val contentColor: Color,
)
