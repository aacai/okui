package zhiqiu.applewidgets.kmp.nav

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class NavBackStackTest {

    private fun entry(route: String): NavEntry<String> = NavEntry(route) { }

    private fun stack(vararg routes: String): NavBackStack<String> {
        val result = NavBackStack(entry(routes.first()))
        routes.drop(1).forEach { result.push(entry(it)) }
        return result
    }

    @Test
    fun startsWithOnlyRootAndCannotGoBack() {
        val backStack = stack("home")

        assertEquals(1, backStack.size)
        assertEquals("home", backStack.currentEntry.route)
        assertFalse(backStack.canGoBack)
        assertEquals(listOf("home"), backStack.entries.map { it.route })
    }

    @Test
    fun pushAddsEntryOnTop() {
        val backStack = stack("home")

        backStack.push(entry("detail"))

        assertEquals(2, backStack.size)
        assertEquals("detail", backStack.currentEntry.route)
        assertTrue(backStack.canGoBack)
        assertEquals(listOf("home", "detail"), backStack.entries.map { it.route })
    }

    @Test
    fun popRemovesTopAndReportsSuccess() {
        val backStack = stack("home", "detail")

        assertTrue(backStack.pop())

        assertEquals(1, backStack.size)
        assertEquals("home", backStack.currentEntry.route)
        assertFalse(backStack.canGoBack)
    }

    @Test
    fun popAtRootReturnsFalseAndKeepsRoot() {
        val root = entry("home")
        val backStack = NavBackStack(root)

        assertFalse(backStack.pop())

        assertSame(root, backStack.currentEntry)
        assertEquals(1, backStack.size)
    }

    @Test
    fun replaceKeepsStackDepth() {
        val backStack = stack("home", "detail")

        backStack.replace(entry("edit"))

        assertEquals(2, backStack.size)
        assertEquals("edit", backStack.currentEntry.route)
        assertEquals(listOf("home", "edit"), backStack.entries.map { it.route })
    }

    @Test
    fun replaceOnRootDoesNotGrowStack() {
        val backStack = stack("home")

        backStack.replace(entry("home2"))

        assertEquals(1, backStack.size)
        assertEquals("home2", backStack.currentEntry.route)
        assertFalse(backStack.canGoBack)
    }

    @Test
    fun clearReturnsToRootAndDropsHistory() {
        val backStack = stack("home", "a", "b")

        backStack.clear()

        assertEquals(1, backStack.size)
        assertEquals("home", backStack.currentEntry.route)
        assertFalse(backStack.canGoBack)
        assertFalse(backStack.pop())
    }

    @Test
    fun clearAtRootIsNoOp() {
        val root = entry("home")
        val backStack = NavBackStack(root)

        backStack.clear()

        assertSame(root, backStack.currentEntry)
        assertEquals(1, backStack.size)
    }

    @Test
    fun multiplePushPopPreservesOrder() {
        val backStack = stack("home")

        backStack.push(entry("a"))
        backStack.push(entry("b"))
        backStack.push(entry("c"))
        assertEquals(listOf("home", "a", "b", "c"), backStack.entries.map { it.route })

        backStack.pop()
        backStack.pop()
        assertEquals(listOf("home", "a"), backStack.entries.map { it.route })
        assertEquals("a", backStack.currentEntry.route)
    }
}
