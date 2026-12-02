package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.ScrollBar
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.scrollBarSection() {
    item(key = "scroll-bar") {
        var fraction by remember { mutableFloatStateOf(0.2f) }

        SmallTitle(text = "ScrollBar")
        Card(modifier = Modifier.demoCard()) {
            Row(modifier = Modifier.height(160.dp).padding(16.dp)) {
                ScrollBar(
                    onFractionChange = { fraction = it },
                    fraction = fraction,
                    modifier = Modifier.fillMaxHeight().width(10.dp),
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = "fraction = ${fraction.toString().take(4)}",
                        style = AppleWidgetsTheme.textStyles.footnote,
                        color = AppleWidgetsTheme.colorScheme.label,
                    )
                    Text(
                        text = "Drag the track to scroll",
                        style = AppleWidgetsTheme.textStyles.caption1,
                        color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                    )
                }
            }
        }
    }
}
