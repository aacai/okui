package zhiqiu.applewidgets.kmp.basic

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull

class SnackbarHostStateTest {

    @Test
    fun showSetsCurrentSnackbar() {
        val state = SnackbarHostState()

        state.show(message = "已保存")

        assertEquals("已保存", state.currentSnackbar?.message)
        assertEquals(null, state.currentSnackbar?.actionLabel)
    }

    @Test
    fun showIncrementsId() {
        val state = SnackbarHostState()

        state.show("first")
        val firstId = state.currentSnackbar?.id
        state.show("second")

        assertNotEquals(firstId, state.currentSnackbar?.id)
        assertEquals("second", state.currentSnackbar?.message)
    }

    @Test
    fun dismissClearsCurrentSnackbar() {
        val state = SnackbarHostState()
        state.show("已保存", actionLabel = "撤销") {}

        state.dismiss()

        assertNull(state.currentSnackbar)
    }

    @Test
    fun actionCallbackIsStored() {
        val state = SnackbarHostState()
        var clicked = false

        state.show("已删除", actionLabel = "撤销") { clicked = true }
        state.currentSnackbar?.onAction?.invoke()

        assertEquals(true, clicked)
    }
}
