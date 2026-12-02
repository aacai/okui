package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.platform.performToggleHaptic
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

@Composable
fun RadioButton(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: RadioButtonColors = RadioButtonDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    val impl = LocalRadioButtonImpl.current
    if (impl != null) {
        impl(RadioButtonParams(selected, onClick, modifier, enabled, colors, interactionSource))
        return
    }
    @Suppress("NAME_SHADOWING")
    val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val currentOnClick by rememberUpdatedState(onClick)
    val haptic = LocalHapticFeedback.current
    val styles = AppleWidgetsTheme.componentStyles
    val border by animateColorAsState(
        if (selected) colors.selectedColor(enabled) else colors.unselectedBorderColor(enabled),
    )
    val selectable = if (currentOnClick != null) {
        Modifier.selectable(
            selected = selected,
            enabled = enabled,
            interactionSource = interactionSource,
            role = Role.RadioButton,
            onClick = {
                haptic.performToggleHaptic(on = true)
                currentOnClick?.invoke()
            },
        )
    } else {
        Modifier
    }
    Box(
        modifier = modifier
            .then(selectable)
            .size(styles.radioButtonSize)
            .clip(CircleShape)
            .border(styles.radioButtonBorderWidth, border, CircleShape)
            .background(colors.containerColor),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(styles.radioButtonDotSize)
                    .clip(CircleShape)
                    .background(colors.selectedColor(enabled)),
            )
        }
    }
}

object RadioButtonDefaults {
    val Size = 22.dp

    @Composable
    fun colors(
        selectedColor: Color = AppleWidgetsTheme.colorScheme.accent,
        unselectedBorderColor: Color = AppleWidgetsTheme.colorScheme.opaqueSeparator,
        disabledSelectedColor: Color = AppleWidgetsTheme.colorScheme.accent.copy(alpha = 0.4f),
        disabledUnselectedBorderColor: Color = AppleWidgetsTheme.colorScheme.tertiaryLabel,
        containerColor: Color = AppleWidgetsTheme.colorScheme.systemBackground,
    ): RadioButtonColors = RadioButtonColors(
        selectedColor = selectedColor,
        unselectedBorderColor = unselectedBorderColor,
        disabledSelectedColor = disabledSelectedColor,
        disabledUnselectedBorderColor = disabledUnselectedBorderColor,
        containerColor = containerColor,
    )
}

@Immutable
data class RadioButtonColors(
    val selectedColor: Color,
    val unselectedBorderColor: Color,
    val disabledSelectedColor: Color,
    val disabledUnselectedBorderColor: Color,
    val containerColor: Color,
) {
    @Stable
    fun selectedColor(enabled: Boolean): Color =
        if (enabled) selectedColor else disabledSelectedColor

    @Stable
    fun unselectedBorderColor(enabled: Boolean): Color =
        if (enabled) unselectedBorderColor else disabledUnselectedBorderColor
}

/** 单选钮实现覆盖参数。 */
@Immutable
data class RadioButtonParams(
    val selected: Boolean,
    val onClick: (() -> Unit)?,
    val modifier: Modifier,
    val enabled: Boolean,
    val colors: RadioButtonColors,
    val interactionSource: MutableInteractionSource?,
)

/** 主题可替换的单选钮实现；null 表示使用组件库默认实现。 */
val LocalRadioButtonImpl = compositionLocalOf<(@Composable (RadioButtonParams) -> Unit)?> { null }
