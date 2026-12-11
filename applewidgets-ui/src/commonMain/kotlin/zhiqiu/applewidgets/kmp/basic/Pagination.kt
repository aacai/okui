package zhiqiu.applewidgets.kmp.basic

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

/** A one-based page navigator. The caller owns the selected page and loads its content. */
@Composable
fun Pagination(
    page: Int,
    pageCount: Int,
    onPageChange: (Int) -> Unit,
    previousLabel: String,
    nextLabel: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: PaginationColors = PaginationDefaults.colors(),
    pageLabel: (Int) -> String = Int::toString,
) {
    require(pageCount >= 0)
    if (pageCount <= 1) return
    require(page in 1..pageCount)
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(PaginationDefaults.Spacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PageButton("‹", previousLabel, enabled && page > 1, false, colors) { onPageChange(page - 1) }
        for (number in paginationWindow(page, pageCount)) {
            if (number == null) {
                Text(
                    text = "…",
                    color = colors.gap,
                    modifier = Modifier.semantics { hideFromAccessibility() },
                )
            } else {
                PageButton(number.toString(), pageLabel(number), enabled, number == page, colors) {
                    if (number != page) onPageChange(number)
                }
            }
        }
        PageButton("›", nextLabel, enabled && page < pageCount, false, colors) { onPageChange(page + 1) }
    }
}

@Composable
private fun PageButton(
    text: String, label: String, enabled: Boolean, current: Boolean, colors: PaginationColors, onClick: () -> Unit,
) {
    val size = AppleWidgetsTheme.componentStyles.controlMinHeight
    Button(
        onClick = onClick,
        modifier = Modifier.semantics {
            contentDescription = label
            if (current) selected = true
        },
        enabled = enabled,
        minWidth = size,
        minHeight = size,
        shape = AppleWidgetsTheme.componentStyles.controlShape,
        colors = if (current) colors.current else colors.page,
        insideMargin = PaginationDefaults.InsideMargin,
    ) {
        Text(text = text, modifier = Modifier.semantics { hideFromAccessibility() })
    }
}

internal fun paginationWindow(page: Int, count: Int): List<Int?> {
    if (count <= 7) return (1..count).toList()
    return when {
        page <= 4 -> listOf(1, 2, 3, 4, 5, null, count)
        page >= count - 3 -> listOf(1, null, count - 4, count - 3, count - 2, count - 1, count)
        else -> listOf(1, null, page - 1, page, page + 1, null, count)
    }
}

object PaginationDefaults {
    val Spacing = 4.dp
    val InsideMargin = PaddingValues(horizontal = 7.dp)

    @Composable
    fun colors() = PaginationColors(
        page = ButtonDefaults.colors(ButtonStyle.Neutral),
        current = ButtonDefaults.colors(ButtonStyle.Filled),
        gap = AppleWidgetsTheme.colorScheme.secondaryLabel,
    )
}

@Immutable
data class PaginationColors(val page: ButtonColors, val current: ButtonColors, val gap: Color)
