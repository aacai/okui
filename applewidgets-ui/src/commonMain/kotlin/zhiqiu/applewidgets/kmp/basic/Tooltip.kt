package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** 简短气泡提示。 */
@Composable
fun Tooltip(
    text: String,
    modifier: Modifier = Modifier,
    colors: TooltipColors = TooltipDefaults.colors(),
) {
    Box(
        modifier = modifier
            .clip(AppleWidgetsTheme.componentStyles.tooltipShape)
            .background(colors.containerColor)
            .padding(horizontal = 10.dp, vertical = 6.dp),
    ) {
        Text(
            text = text,
            style = AppleWidgetsTheme.textStyles.caption1,
            color = colors.contentColor,
        )
    }
}

/**
 * 富文本气泡：标题 + 说明 + 可选动作，与 miuix 的 RichTooltipBox 对齐。
 */
@Composable
fun RichTooltipBox(
    onAction: (() -> Unit)? = null,
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
    actionLabel: String? = null,
    colors: TooltipColors = TooltipDefaults.colors(),
) {
    Column(
        modifier = modifier
            .clip(AppleWidgetsTheme.componentStyles.tooltipShape)
            .background(colors.containerColor)
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Text(
            text = title,
            style = AppleWidgetsTheme.textStyles.footnote,
            color = colors.contentColor,
        )
        if (message != null) {
            Text(
                text = message,
                style = AppleWidgetsTheme.textStyles.caption1,
                color = colors.contentColor,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
        if (actionLabel != null && onAction != null) {
            Spacer(Modifier.height(6.dp))
            Button(
                text = actionLabel,
                onClick = onAction,
                style = ButtonStyle.Plain,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.containerColor.copy(alpha = 0f),
                    contentColor = colors.contentColor,
                    disabledContainerColor = colors.containerColor.copy(alpha = 0f),
                    disabledContentColor = colors.contentColor.copy(alpha = 0.4f),
                ),
            )
        }
    }
}

object TooltipDefaults {
    @Composable
    fun colors(
        containerColor: Color = if (AppleWidgetsTheme.isDark) {
            AppleWidgetsTheme.colorScheme.tertiaryLabel
        } else {
            AppleWidgetsTheme.colorScheme.secondaryLabel
        },
        contentColor: Color = AppleWidgetsTheme.colorScheme.systemBackground,
    ): TooltipColors = TooltipColors(containerColor, contentColor)
}

@Immutable
data class TooltipColors(
    val containerColor: Color,
    val contentColor: Color,
)
