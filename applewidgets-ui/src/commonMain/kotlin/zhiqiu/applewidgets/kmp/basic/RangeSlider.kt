package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun RangeSlider(
    value: ClosedFloatingPointRange<Float>,
    onValueChange: (ClosedFloatingPointRange<Float>) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    enabled: Boolean = true,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    colors: SliderColors = SliderDefaults.colors(),
) {
    val styles = AppleWidgetsTheme.componentStyles
    val density = LocalDensity.current
    var activeThumb by remember { mutableStateOf<Thumb?>(null) }

    BoxWithConstraints(modifier = modifier.fillMaxWidth().height(styles.sliderHeight)) {
        val widthPx = with(density) { maxWidth.toPx() }
        val thumbR = with(density) { (styles.sliderThumbSize / 2).toPx() }
        val travel = (widthPx - thumbR * 2).coerceAtLeast(1f)

        fun toFraction(v: Float): Float =
            ((v - valueRange.start) / (valueRange.endInclusive - valueRange.start)).coerceIn(0f, 1f)

        fun toValue(f: Float): Float {
            val raw = valueRange.start + f.coerceIn(0f, 1f) * (valueRange.endInclusive - valueRange.start)
            if (steps <= 0) return raw
            val stepSize = (valueRange.endInclusive - valueRange.start) / steps
            return (valueRange.start + ((raw - valueRange.start) / stepSize).roundToInt() * stepSize)
                .coerceIn(valueRange.start, valueRange.endInclusive)
        }

        val startF = toFraction(value.start)
        val endF = toFraction(value.endInclusive)

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(styles.sliderHeight)
                .then(
                    if (enabled) {
                        Modifier.pointerInput(value, valueRange, steps) {
                            detectHorizontalDragGestures(
                                onDragStart = { offset ->
                                    val startX = thumbR + startF * travel
                                    val endX = thumbR + endF * travel
                                    activeThumb = if (abs(offset.x - startX) <= abs(offset.x - endX)) {
                                        Thumb.Start
                                    } else {
                                        Thumb.End
                                    }
                                },
                                onDragEnd = {
                                    activeThumb = null
                                    onValueChangeFinished?.invoke()
                                },
                                onDragCancel = {
                                    activeThumb = null
                                    onValueChangeFinished?.invoke()
                                },
                                onHorizontalDrag = { change, _ ->
                                    change.consume()
                                    val f = ((change.position.x - thumbR) / travel).coerceIn(0f, 1f)
                                    when (activeThumb) {
                                        Thumb.Start -> onValueChange(
                                            toValue(f.coerceAtMost(endF))..value.endInclusive,
                                        )
                                        Thumb.End -> onValueChange(
                                            value.start..toValue(f.coerceAtLeast(startF)),
                                        )
                                        null -> Unit
                                    }
                                },
                            )
                        }
                    } else {
                        Modifier
                    },
                ),
        ) {
            val cy = size.height / 2
            val trackH = styles.sliderTrackHeight.toPx()
            val trackCorner = CornerRadius(styles.sliderTrackCornerRadius.toPx())
            drawRoundRect(
                color = colors.trackColor,
                topLeft = Offset(thumbR, cy - trackH / 2),
                size = Size(travel, trackH),
                cornerRadius = trackCorner,
            )
            val accent = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor
            drawRoundRect(
                color = accent,
                topLeft = Offset(thumbR + startF * travel, cy - trackH / 2),
                size = Size((endF - startF) * travel, trackH),
                cornerRadius = trackCorner,
            )
            fun drawThumb(f: Float) {
                val center = Offset(thumbR + f * travel, cy)
                drawCircle(color = colors.thumbColor, radius = thumbR, center = center)
                drawCircle(
                    color = colors.disabledActiveTrackColor.copy(alpha = 0.25f),
                    radius = thumbR,
                    center = center,
                    style = Stroke(width = with(density) { styles.sliderThumbBorderWidth.toPx() }),
                )
            }
            drawThumb(startF)
            drawThumb(endF)
        }
    }
}

private enum class Thumb { Start, End }
