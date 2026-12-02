package zhiqiu.applewidgets.kmp.preference

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.basic.BasicComponent
import zhiqiu.applewidgets.kmp.basic.BasicComponentColors
import zhiqiu.applewidgets.kmp.basic.BasicComponentDefaults
import zhiqiu.applewidgets.kmp.basic.RangeSlider
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/**
 * 设置行 + 范围滑块（委托 [BasicComponent]）。
 *
 * 与 miuix 的 RangeSliderPreference 对齐：范围值作为附加信息展示在行尾，
 * 滑块放在 bottomAction，避免挤压标题与摘要。
 */
@Composable
@NonRestartableComposable
fun RangeSliderPreference(
    onValueChange: (ClosedFloatingPointRange<Float>) -> Unit,
    value: ClosedFloatingPointRange<Float>,
    title: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showValue: Boolean = true,
    titleColor: BasicComponentColors = BasicComponentDefaults.titleColor(),
    summary: String? = null,
    summaryColor: BasicComponentColors = BasicComponentDefaults.summaryColor(),
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    insideMargin: PaddingValues = BasicComponentDefaults.InsideMargin,
) {
    val span = (valueRange.endInclusive - valueRange.start).coerceAtLeast(0.0001f)
    val startPercent = ((value.start - valueRange.start) / span * 100).toInt()
    val endPercent = ((value.endInclusive - valueRange.start) / span * 100).toInt()

    BasicComponent(
        modifier = modifier,
        title = title,
        titleColor = titleColor,
        summary = summary,
        summaryColor = summaryColor,
        endActions = if (showValue) {
            {
                Text(
                    text = "$startPercent%–$endPercent%",
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                )
            }
        } else {
            null
        },
        bottomAction = {
            RangeSlider(
                value = value,
                onValueChange = onValueChange,
                valueRange = valueRange,
                enabled = enabled,
            )
        },
        insideMargin = insideMargin,
        enabled = enabled,
    )
}
