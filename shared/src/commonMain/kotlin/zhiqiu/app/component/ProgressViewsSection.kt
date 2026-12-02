package zhiqiu.app.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.ButtonStyle
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.CircularProgressView
import zhiqiu.applewidgets.kmp.basic.LinearProgressView
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.progressViewsSection() {
    item(key = "progressViews") {
        var progress by remember { mutableStateOf(0.45f) }

        SmallTitle(text = "LinearProgressView / CircularProgressView")
        Card(modifier = Modifier.demoCard()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                LinearProgressView(progress = progress)
                LinearProgressView(progress = 1f)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    CircularProgressView(progress = progress)
                    CircularProgressView(
                        progress = 1f,
                        size = 32.dp,
                        strokeWidth = 4.dp,
                    )
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        style = AppleWidgetsTheme.textStyles.footnote,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        text = "+",
                        onClick = { progress = (progress + 0.1f).coerceAtMost(1f) },
                        style = ButtonStyle.Tinted,
                    )
                    Button(
                        text = "−",
                        onClick = { progress = (progress - 0.1f).coerceAtLeast(0f) },
                        style = ButtonStyle.Bordered,
                    )
                    Button(
                        text = "Reset",
                        onClick = {},
                        enabled = false,
                        style = ButtonStyle.Plain,
                    )
                }
            }
        }
    }
}
