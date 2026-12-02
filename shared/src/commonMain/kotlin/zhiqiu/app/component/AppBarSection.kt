package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.layout.SmallTopAppBar
import zhiqiu.applewidgets.kmp.layout.TopAppBar
import zhiqiu.applewidgets.kmp.layout.rememberAppBarScrollBehavior
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.appBarSection() {
    item(key = "app-bar") {
        val behavior = rememberAppBarScrollBehavior()

        SmallTitle(text = "TopAppBar / SmallTopAppBar")
        Card(modifier = Modifier.demoCard()) {
            Column(Modifier.padding(12.dp)) {
                TopAppBar(
                    title = "Photos",
                    scrollBehavior = behavior,
                    navigationIcon = { Text("<") },
                    actions = { Text("+") },
                )
                Text(
                    text = "fraction = ${behavior.fraction}",
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
                Button(text = "Collapse", onClick = { behavior.onScroll(0.5f) })
                Button(text = "Expand", onClick = { behavior.onScroll(-0.5f) })
                SmallTopAppBar(
                    title = "Compact",
                    modifier = Modifier.padding(top = 12.dp),
                )
            }
        }
    }
}
