package zhiqiu.applewidgets.kmp.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** 级联菜单项；有 children 时点击展开子层，否则触发 onClick。 */
@Immutable
data class CascadingMenuItem(
    val label: String,
    val children: List<CascadingMenuItem> = emptyList(),
    val onClick: (() -> Unit)? = null,
)

/**
 * 级联列表弹层：与 miuix 的 CascadingListPopup 对齐，统一走 [PlatformAnchoredPopup] 做能力降级。
 */
@Composable
fun CascadingListPopup(
    onDismissRequest: () -> Unit,
    items: List<CascadingMenuItem>,
    modifier: Modifier = Modifier,
    expanded: Boolean = true,
    colors: CascadingListPopupColors = CascadingListPopupDefaults.colors(),
) {
    if (!expanded || items.isEmpty()) return

    var expandedIndex by remember { mutableStateOf(-1) }
    val styles = AppleWidgetsTheme.componentStyles

    PlatformAnchoredPopup(onDismissRequest = onDismissRequest) {
        Column(
            modifier = modifier
                .widthIn(min = styles.popupMenuMinWidth)
                .clip(styles.macOSMenuShape)
                .background(colors.containerColor)
                .padding(vertical = 4.dp),
        ) {
            items.forEachIndexed { index, item ->
                val isExpanded = expandedIndex == index
                CascadingRow(
                    label = item.label,
                    hasChildren = item.children.isNotEmpty(),
                    expanded = isExpanded,
                    colors = colors,
                ) {
                    if (item.children.isNotEmpty()) {
                        expandedIndex = if (isExpanded) -1 else index
                    } else {
                        item.onClick?.invoke()
                        onDismissRequest()
                    }
                }
                AnimatedVisibility(
                    visible = isExpanded && item.children.isNotEmpty(),
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically(),
                ) {
                    Column(Modifier.padding(start = styles.appBarHorizontalPadding)) {
                        item.children.forEach { child ->
                            CascadingRow(
                                label = child.label,
                                hasChildren = child.children.isNotEmpty(),
                                expanded = false,
                                colors = colors,
                            ) {
                                child.onClick?.invoke()
                                onDismissRequest()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CascadingRow(
    label: String,
    hasChildren: Boolean,
    expanded: Boolean,
    colors: CascadingListPopupColors,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = AppleWidgetsTheme.textStyles.body,
            color = colors.contentColor,
            modifier = Modifier.weight(1f),
        )
        if (hasChildren) {
            Text(
                text = if (expanded) "⌄" else "›",
                style = AppleWidgetsTheme.textStyles.footnote,
                color = colors.contentColor,
            )
        }
    }
}

object CascadingListPopupDefaults {
    @Composable
    fun colors(
        containerColor: androidx.compose.ui.graphics.Color = AppleWidgetsTheme.colorScheme.secondarySystemGroupedBackground,
        contentColor: androidx.compose.ui.graphics.Color = AppleWidgetsTheme.colorScheme.label,
    ): CascadingListPopupColors = CascadingListPopupColors(containerColor, contentColor)
}

@Immutable
data class CascadingListPopupColors(
    val containerColor: androidx.compose.ui.graphics.Color,
    val contentColor: androidx.compose.ui.graphics.Color,
)
