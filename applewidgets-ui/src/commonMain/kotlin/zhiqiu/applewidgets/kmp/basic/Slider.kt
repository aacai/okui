package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme
import kotlin.math.roundToInt

@Composable
fun Slider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    enabled: Boolean = true,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    colors: SliderColors = SliderDefaults.colors(),
) {
    val impl = LocalSliderImpl.current
    if (impl != null) {
        impl(SliderParams(value, onValueChange, modifier, valueRange, enabled, steps, onValueChangeFinished, colors))
        return
    }
    val styles = AppleWidgetsTheme.componentStyles
    val fraction = ((value - valueRange.start) / (valueRange.endInclusive - valueRange.start)).coerceIn(0f, 1f)
    val density = LocalDensity.current
    var dragging by remember { mutableStateOf(false) }

    fun quantize(raw: Float): Float {
        if (steps <= 0) return raw.coerceIn(valueRange.start, valueRange.endInclusive)
        val span = valueRange.endInclusive - valueRange.start
        val stepSize = span / steps
        return (valueRange.start + ((raw - valueRange.start) / stepSize).roundToInt() * stepSize)
            .coerceIn(valueRange.start, valueRange.endInclusive)
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(styles.sliderHeight),
        contentAlignment = Alignment.CenterStart,
    ) {
        val trackWidthPx = with(density) { maxWidth.toPx() }
        val thumbRadiusPx = with(density) { (styles.sliderThumbSize / 2).toPx() }
        val travel = (trackWidthPx - thumbRadiusPx * 2).coerceAtLeast(1f)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(styles.sliderTrackHeight)
                .clip(RoundedCornerShape(styles.sliderTrackCornerRadius))
                .background(colors.trackColor),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .height(styles.sliderTrackHeight)
                    .background(if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor),
            )
        }

        val dragModifier = if (enabled) {
            Modifier.pointerInput(valueRange, travel, steps) {
                detectHorizontalDragGestures(
                    onDragStart = { dragging = true },
                    onDragEnd = {
                        if (dragging) {
                            dragging = false
                            onValueChangeFinished?.invoke()
                        }
                    },
                    onDragCancel = {
                        dragging = false
                        onValueChangeFinished?.invoke()
                    },
                    onHorizontalDrag = { change, _ ->
                        change.consume()
                        val x = (change.position.x - thumbRadiusPx).coerceIn(0f, travel)
                        val raw = valueRange.start + (x / travel) * (valueRange.endInclusive - valueRange.start)
                        onValueChange(quantize(raw))
                    },
                )
            }
        } else {
            Modifier
        }

        Box(
            modifier = Modifier
                .offset { IntOffset((fraction * travel).roundToInt(), 0) }
                .size(styles.sliderThumbSize)
                .then(dragModifier)
                .shadow(2.dp, CircleShape)
                .clip(CircleShape)
                .background(colors.thumbColor),
        )
    }
}

object SliderDefaults {
    @Composable
    fun colors(
        trackColor: Color = AppleWidgetsTheme.colorScheme.fill,
        activeTrackColor: Color = AppleWidgetsTheme.colorScheme.accent,
        disabledActiveTrackColor: Color = AppleWidgetsTheme.colorScheme.tertiaryLabel,
        thumbColor: Color = AppleWidgetsTheme.colorScheme.systemBackground,
    ): SliderColors = SliderColors(trackColor, activeTrackColor, disabledActiveTrackColor, thumbColor)
}

@Immutable
data class SliderColors(
    val trackColor: Color,
    val activeTrackColor: Color,
    val disabledActiveTrackColor: Color,
    val thumbColor: Color,
)

/** 滑块实现覆盖参数。 */
@Immutable
data class SliderParams(
    val value: Float,
    val onValueChange: (Float) -> Unit,
    val modifier: Modifier,
    val valueRange: ClosedFloatingPointRange<Float>,
    val enabled: Boolean,
    val steps: Int,
    val onValueChangeFinished: (() -> Unit)?,
    val colors: SliderColors,
)

/** 主题可替换的滑块实现；null 表示使用组件库默认实现。 */
val LocalSliderImpl = compositionLocalOf<(@Composable (SliderParams) -> Unit)?> { null }
