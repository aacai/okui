package zhiqiu.applewidgets.kmp.basic

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class WorkflowControlsTest {
    @Test
    fun paginationNavigatesAndDisablesThePreviousButtonAtTheStart() = runComposeUiTest {
        val page = mutableIntStateOf(1)
        setContent {
            Pagination(
                page = page.intValue,
                pageCount = 5,
                onPageChange = { page.intValue = it },
                previousLabel = "Previous",
                nextLabel = "Next",
            )
        }
        onNodeWithContentDescription("Previous").assertIsNotEnabled()
        onNodeWithContentDescription("Next").performClick()
        runOnIdle { assertEquals(2, page.intValue) }
        assertEquals(true, onNodeWithContentDescription("2").fetchSemanticsNode().config[SemanticsProperties.Selected])
    }

    @Test
    fun splitButtonKeepsActionsSeparateAndDisablesBothDuringLoading() = runComposeUiTest {
        val state = mutableStateOf(ButtonState.Idle)
        var primaryClicks = 0
        var secondaryClicks = 0
        setContent {
            SplitButton(
                onClick = { primaryClicks++ },
                onSecondaryClick = { secondaryClicks++ },
                secondaryLabel = "Options",
                state = state.value,
            ) { Text(text = "Export") }
        }
        onNodeWithText("Export").performClick()
        onNodeWithContentDescription("Options").performClick()
        runOnIdle {
            assertEquals(1, primaryClicks)
            assertEquals(1, secondaryClicks)
            state.value = ButtonState.Loading
        }
        onNodeWithText("Export").assertIsNotEnabled()
        onNodeWithContentDescription("Options").assertIsNotEnabled()
    }
}
