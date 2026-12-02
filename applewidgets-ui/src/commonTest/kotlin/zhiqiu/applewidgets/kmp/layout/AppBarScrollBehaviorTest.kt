package zhiqiu.applewidgets.kmp.layout

import kotlin.test.Test
import kotlin.test.assertEquals

class AppBarScrollBehaviorTest {

    @Test
    fun startsExpanded() {
        assertEquals(0f, AppBarScrollBehavior().fraction)
    }

    @Test
    fun scrollClampsBetweenZeroAndOne() {
        val behavior = AppBarScrollBehavior()

        behavior.onScroll(2f)
        assertEquals(1f, behavior.fraction)

        behavior.onScroll(-5f)
        assertEquals(0f, behavior.fraction)
    }

    @Test
    fun resetReturnsToExpanded() {
        val behavior = AppBarScrollBehavior()
        behavior.onScroll(0.6f)

        behavior.reset()

        assertEquals(0f, behavior.fraction)
    }
}
