package zhiqiu.app.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.oink.basic.OinkButton
import zhiqiu.applewidgets.kmp.oink.basic.OinkButtonState
import zhiqiu.applewidgets.kmp.oink.basic.OinkButtonVariant
import zhiqiu.applewidgets.kmp.oink.basic.OinkPagination
import zhiqiu.applewidgets.kmp.oink.basic.OinkSplitButton
import zhiqiu.applewidgets.kmp.oink.basic.OinkStepIndicator
import zhiqiu.applewidgets.kmp.oink.basic.OinkText

fun LazyListScope.workflowControlsSections() {
    item(key = "pagination") {
        SmallTitle(text = "Pagination")
        Card(modifier = Modifier.fillMaxWidth().demoCard()) { PaginationDemo() }
    }
    item(key = "stepIndicator") {
        SmallTitle(text = "Step indicator")
        Card(modifier = Modifier.fillMaxWidth().demoCard()) { StepIndicatorDemo() }
    }
    item(key = "splitButton") {
        SmallTitle(text = "Split button")
        Card(modifier = Modifier.fillMaxWidth().demoCard()) { SplitButtonDemo() }
    }
}

@Composable
internal fun PaginationDemo() {
    var page by remember { mutableIntStateOf(5) }
    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OinkPagination(page = page, pageCount = 20, onPageChange = { page = it }, previousLabel = "Previous page", nextLabel = "Next page")
        OinkText(text = "Page $page of 20")
        OinkPagination(page = 1, pageCount = 3, onPageChange = {}, previousLabel = "Previous page", nextLabel = "Next page", enabled = false)
    }
}

@Composable
internal fun StepIndicatorDemo() {
    var step by remember { mutableIntStateOf(0) }
    val steps = listOf("Select", "Review", "Finish")
    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OinkStepIndicator(steps = steps, currentStep = step)
        OinkButton(text = if (step == steps.size) "Start again" else "Next step",
            onClick = { step = (step + 1) % (steps.size + 1) }, variant = OinkButtonVariant.Soft)
        OinkStepIndicator(steps = steps, currentStep = 1, enabled = false)
    }
}

@Composable
internal fun SplitButtonDemo() {
    var loading by remember { mutableStateOf(false) }
    var format by remember { mutableStateOf("PDF") }
    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OinkSplitButton(
                onClick = { loading = true },
                onSecondaryClick = { format = if (format == "PDF") "PNG" else "PDF" },
                secondaryLabel = "Switch export format",
                state = if (loading) OinkButtonState.Loading else OinkButtonState.Idle,
            ) { Text(text = "Export $format") }
            if (loading) OinkButton(text = "Finish", onClick = { loading = false })
        }
        OinkSplitButton(onClick = {}, onSecondaryClick = {}, secondaryLabel = "Export options", enabled = false) {
            Text(text = "Export")
        }
    }
}
