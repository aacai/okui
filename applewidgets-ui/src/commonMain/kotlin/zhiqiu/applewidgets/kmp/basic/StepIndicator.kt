package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** A read-only sequence. [currentStep] is zero-based; pass the step count once all steps are complete. */
@Composable
fun StepIndicator(
    steps: List<String>,
    currentStep: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: StepIndicatorColors = StepIndicatorDefaults.colors(),
) {
    require(currentStep in 0..steps.size)
    if (steps.isEmpty()) return
    val theme = AppleWidgetsTheme.componentStyles
    Row(
        modifier = modifier.fillMaxWidth().semantics {
            progressBarRangeInfo = ProgressBarRangeInfo(currentStep.toFloat(), 0f..steps.size.toFloat())
        },
        horizontalArrangement = Arrangement.spacedBy(StepIndicatorDefaults.Spacing),
    ) {
        steps.forEachIndexed { index, label ->
            val completed = index < currentStep
            val active = index == currentStep
            Column(
                modifier = Modifier.weight(1f).semantics(mergeDescendants = true) {
                    selected = active
                },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(StepIndicatorDefaults.Spacing),
            ) {
                Box(
                    modifier = Modifier.size(theme.controlMinHeight)
                        .background(
                            when {
                                enabled && active -> colors.activeContainer
                                enabled && completed -> colors.doneContainer
                                else -> colors.pendingContainer
                            },
                            theme.chipShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = if (completed) "✓" else (index + 1).toString(),
                        color = if (enabled && active) colors.activeContent else if (enabled && completed) colors.doneContent else colors.muted,
                        modifier = Modifier.semantics { hideFromAccessibility() },
                    )
                }
                Text(
                    text = label,
                    color = if (enabled && (active || completed)) colors.label else colors.muted,
                    style = AppleWidgetsTheme.textStyles.footnote,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

object StepIndicatorDefaults {
    val Spacing = 6.dp

    @Composable
    fun colors(): StepIndicatorColors {
        val theme = AppleWidgetsTheme.colorScheme
        val button = ButtonDefaults.colors(ButtonStyle.Filled)
        return StepIndicatorColors(
            activeContainer = button.containerColor,
            activeContent = button.contentColor,
            doneContainer = theme.accent.copy(alpha = 0.14f),
            doneContent = theme.accent,
            pendingContainer = theme.fill,
            label = theme.label,
            muted = theme.secondaryLabel,
        )
    }
}

@Immutable
data class StepIndicatorColors(
    val activeContainer: Color,
    val activeContent: Color,
    val doneContainer: Color,
    val doneContent: Color,
    val pendingContainer: Color,
    val label: Color,
    val muted: Color,
)
