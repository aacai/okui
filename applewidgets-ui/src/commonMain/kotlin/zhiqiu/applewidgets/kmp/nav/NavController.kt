package zhiqiu.applewidgets.kmp.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember

/**
 * [NavBackStack] 的薄封装：自身不持有状态，所有操作直接作用于 [backStack]。
 *
 * 也可不经控制器直接操作返回栈；控制器只是让 navigate/goBack 等语义更直观。
 */
@Stable
public class NavController<T>(
    public val backStack: NavBackStack<T>,
) {
    public val currentEntry: NavEntry<T> get() = backStack.currentEntry
    public val canGoBack: Boolean get() = backStack.canGoBack
    public val size: Int get() = backStack.size

    /** 压入一个完整条目。 */
    public fun navigate(entry: NavEntry<T>) {
        backStack.push(entry)
    }

    /** 以 [route] 与 [content] 构造条目后压入。 */
    public fun navigate(route: T, content: @Composable (T) -> Unit) {
        navigate(NavEntry(route, content))
    }

    /** 回退一页。 */
    public fun goBack(): Boolean = backStack.pop()

    /** 替换栈顶条目。 */
    public fun replace(entry: NavEntry<T>) {
        backStack.replace(entry)
    }

    /** 以 [route] 与 [content] 构造条目后替换栈顶。 */
    public fun replace(route: T, content: @Composable (T) -> Unit) {
        replace(NavEntry(route, content))
    }

    /** 回到起始页并清除历史。 */
    public fun clear() {
        backStack.clear()
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is NavController<*> && backStack === other.backStack)

    override fun hashCode(): Int = backStack.hashCode()
}

/**
 * 记住一个以 [startRoute] 为栈底的 [NavController]。
 *
 * 组合期间重建不会丢失导航状态；[startContent] 用于渲染栈底页面，调用方可在
 * [NavDisplay] 的 content 参数里统一提供渲染，也可以在此处只给起始页提供。
 */
@Composable
public fun <T> rememberNavController(
    startRoute: T,
    startContent: @Composable (T) -> Unit = {},
): NavController<T> = remember {
    NavController(NavBackStack(NavEntry(startRoute, startContent)))
}
