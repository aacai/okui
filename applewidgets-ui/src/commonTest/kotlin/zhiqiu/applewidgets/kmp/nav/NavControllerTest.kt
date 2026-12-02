package zhiqiu.applewidgets.kmp.nav

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class NavControllerTest {

    private fun controller(): NavController<String> =
        NavController(NavBackStack(NavEntry("home") { }))

    @Test
    fun navigatePushesRouteAndEnablesBack() {
        val nav = controller()

        nav.navigate("detail") { }

        assertEquals(2, nav.size)
        assertEquals("detail", nav.currentEntry.route)
        assertTrue(nav.canGoBack)
    }

    @Test
    fun navigateAcceptsPreparedEntry() {
        val nav = controller()
        val detail = NavEntry("detail") { }

        nav.navigate(detail)

        assertSame(detail, nav.currentEntry)
    }

    @Test
    fun goBackReturnsToPreviousEntry() {
        val nav = controller()
        nav.navigate("detail") { }

        assertTrue(nav.goBack())

        assertEquals("home", nav.currentEntry.route)
        assertFalse(nav.canGoBack)
    }

    @Test
    fun goBackAtRootIsNoOp() {
        val nav = controller()

        assertFalse(nav.goBack())

        assertEquals(1, nav.size)
        assertEquals("home", nav.currentEntry.route)
    }

    @Test
    fun replaceSwapsTopWithoutChangingDepth() {
        val nav = controller()
        nav.navigate("detail") { }

        nav.replace("edit") { }

        assertEquals(2, nav.size)
        assertEquals("edit", nav.currentEntry.route)
        assertEquals(listOf("home", "edit"), nav.backStack.entries.map { it.route })
    }

    @Test
    fun replaceAtRootKeepsSingleEntry() {
        val nav = controller()

        nav.replace("home2") { }

        assertEquals(1, nav.size)
        assertEquals("home2", nav.currentEntry.route)
    }

    @Test
    fun clearReturnsToStartRoute() {
        val nav = controller()
        nav.navigate("a") { }
        nav.navigate("b") { }

        nav.clear()

        assertEquals(1, nav.size)
        assertEquals("home", nav.currentEntry.route)
        assertFalse(nav.canGoBack)
    }

    @Test
    fun controllersSharingBackStackAreEqual() {
        val backStack = NavBackStack(NavEntry<String>("home") { })
        val first = NavController(backStack)
        val second = NavController(backStack)

        assertEquals(first, second)
        assertEquals(first.hashCode(), second.hashCode())
        assertSame(backStack, first.backStack)
    }
}
