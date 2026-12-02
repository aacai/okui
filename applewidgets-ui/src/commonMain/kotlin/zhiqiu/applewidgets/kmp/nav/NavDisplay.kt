package zhiqiu.applewidgets.kmp.nav

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.theme.Motion

/** 页面切换动画预设。 */
public enum class NavDisplayTransition {
    /** 水平滑动 + 淡入淡出（默认，iOS 推进语义）。 */
    Slide,

    /** 仅淡入淡出。 */
    Fade,

    /** 无动画，直接切换。 */
    None,
}

/**
 * 根据控制器的当前条目渲染页面；切换时使用 Compose 动画。
 *
 * 参数顺序：控制器优先，其次 modifier / enabled / 视觉参数，content 最后。
 * [enabled] 为 false 时仍会渲染新页，但跳过切换动画。
 * [content] 默认直接调用条目自带的渲染函数，可用于统一包裹页面外壳。
 */
@Composable
public fun <T> NavDisplay(
    controller: NavController<T>,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    transition: NavDisplayTransition = NavDisplayTransition.Slide,
    content: @Composable (NavEntry<T>) -> Unit = { entry -> entry.Content() },
) {
    AnimatedContent(
        targetState = controller.currentEntry,
        transitionSpec = {
            if (!enabled || transition == NavDisplayTransition.None) {
                fadeIn(tween(0)) togetherWith fadeOut(tween(0))
            } else if (transition == NavDisplayTransition.Fade) {
                fadeIn(tween(Motion.Dur3, easing = Motion.EaseOut)) togetherWith
                    fadeOut(tween(Motion.Dur2, easing = Motion.EaseIn))
            } else {
                (slideInHorizontally(tween(Motion.Dur3, easing = Motion.EaseOut)) { it / 4 } +
                    fadeIn(tween(Motion.Dur3, easing = Motion.EaseOut))) togetherWith
                    (slideOutHorizontally(tween(Motion.Dur3, easing = Motion.EaseIn)) { -it / 6 } +
                        fadeOut(tween(Motion.Dur2, easing = Motion.EaseIn)))
            }
        },
        modifier = modifier.fillMaxSize(),
        label = "NavDisplay",
    ) { entry ->
        Box(Modifier.fillMaxSize()) {
            content(entry)
        }
    }
}
