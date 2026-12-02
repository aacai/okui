package zhiqiu.app.component

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.ContentUnavailableView
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text

fun LazyListScope.contentUnavailableViewSection() {
    item(key = "content-unavailable-view") {
        SmallTitle(text = "ContentUnavailableView")
        Card(modifier = Modifier.demoCard()) {
            ContentUnavailableView(
                title = "No Notes",
                description = "Notes you create will appear here.",
                icon = { Text("✎") },
                actions = { Button(text = "New Note", onClick = {}) },
            )
        }
    }
}
