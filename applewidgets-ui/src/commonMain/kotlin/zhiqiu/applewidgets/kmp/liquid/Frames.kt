package zhiqiu.applewidgets.kmp.liquid

import androidx.compose.runtime.withFrameNanos

/** 替代 demo 的 expect/actual awaitFrame：跨端等到下一帧。 */
internal suspend fun awaitFrameCompat() {
    withFrameNanos { }
}
