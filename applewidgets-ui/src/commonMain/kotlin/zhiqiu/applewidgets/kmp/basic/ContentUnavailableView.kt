package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/**
 * iOS 17 ContentUnavailableView：图标 + 标题 + 说明 + 可选操作区。
 */
@Composable
fun ContentUnavailableView(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    colors: ContentUnavailableViewColors = ContentUnavailableViewDefaults.colors(),
) {
    val styles = AppleWidgetsTheme.componentStyles
    Column(
        modifier = modifier.padding(horizontal = 32.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (icon != null) {
            Box(Modifier.size(styles.emptyStateIconSize), contentAlignment = Alignment.Center) {
                icon()
            }
            Spacer(Modifier.height(12.dp))
        }
        Text(
            text = title,
            style = AppleWidgetsTheme.textStyles.title2,
            color = colors.titleColor,
            textAlign = TextAlign.Center,
        )
        if (description != null) {
            Spacer(Modifier.height(6.dp))
            Text(
                text = description,
                style = AppleWidgetsTheme.textStyles.body,
                color = colors.descriptionColor,
                textAlign = TextAlign.Center,
            )
        }
        if (actions != null) {
            Spacer(Modifier.height(16.dp))
            Row { actions() }
        }
    }
}

object ContentUnavailableViewDefaults {
    @Composable
    fun colors(
        titleColor: Color = AppleWidgetsTheme.colorScheme.label,
        descriptionColor: Color = AppleWidgetsTheme.colorScheme.secondaryLabel,
    ): ContentUnavailableViewColors = ContentUnavailableViewColors(titleColor, descriptionColor)
}

@Immutable
data class ContentUnavailableViewColors(
    val titleColor: Color,
    val descriptionColor: Color,
)
