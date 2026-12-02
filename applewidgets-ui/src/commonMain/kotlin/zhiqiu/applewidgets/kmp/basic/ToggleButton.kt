package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.platform.performToggleHaptic
import zhiqiu.applewidgets.kmp.theme.LocalContentColor

@Composable
fun ToggleButton(
    onCheckedChange: (Boolean) -> Unit,
    checked: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    Button(
        onClick = {
            val next = !checked
            haptic.performToggleHaptic(next)
            onCheckedChange(next)
        },
        modifier = modifier,
        enabled = enabled,
        colors = if (checked) {
            ButtonDefaults.buttonColors()
        } else {
            ButtonDefaults.colors(ButtonStyle.Tinted)
        },
        insideMargin = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        content = content,
    )
}

@Composable
fun ToggleButton(
    onCheckedChange: (Boolean) -> Unit,
    checked: Boolean,
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    ToggleButton(
        onCheckedChange = onCheckedChange,
        checked = checked,
        modifier = modifier,
        enabled = enabled,
    ) {
        Text(text = text, color = LocalContentColor.current)
    }
}
