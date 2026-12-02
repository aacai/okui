package zhiqiu.applewidgets.kmp.oink.theme

import zhiqiu.applewidgets.kmp.theme.ComponentStyles

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.unit.dp

/**
 * Oink 皮肤的组件样式令牌。
 *
 * 与 Apple 默认（圆角矩形 + iOS 尺寸）并列，换主题时由 [OinkTheme] 注入，
 * applewidgets-ui 的组件无需替换即可呈现 Oink 外观。
 */
val OinkComponentStyles = ComponentStyles(
    buttonShape = CircleShape,
    buttonMinHeight = OinkMetrics.HeightMd,
    cardShape = OinkShape(OinkRadii.r3),
    controlShape = OinkShape(OinkRadii.r2),
    controlMinHeight = 36.dp,
    chipShape = CircleShape,
    chipMinHeight = OinkMetrics.HeightSm,
    switchShape = CircleShape,
    checkboxShape = OinkShape(OinkRadii.r1),
    segmentedControlShape = OinkShape(OinkRadii.r2),
    segmentedControlSegmentShape = OinkShape(OinkRadii.r1),
    overlayShape = OinkShape(OinkRadii.r4),
    sheetShape = OinkShape(
        topStart = OinkRadii.r4,
        topEnd = OinkRadii.r4,
        bottomEnd = 0.dp,
        bottomStart = 0.dp,
    ),
    tooltipShape = OinkShape(OinkRadii.r2),
    toastShape = CircleShape,
    scrollBarTrackShape = CircleShape,
    scrollBarThumbShape = CircleShape,
    macOSControlShape = OinkShape(OinkRadii.r2),
    macOSMenuShape = OinkShape(OinkRadii.r2),
    macOSTokenShape = OinkShape(OinkRadii.r1),
    macOSPopoverShape = OinkShape(OinkRadii.r4),
    macOSCapsuleShape = CircleShape,
)
