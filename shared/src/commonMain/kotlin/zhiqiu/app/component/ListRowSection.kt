package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.ListRow
import zhiqiu.applewidgets.kmp.basic.NavigationListRow
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.SwitchListRow

@Suppress("DEPRECATION")
fun LazyListScope.listRowSection() {
    item(key = "listRow") {
        var checked by remember { mutableStateOf(true) }
        var disabledChecked by remember { mutableStateOf(false) }

        SmallTitle(text = "ListRow")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                ListRow(
                    title = "Default",
                    subtitle = "BasicComponent alias",
                )
                ListRow(
                    title = "Chevron",
                    subtitle = "showChevron = true",
                    showChevron = true,
                    onClick = {},
                )
                ListRow(
                    title = "Disabled",
                    subtitle = "enabled = false",
                    enabled = false,
                    onClick = {},
                )
                SwitchListRow(
                    title = "SwitchListRow",
                    checked = checked,
                    onCheckedChange = { checked = it },
                )
                SwitchListRow(
                    title = "Disabled",
                    checked = disabledChecked,
                    onCheckedChange = { disabledChecked = it },
                    enabled = false,
                )
                NavigationListRow(
                    title = "NavigationListRow",
                    subtitle = "value = 详情",
                    value = "详情",
                    onClick = {},
                )
                NavigationListRow(
                    title = "Disabled",
                    enabled = false,
                    onClick = {},
                )
            }
        }
    }
}
