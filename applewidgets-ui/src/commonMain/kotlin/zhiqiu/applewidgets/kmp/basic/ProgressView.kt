package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.Immutable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

@Composable
fun ProgressView(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    strokeWidth: Dp = 3.dp,
    colors: ProgressIndicatorColors = ProgressIndicatorDefaults.colors(),
) {
    val impl = LocalProgressViewImpl.current
    if (impl != null) {
        impl(ProgressViewParams(modifier, size, strokeWidth, colors))
        return
    }
    val transition = rememberInfiniteTransition(label = "progress")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Restart),
        label = "rotation",
    )
    Canvas(modifier = modifier.size(size)) {
        val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
        rotate(rotation) {
            drawArc(
                color = colors.indicatorColor,
                startAngle = 0f,
                sweepAngle = 270f,
                useCenter = false,
                topLeft = Offset(strokeWidth.toPx() / 2, strokeWidth.toPx() / 2),
                size = Size(this.size.width - strokeWidth.toPx(), this.size.height - strokeWidth.toPx()),
                style = stroke,
            )
        }
    }
}

@Composable
fun LinearProgressView(
    progress: Float,
    modifier: Modifier = Modifier,
    colors: ProgressIndicatorColors = ProgressIndicatorDefaults.colors(),
) {
    val impl = LocalLinearProgressViewImpl.current
    if (impl != null) {
        impl(LinearProgressViewParams(progress, modifier, colors))
        return
    }
    Canvas(
        modifier = modifier.size(width = 200.dp, height = 4.dp),
    ) {
        drawRoundRect(color = colors.trackColor, size = size, cornerRadius = CornerRadius(2.dp.toPx()))
        drawRoundRect(
            color = colors.indicatorColor,
            size = Size(size.width * progress.coerceIn(0f, 1f), size.height),
            cornerRadius = CornerRadius(2.dp.toPx()),
        )
    }
}

object ProgressIndicatorDefaults {
    @Composable
    fun colors(
        trackColor: Color = AppleWidgetsTheme.colorScheme.fill,
        indicatorColor: Color = AppleWidgetsTheme.colorScheme.accent,
    ): ProgressIndicatorColors = ProgressIndicatorColors(trackColor, indicatorColor)
}

@Immutable
data class ProgressIndicatorColors(
    val trackColor: Color,
    val indicatorColor: Color,
)

/** 环形进度实现覆盖参数。 */
@Immutable
data class ProgressViewParams(
    val modifier: Modifier,
    val size: Dp,
    val strokeWidth: Dp,
    val colors: ProgressIndicatorColors,
)

/** 主题可替换的环形进度实现；null 表示使用组件库默认实现。 */
val LocalProgressViewImpl = compositionLocalOf<(@Composable (ProgressViewParams) -> Unit)?> { null }

/** 线性进度实现覆盖参数。 */
@Immutable
data class LinearProgressViewParams(
    val progress: Float,
    val modifier: Modifier,
    val colors: ProgressIndicatorColors,
)

/** 主题可替换的线性进度实现；null 表示使用组件库默认实现。 */
val LocalLinearProgressViewImpl = compositionLocalOf<(@Composable (LinearProgressViewParams) -> Unit)?> { null }
