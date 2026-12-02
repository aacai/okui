package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.NavigationRail
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.layout.TabItem
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.navigationRailSection() {
    item(key = "navigationRail") {
        var selected by remember { mutableIntStateOf(0) }
        val tabs = remember {
            listOf(
                TabItem(title = "首页", icon = "⌂"),
                TabItem(title = "发现", icon = "⌕"),
                TabItem(title = "我的", icon = "☺"),
            )
        }

        SmallTitle(text = "NavigationRail")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.height(220.dp)) {
                NavigationRail(
                    tabs = tabs,
                    selectedIndex = selected,
                    onSelect = { selected = it },
                )
            }
        }
        Card(modifier = Modifier.demoCard()) {
            Text(
                text = "当前：${tabs[selected].title}",
                modifier = Modifier.padding(16.dp),
                style = AppleWidgetsTheme.textStyles.footnote,
            )
        }
    }
}
