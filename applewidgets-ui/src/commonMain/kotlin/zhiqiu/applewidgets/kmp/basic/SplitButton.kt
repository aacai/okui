package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** Two independently focusable actions. The secondary callback can open a caller-owned menu. */
@Composable
fun SplitButton(
    onClick: () -> Unit,
    onSecondaryClick: () -> Unit,
    secondaryLabel: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    secondaryEnabled: Boolean = true,
    state: ButtonState = ButtonState.Idle,
    style: ButtonStyle = ButtonStyle.Filled,
    colors: SplitButtonColors = SplitButtonDefaults.colors(style),
    content: @Composable RowScope.() -> Unit,
) {
    val theme = AppleWidgetsTheme.componentStyles
    Row(
        modifier = modifier.height(IntrinsicSize.Min).clip(theme.buttonShape),
        horizontalArrangement = Arrangement.spacedBy(SplitButtonDefaults.Gap),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxHeight(),
            enabled = enabled,
            state = state,
            colors = colors.primary,
            minHeight = theme.controlMinHeight,
            shape = RectangleShape,
            content = content,
        )
        Button(
            onClick = onSecondaryClick,
            modifier = Modifier.fillMaxHeight().semantics { contentDescription = secondaryLabel },
            enabled = enabled && secondaryEnabled && state != ButtonState.Loading,
            colors = colors.secondary,
            minWidth = theme.controlMinHeight,
            minHeight = theme.controlMinHeight,
            shape = RectangleShape,
            insideMargin = SplitButtonDefaults.SecondaryMargin,
        ) {
            Text(text = "▾", modifier = Modifier.semantics { hideFromAccessibility() })
        }
    }
}

object SplitButtonDefaults {
    val Gap = 2.dp
    val SecondaryMargin = PaddingValues(horizontal = 6.dp)

    @Composable
    fun colors(style: ButtonStyle = ButtonStyle.Filled) = SplitButtonColors(
        primary = ButtonDefaults.colors(style),
        secondary = ButtonDefaults.colors(style),
    )
}

@Immutable
data class SplitButtonColors(val primary: ButtonColors, val secondary: ButtonColors)
