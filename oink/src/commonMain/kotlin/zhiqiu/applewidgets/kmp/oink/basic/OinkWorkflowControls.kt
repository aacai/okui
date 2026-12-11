package zhiqiu.applewidgets.kmp.oink.basic

import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.basic.ButtonStyle
import zhiqiu.applewidgets.kmp.basic.Pagination
import zhiqiu.applewidgets.kmp.basic.PaginationColors
import zhiqiu.applewidgets.kmp.basic.PaginationDefaults
import zhiqiu.applewidgets.kmp.basic.SplitButton
import zhiqiu.applewidgets.kmp.basic.SplitButtonColors
import zhiqiu.applewidgets.kmp.basic.SplitButtonDefaults
import zhiqiu.applewidgets.kmp.basic.StepIndicator
import zhiqiu.applewidgets.kmp.basic.StepIndicatorColors
import zhiqiu.applewidgets.kmp.basic.StepIndicatorDefaults

@Composable
@NonRestartableComposable
fun OinkPagination(
    page: Int,
    pageCount: Int,
    onPageChange: (Int) -> Unit,
    previousLabel: String,
    nextLabel: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: PaginationColors = PaginationDefaults.colors(),
    pageLabel: (Int) -> String = Int::toString,
) = Pagination(
    page = page, pageCount = pageCount, onPageChange = onPageChange,
    previousLabel = previousLabel, nextLabel = nextLabel, modifier = modifier,
    enabled = enabled, colors = colors, pageLabel = pageLabel,
)

@Composable
@NonRestartableComposable
fun OinkStepIndicator(
    steps: List<String>,
    currentStep: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: StepIndicatorColors = StepIndicatorDefaults.colors(),
) = StepIndicator(
    steps = steps, currentStep = currentStep, modifier = modifier, enabled = enabled, colors = colors,
)

@Composable
@NonRestartableComposable
fun OinkSplitButton(
    onClick: () -> Unit,
    onSecondaryClick: () -> Unit,
    secondaryLabel: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    secondaryEnabled: Boolean = true,
    state: OinkButtonState = OinkButtonState.Idle,
    style: ButtonStyle = ButtonStyle.Filled,
    colors: SplitButtonColors = SplitButtonDefaults.colors(style),
    content: @Composable RowScope.() -> Unit,
) = SplitButton(
    onClick = onClick, onSecondaryClick = onSecondaryClick, secondaryLabel = secondaryLabel,
    modifier = modifier, enabled = enabled, secondaryEnabled = secondaryEnabled,
    state = state.toButtonState(), style = style, colors = colors, content = content,
)
