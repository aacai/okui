package zhiqiu.applewidgets.kmp.preference

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import zhiqiu.applewidgets.kmp.basic.BasicComponent
import zhiqiu.applewidgets.kmp.basic.BasicComponentColors
import zhiqiu.applewidgets.kmp.basic.BasicComponentDefaults
import zhiqiu.applewidgets.kmp.basic.Checkbox
import zhiqiu.applewidgets.kmp.platform.performToggleHaptic

@Composable
@NonRestartableComposable
fun CheckboxPreference(
    onCheckedChange: (Boolean) -> Unit,
    checked: Boolean,
    title: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    titleColor: BasicComponentColors = BasicComponentDefaults.titleColor(),
    summary: String? = null,
    summaryColor: BasicComponentColors = BasicComponentDefaults.summaryColor(),
    insideMargin: PaddingValues = BasicComponentDefaults.InsideMargin,
) {
    val current by rememberUpdatedState(onCheckedChange)
    val haptic = LocalHapticFeedback.current
    BasicComponent(
        modifier = modifier,
        title = title,
        titleColor = titleColor,
        summary = summary,
        summaryColor = summaryColor,
        endActions = {
            Checkbox(checked = checked, onCheckedChange = current, enabled = enabled)
        },
        insideMargin = insideMargin,
        onClick = {
            if (enabled) {
                val next = !checked
                haptic.performToggleHaptic(next)
                current(next)
            }
        },
        role = Role.Checkbox,
        enabled = enabled,
    )
}
