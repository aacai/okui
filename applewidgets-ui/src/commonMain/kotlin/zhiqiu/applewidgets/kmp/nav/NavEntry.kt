package zhiqiu.applewidgets.kmp.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable

/**
 * 返回栈中的一页：路由 + 该页的渲染内容。
 *
 * [content] 接收当前 [route]，因此同一渲染函数可复用于携带不同参数的路由。
 * 页面通过 [NavDisplay] 渲染；调用方一般无需直接调用 [Content]。
 */
@Immutable
public data class NavEntry<T>(
    public val route: T,
    public val content: @Composable (T) -> Unit,
) {
    /** 用当前 route 调用本页内容。 */
    @Composable
    public fun Content() {
        content(route)
    }
}
