package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/**
 * Inset 分组卡片容器（Gallery / Settings 分组底）。
 */
@Composable
fun Card(
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CardColors = CardDefaults.cardColors(),
    shape: Shape? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val impl = LocalCardImpl.current
    if (impl != null) {
        impl(CardParams(onClick, modifier, enabled, colors, shape), content)
        return
    }
    val cardShape = shape ?: AppleWidgetsTheme.componentStyles.cardShape
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(colors.containerColor)
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        enabled = enabled,
                        role = Role.Button,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                },
            ),
        content = content,
    )
}

object CardDefaults {
    @Composable
    fun cardColors(
        containerColor: Color = AppleWidgetsTheme.colorScheme.secondarySystemGroupedBackground,
    ): CardColors = CardColors(containerColor = containerColor)
}

@Immutable
data class CardColors(
    val containerColor: Color,
)

/** 卡片实现覆盖参数。 */
@Immutable
data class CardParams(
    val onClick: (() -> Unit)?,
    val modifier: Modifier,
    val enabled: Boolean,
    val colors: CardColors,
    val shape: Shape?,
)

/** 主题可替换的卡片实现；null 表示使用组件库默认实现。 */
val LocalCardImpl = compositionLocalOf<(@Composable (CardParams, @Composable ColumnScope.() -> Unit) -> Unit)?> { null }
