package zhiqiu.app.component

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.overlay.ListPopup
import zhiqiu.applewidgets.kmp.overlay.ListPopupItem
import zhiqiu.applewidgets.kmp.preference.ArrowPreference

fun LazyListScope.listPopupSection() {
    item(key = "listPopup") {
        var showPopup by remember { mutableStateOf(false) }

        SmallTitle(text = "ListPopup")
        Card(modifier = Modifier.demoCard()) {
            ArrowPreference(
                title = "显示 ListPopup",
                summary = "普通 / 破坏性条目",
                onClick = { showPopup = true },
            )
            ArrowPreference(
                title = "Disabled 行",
                summary = "enabled = false",
                enabled = false,
                onClick = {},
            )
        }

        if (showPopup) {
            ListPopup(
                items = listOf(
                    ListPopupItem(title = "复制链接"),
                    ListPopupItem(title = "分享"),
                    ListPopupItem(
                        title = "删除",
                        destructive = true,
                        onClick = {},
                    ),
                ),
                onDismissRequest = { showPopup = false },
            )
        }
    }
}
