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
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.overlay.CascadingListPopup
import zhiqiu.applewidgets.kmp.overlay.CascadingMenuItem

fun LazyListScope.cascadingListPopupSection() {
    item(key = "cascading-list-popup") {
        var expanded by remember { mutableStateOf(false) }
        val items = remember {
            listOf(
                CascadingMenuItem(
                    label = "Share",
                    children = listOf(
                        CascadingMenuItem("Copy link"),
                        CascadingMenuItem("AirDrop"),
                    ),
                ),
                CascadingMenuItem("Move to…", children = listOf(CascadingMenuItem("Archive"))),
                CascadingMenuItem("Delete"),
            )
        }

        SmallTitle(text = "CascadingListPopup")
        Card(modifier = Modifier.demoCard()) {
            Column(Modifier.padding(16.dp)) {
                Button(text = "Open menu", onClick = { expanded = true })
            }
        }
        CascadingListPopup(
            onDismissRequest = { expanded = false },
            items = items,
            expanded = expanded,
        )
    }
}
