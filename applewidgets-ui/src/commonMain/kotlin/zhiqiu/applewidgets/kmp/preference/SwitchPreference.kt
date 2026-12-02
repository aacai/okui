package zhiqiu.applewidgets.kmp.preference

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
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
import zhiqiu.applewidgets.kmp.basic.Switch
import zhiqiu.applewidgets.kmp.basic.SwitchColors
import zhiqiu.applewidgets.kmp.basic.SwitchDefaults
import zhiqiu.applewidgets.kmp.platform.performToggleHaptic

/**
 * 设置行 + Switch（委托 [BasicComponent]）。
 */
@Composable
@NonRestartableComposable
fun SwitchPreference(
    onCheckedChange: (Boolean) -> Unit,
    checked: Boolean,
    title: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    titleColor: BasicComponentColors = BasicComponentDefaults.titleColor(),
    summary: String? = null,
    summaryColor: BasicComponentColors = BasicComponentDefaults.summaryColor(),
    startAction: @Composable (() -> Unit)? = null,
    endActions: @Composable (RowScope.() -> Unit)? = null,
    switchColors: SwitchColors = SwitchDefaults.switchColors(),
    insideMargin: PaddingValues = BasicComponentDefaults.InsideMargin,
) {
    val currentOnCheckedChange by rememberUpdatedState(onCheckedChange)
    val haptic = LocalHapticFeedback.current
    BasicComponent(
        modifier = modifier,
        title = title,
        titleColor = titleColor,
        summary = summary,
        summaryColor = summaryColor,
        startAction = startAction,
        endActions = {
            endActions?.invoke(this)
            Switch(
                checked = checked,
                onCheckedChange = currentOnCheckedChange,
                enabled = enabled,
                colors = switchColors,
            )
        },
        insideMargin = insideMargin,
        onClick = {
            if (enabled) {
                val next = !checked
                haptic.performToggleHaptic(next)
                currentOnCheckedChange(next)
            }
        },
        role = Role.Switch,
        enabled = enabled,
    )
}
