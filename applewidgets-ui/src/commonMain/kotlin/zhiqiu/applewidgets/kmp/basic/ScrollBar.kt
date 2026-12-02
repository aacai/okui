package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** 滚动条方向。 */
enum class ScrollBarOrientation {
    Vertical,
    Horizontal,
}

/**
 * 可拖拽滚动条：与 miuix 的 ScrollBar 对齐，fraction 为 0f..1f 的滚动位置。
 *
 * 颜色与形状均来自主题令牌；能力不足时（enabled = false）仍可展示但不可拖拽。
 */
@Composable
fun ScrollBar(
    onFractionChange: ((Float) -> Unit)? = null,
    fraction: Float,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    orientation: ScrollBarOrientation = ScrollBarOrientation.Vertical,
    colors: ScrollBarColors = ScrollBarDefaults.colors(),
) {
    val styles = AppleWidgetsTheme.componentStyles
    val thickness = styles.scrollBarThickness
    val trackShape = styles.scrollBarTrackShape
    val thumbShape = styles.scrollBarThumbShape
    val constrainedFraction = fraction.coerceIn(0f, 1f)

    BoxWithConstraints(modifier = modifier) {
        val trackLength = if (orientation == ScrollBarOrientation.Vertical) maxHeight else maxWidth
        val minThumb = styles.scrollBarMinThumbLength.coerceAtMost(trackLength)
        val thumbLength = (trackLength * ScrollBarDefaults.ThumbLengthRatio)
            .coerceIn(minThumb, trackLength)
        val travel = (trackLength - thumbLength).coerceAtLeast(0.dp)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(trackShape)
                .background(colors.trackColor),
        )

        val dragModifier = if (enabled && onFractionChange != null && travel > 0.dp) {
            Modifier.pointerInput(fraction, travel, orientation) {
                var current = constrainedFraction
                if (orientation == ScrollBarOrientation.Vertical) {
                    detectVerticalDragGestures(
                        onDragStart = { current = constrainedFraction },
                        onVerticalDrag = { change, dragAmount ->
                            change.consume()
                            current = (current + dragAmount / travel.value).coerceIn(0f, 1f)
                            onFractionChange(current)
                        },
                    )
                } else {
                    detectHorizontalDragGestures(
                        onDragStart = { current = constrainedFraction },
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            current = (current + dragAmount / travel.value).coerceIn(0f, 1f)
                            onFractionChange(current)
                        },
                    )
                }
            }
        } else {
            Modifier
        }

        val thumbColor = if (enabled) colors.thumbColor else colors.thumbColor.copy(alpha = 0.4f)
        val offsetValue = travel * constrainedFraction
        val thumbModifier = if (orientation == ScrollBarOrientation.Vertical) {
            Modifier
                .size(width = thickness, height = thumbLength)
                .offset(y = offsetValue)
        } else {
            Modifier
                .size(width = thumbLength, height = thickness)
                .offset(x = offsetValue)
        }

        Box(
            modifier = thumbModifier
                .clip(thumbShape)
                .background(thumbColor)
                .then(dragModifier),
        )
    }
}

object ScrollBarDefaults {
    const val ThumbLengthRatio = 0.25f

    @Composable
    fun colors(
        trackColor: Color = AppleWidgetsTheme.colorScheme.fill.copy(alpha = 0.12f),
        thumbColor: Color = AppleWidgetsTheme.colorScheme.tertiaryLabel.copy(alpha = 0.7f),
    ): ScrollBarColors = ScrollBarColors(trackColor, thumbColor)
}

@Immutable
data class ScrollBarColors(
    val trackColor: Color,
    val thumbColor: Color,
)
