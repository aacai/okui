package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import zhiqiu.applewidgets.kmp.platform.performToggleHaptic
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

@Composable
fun Checkbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    val impl = LocalCheckboxImpl.current
    if (impl != null) {
        impl(CheckboxParams(checked, onCheckedChange, modifier, enabled, colors, interactionSource))
        return
    }
    @Suppress("NAME_SHADOWING")
    val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val currentOnCheckedChange by rememberUpdatedState(onCheckedChange)
    val haptic = LocalHapticFeedback.current
    val styles = AppleWidgetsTheme.componentStyles
    val fill by animateColorAsState(
        when {
            checked && enabled -> colors.checkedContainerColor
            checked -> colors.disabledCheckedContainerColor
            else -> colors.uncheckedContainerColor
        },
    )
    val borderColor = if (checked) fill else colors.borderColor(enabled)

    val toggle = if (currentOnCheckedChange != null) {
        Modifier.toggleable(
            value = checked,
            enabled = enabled,
            interactionSource = interactionSource,
            role = Role.Checkbox,
            onValueChange = { value ->
                haptic.performToggleHaptic(value)
                currentOnCheckedChange?.invoke(value)
            },
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .then(toggle)
            .size(styles.checkboxSize)
            .clip(styles.checkboxShape)
            .background(fill)
            .border(styles.checkboxBorderWidth, borderColor, styles.checkboxShape),
        contentAlignment = Alignment.Center,
    ) {
        if (checked) {
            Text(
                text = "✓",
                style = AppleWidgetsTheme.textStyles.footnote,
                color = colors.contentColor(enabled),
            )
        }
    }
}

object CheckboxDefaults {
    @Composable
    fun colors(
        checkedContainerColor: Color = AppleWidgetsTheme.colorScheme.accent,
        disabledCheckedContainerColor: Color = AppleWidgetsTheme.colorScheme.accent.copy(alpha = 0.4f),
        uncheckedContainerColor: Color = AppleWidgetsTheme.colorScheme.systemBackground,
        borderColor: Color = AppleWidgetsTheme.colorScheme.opaqueSeparator,
        disabledBorderColor: Color = AppleWidgetsTheme.colorScheme.tertiaryLabel,
        contentColor: Color = AppleWidgetsTheme.colorScheme.onAccent,
        disabledContentColor: Color = AppleWidgetsTheme.colorScheme.onAccent,
    ): CheckboxColors = CheckboxColors(
        checkedContainerColor,
        disabledCheckedContainerColor,
        uncheckedContainerColor,
        borderColor,
        disabledBorderColor,
        contentColor,
        disabledContentColor,
    )
}

@Immutable
data class CheckboxColors(
    val checkedContainerColor: Color,
    val disabledCheckedContainerColor: Color,
    val uncheckedContainerColor: Color,
    val borderColor: Color,
    val disabledBorderColor: Color,
    val contentColor: Color,
    val disabledContentColor: Color,
) {
    fun borderColor(enabled: Boolean): Color = if (enabled) borderColor else disabledBorderColor
    fun contentColor(enabled: Boolean): Color = if (enabled) contentColor else disabledContentColor
}

/** 复选框实现覆盖参数。 */
@Immutable
data class CheckboxParams(
    val checked: Boolean,
    val onCheckedChange: ((Boolean) -> Unit)?,
    val modifier: Modifier,
    val enabled: Boolean,
    val colors: CheckboxColors,
    val interactionSource: MutableInteractionSource?,
)

/** 主题可替换的复选框实现；null 表示使用组件库默认实现。 */
val LocalCheckboxImpl = compositionLocalOf<(@Composable (CheckboxParams) -> Unit)?> { null }
