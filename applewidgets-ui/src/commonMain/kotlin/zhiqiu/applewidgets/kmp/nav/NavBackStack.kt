package zhiqiu.applewidgets.kmp.nav

import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateListOf

/**
 * 轻量返回栈：按入栈顺序保存 [NavEntry]，栈顶即当前页。
 *
 * 栈底（起始页）始终保留，因此 [currentEntry] 永不为 null；[clear] 的语义是“回退到起始页”。
 * 内部使用 SnapshotStateList，Compose 读取 [entries]/[currentEntry]/[canGoBack] 时可观察变更。
 */
@Stable
public class NavBackStack<T>(initial: NavEntry<T>) {
    private val stateEntries = mutableStateListOf(initial)

    /** 从栈底到栈顶的只读视图。 */
    public val entries: List<NavEntry<T>> get() = stateEntries

    /** 当前页（栈顶）。 */
    public val currentEntry: NavEntry<T> get() = stateEntries.last()

    public val size: Int get() = stateEntries.size

    /** 是否还有可回退的历史页。 */
    public val canGoBack: Boolean get() = stateEntries.size > 1

    /** 压入新页。 */
    public fun push(entry: NavEntry<T>) {
        stateEntries.add(entry)
    }

    /**
     * 弹出栈顶页，至少保留栈底。
     *
     * @return 是否真的弹出了一页。
     */
    public fun pop(): Boolean = if (canGoBack) {
        stateEntries.removeAt(stateEntries.lastIndex)
        true
    } else {
        false
    }

    /** 用 [entry] 替换栈顶页；栈空时（仅内部极端情况）直接入栈。 */
    public fun replace(entry: NavEntry<T>) {
        if (stateEntries.isEmpty()) {
            stateEntries.add(entry)
        } else {
            stateEntries[stateEntries.lastIndex] = entry
        }
    }

    /** 清空到起始页；已在起始页时为空操作。 */
    public fun clear() {
        if (stateEntries.size <= 1) return
        val root = stateEntries.first()
        stateEntries.clear()
        stateEntries.add(root)
    }
}
