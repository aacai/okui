package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.layout.FloatingNavigationBar
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.floatingNavigationBarSection() {
    item(key = "floating-navigation-bar") {
        var selected by remember { mutableIntStateOf(0) }
        val items = remember { listOf("Home", "Search", "Profile") }

        SmallTitle(text = "FloatingNavigationBar")
        Card(modifier = Modifier.demoCard()) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "Selected: ${items[selected]}",
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                )
                FloatingNavigationBar(
                    onSelect = { selected = it },
                    items = items,
                    selectedIndex = selected,
                    modifier = Modifier.padding(top = 12.dp),
                )
            }
        }
    }
}
