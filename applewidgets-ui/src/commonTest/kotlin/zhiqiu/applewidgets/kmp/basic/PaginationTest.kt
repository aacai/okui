package zhiqiu.applewidgets.kmp.basic

import kotlin.test.Test
import kotlin.test.assertEquals

class PaginationTest {
    @Test
    fun showsAllPagesWhenTheyFit() {
        assertEquals(listOf<Int?>(1, 2, 3), paginationWindow(page = 2, count = 3))
    }

    @Test
    fun keepsCurrentAndOuterPagesInLargeLists() {
        assertEquals(listOf<Int?>(1, 2, 3, 4, 5, null, 30), paginationWindow(page = 1, count = 30))
        assertEquals(listOf<Int?>(1, null, 14, 15, 16, null, 30), paginationWindow(page = 15, count = 30))
        assertEquals(listOf<Int?>(1, null, 26, 27, 28, 29, 30), paginationWindow(page = 30, count = 30))
    }
}
