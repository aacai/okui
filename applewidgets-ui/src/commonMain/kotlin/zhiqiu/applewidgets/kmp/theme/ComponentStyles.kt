package zhiqiu.applewidgets.kmp.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 组件级样式令牌：形状 + 尺寸。
 *
 * 与 [Colors] / [TextStyles] 同属主题令牌，由主题（皮肤）注入，组件只读取不写死。
 * 默认值即 iOS 观感；换皮肤（例如 Oink）时由皮肤提供超椭圆 / 胶囊形状与紧凑尺寸，
 * 组件无需替换即可呈现新风格。
 */
@Immutable
data class ComponentStyles(
    val buttonShape: Shape = RoundedCornerShape(12.dp),
    val buttonMinHeight: Dp = 50.dp,
    val cardShape: Shape = RoundedCornerShape(10.dp),
    val controlShape: Shape = RoundedCornerShape(10.dp),
    val controlMinHeight: Dp = 36.dp,
    val chipShape: Shape = RoundedCornerShape(16.dp),
    val chipMinHeight: Dp = 32.dp,
    val segmentedControlHeight: Dp = 32.dp,
    val segmentedControlShape: Shape = RoundedCornerShape(9.dp),
    val segmentedControlSegmentShape: Shape = RoundedCornerShape(7.dp),
    val segmentedControlPadding: Dp = 2.dp,
    val sliderHeight: Dp = 44.dp,
    val sliderTrackHeight: Dp = 4.dp,
    val sliderTrackCornerRadius: Dp = 2.dp,
    val sliderThumbSize: Dp = 28.dp,
    val sliderThumbBorderWidth: Dp = 1.dp,
    val listShape: Shape = RoundedCornerShape(10.dp),
    val floatingToolbarShape: Shape = RoundedCornerShape(16.dp),
    val stepperShape: Shape = RoundedCornerShape(8.dp),
    val stepperValueWidth: Dp = 44.dp,
    val stepperControlHeight: Dp = 28.dp,
    val dividerThickness: Dp = 0.5.dp,
    val indicatorHeight: Dp = 2.dp,
    val navigationBarHeight: Dp = 44.dp,
    val navigationItemWidth: Dp = 72.dp,
    val textFieldTrailingIconSize: Dp = 22.dp,
    val textFieldClearIconSize: Dp = 10.dp,
    val numberPickerShape: Shape = RoundedCornerShape(8.dp),
    val sheetGrabberHeight: Dp = 5.dp,
    val sheetGrabberShape: Shape = RoundedCornerShape(2.5.dp),
    val switchShape: Shape = RoundedCornerShape(16.dp),
    val switchWidth: Dp = 51.dp,
    val switchHeight: Dp = 31.dp,
    val switchThumbSize: Dp = 27.dp,
    val checkboxShape: Shape = RoundedCornerShape(6.dp),
    val checkboxSize: Dp = 22.dp,
    val checkboxBorderWidth: Dp = 1.5.dp,
    val radioButtonSize: Dp = 22.dp,
    val radioButtonDotSize: Dp = 10.dp,
    val radioButtonBorderWidth: Dp = 1.5.dp,
    val overlayShape: Shape = RoundedCornerShape(14.dp),
    val sheetShape: Shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp),
    val tooltipShape: Shape = RoundedCornerShape(6.dp),
    val toastShape: Shape = RoundedCornerShape(20.dp),
    val scrollBarTrackShape: Shape = RoundedCornerShape(2.dp),
    val scrollBarThumbShape: Shape = RoundedCornerShape(2.dp),
    val scrollBarThickness: Dp = 4.dp,
    val scrollBarMinThumbLength: Dp = 28.dp,

    // macOS 控件形状；皮肤可在 OinkComponentStyles 覆盖
    val macOSControlShape: Shape = RoundedCornerShape(6.dp),
    val macOSMenuShape: Shape = RoundedCornerShape(8.dp),
    val macOSTokenShape: Shape = RoundedCornerShape(4.dp),
    val macOSPopoverShape: Shape = RoundedCornerShape(10.dp),
    val macOSCapsuleShape: Shape = RoundedCornerShape(50),

    // macOS 控件尺寸
    val macOSControlMinHeight: Dp = 28.dp,
    val macOSPushButtonMinWidth: Dp = 60.dp,
    val macOSHelpButtonSize: Dp = 22.dp,
    val macOSTitleBarHeight: Dp = 38.dp,
    val macOSTrafficLightSize: Dp = 12.dp,
    val macOSMenuBarHeight: Dp = 28.dp,
    val macOSToolbarHeight: Dp = 52.dp,
    val macOSRadioButtonSize: Dp = 18.dp,
    val macOSStepperValueWidth: Dp = 40.dp,
    val macOSStepperMinWidth: Dp = 22.dp,
    val macOSTokenFieldMinHeight: Dp = 32.dp,
    val macOSTokenFieldMinInputWidth: Dp = 72.dp,
    val macOSToolbarSearchFieldWidth: Dp = 200.dp,

    // 新增控件令牌
    val appBarExpandedHeight: Dp = 96.dp,
    val appBarCollapsedHeight: Dp = 56.dp,
    val appBarHorizontalPadding: Dp = 16.dp,
    val emptyStateIconSize: Dp = 64.dp,
    val floatingNavHeight: Dp = 56.dp,
    val floatingNavMinWidth: Dp = 240.dp,
    val popupMenuMinWidth: Dp = 200.dp,
    val tabContourShape: Shape = RoundedCornerShape(8.dp),
)

internal val LocalComponentStyles = staticCompositionLocalOf { ComponentStyles() }
