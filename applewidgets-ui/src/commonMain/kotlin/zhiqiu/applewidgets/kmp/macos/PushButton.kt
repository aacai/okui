package zhiqiu.applewidgets.kmp.macos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme
import zhiqiu.applewidgets.kmp.theme.LocalContentColor

enum class PushButtonStyle {
    /** 默认边框按钮 */
    Regular,
    /** 强调（默认按钮，蓝色） */
    Prominent,
    /** 无边框文字按钮 */
    Borderless,
    Destructive,
}

@Composable
fun PushButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: PushButtonStyle = PushButtonStyle.Regular,
    content: @Composable RowScope.() -> Unit,
) {
    val colors = AppleWidgetsTheme.colorScheme
    val styles = AppleWidgetsTheme.componentStyles
    val shape = styles.macOSControlShape
    val transparent = colors.systemBackground.copy(alpha = 0f)
    val (bg, border, fg) = when (style) {
        PushButtonStyle.Prominent -> Triple(colors.accent, transparent, colors.onAccent)
        PushButtonStyle.Destructive -> Triple(colors.destructive, transparent, colors.onAccent)
        PushButtonStyle.Borderless -> Triple(transparent, transparent, colors.accent)
        PushButtonStyle.Regular -> Triple(
            colors.macOSControlBackground,
            colors.macOSControlBorder,
            colors.label,
        )
    }
    val disabledFg = colors.tertiaryLabel
    val disabledBg = colors.fill

    Row(
        modifier = modifier
            .defaultMinSize(
                minHeight = styles.macOSControlMinHeight,
                minWidth = styles.macOSPushButtonMinWidth,
            )
            .clip(shape)
            .background(if (enabled) bg else disabledBg)
            .then(
                if (border != transparent && enabled) {
                    Modifier.border(0.5.dp, border, shape)
                } else {
                    Modifier
                },
            )
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(PaddingValues(horizontal = 12.dp, vertical = 4.dp)),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.runtime.CompositionLocalProvider(
            LocalContentColor provides if (enabled) fg else disabledFg,
        ) {
            content()
        }
    }
}

@Composable
fun PushButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: PushButtonStyle = PushButtonStyle.Regular,
) {
    PushButton(onClick = onClick, modifier = modifier, enabled = enabled, style = style) {
        Text(text = text, style = AppleWidgetsTheme.textStyles.callout, color = LocalContentColor.current)
    }
}

@Composable
fun HelpButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppleWidgetsTheme.colorScheme
    val styles = AppleWidgetsTheme.componentStyles
    Row(
        modifier = modifier
            .defaultMinSize(
                minWidth = styles.macOSHelpButtonSize,
                minHeight = styles.macOSHelpButtonSize,
            )
            .clip(styles.macOSCapsuleShape)
            .border(1.dp, colors.secondaryLabel, styles.macOSCapsuleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 6.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("?", style = AppleWidgetsTheme.textStyles.caption1, color = colors.secondaryLabel)
    }
}
