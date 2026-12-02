package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.Immutable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: SegmentedControlColors = SegmentedControlDefaults.colors(),
) {
    val impl = LocalSegmentedControlImpl.current
    if (impl != null) {
        impl(SegmentedControlParams(options, selectedIndex, onSelect, modifier, enabled, colors))
        return
    }
    require(options.isNotEmpty())
    val styles = AppleWidgetsTheme.componentStyles
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(styles.segmentedControlHeight)
            .clip(styles.segmentedControlShape)
            .background(colors.containerColor)
            .padding(styles.segmentedControlPadding),
    ) {
        val segmentWidth = maxWidth / options.size
        val offsetX by animateDpAsState(
            targetValue = segmentWidth * selectedIndex.coerceIn(0, options.lastIndex),
            animationSpec = spring(stiffness = 500f),
            label = "segment",
        )
        Box(
            modifier = Modifier
                .offset(x = offsetX)
                .width(segmentWidth)
                .fillMaxHeight()
                .shadow(1.dp, styles.segmentedControlSegmentShape)
                .clip(styles.segmentedControlSegmentShape)
                .background(colors.selectedContainerColor),
        )
        Row(Modifier.fillMaxSize()) {
            options.forEachIndexed { index, label ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(enabled = enabled) { onSelect(index) },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        style = AppleWidgetsTheme.textStyles.footnote.copy(
                            fontWeight = if (index == selectedIndex) {
                                androidx.compose.ui.text.font.FontWeight.SemiBold
                            } else {
                                androidx.compose.ui.text.font.FontWeight.Normal
                            },
                        ),
                        color = if (enabled) colors.contentColor else colors.disabledContentColor,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

object SegmentedControlDefaults {
    @Composable
    fun colors(
        containerColor: Color = AppleWidgetsTheme.colorScheme.tertiaryFill,
        selectedContainerColor: Color = if (AppleWidgetsTheme.isDark) {
            AppleWidgetsTheme.colorScheme.secondaryFill
        } else {
            AppleWidgetsTheme.colorScheme.systemBackground
        },
        contentColor: Color = AppleWidgetsTheme.colorScheme.label,
        disabledContentColor: Color = AppleWidgetsTheme.colorScheme.tertiaryLabel,
    ): SegmentedControlColors = SegmentedControlColors(
        containerColor,
        selectedContainerColor,
        contentColor,
        disabledContentColor,
    )
}

@Immutable
data class SegmentedControlColors(
    val containerColor: Color,
    val selectedContainerColor: Color,
    val contentColor: Color,
    val disabledContentColor: Color,
)

/** 分段控件实现覆盖参数。 */
@Immutable
data class SegmentedControlParams(
    val options: List<String>,
    val selectedIndex: Int,
    val onSelect: (Int) -> Unit,
    val modifier: Modifier,
    val enabled: Boolean,
    val colors: SegmentedControlColors,
)

/** 主题可替换的分段控件实现；null 表示使用组件库默认实现。 */
val LocalSegmentedControlImpl = compositionLocalOf<(@Composable (SegmentedControlParams) -> Unit)?> { null }
