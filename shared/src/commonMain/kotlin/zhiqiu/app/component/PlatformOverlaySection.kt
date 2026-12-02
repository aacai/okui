package zhiqiu.app.component

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.overlay.PlatformAnchoredPopup
import zhiqiu.applewidgets.kmp.overlay.PlatformDialogOverlay
import zhiqiu.applewidgets.kmp.preference.ArrowPreference
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.platformOverlaySection() {
    item(key = "platformOverlay") {
        var showDialog by remember { mutableStateOf(false) }
        var showPopup by remember { mutableStateOf(false) }

        SmallTitle(text = "PlatformOverlay")
        Card(modifier = Modifier.demoCard()) {
            ArrowPreference(
                title = "PlatformDialogOverlay",
                summary = "无 window overlay 时退化为全屏遮罩",
                onClick = { showDialog = true },
            )
            ArrowPreference(
                title = "PlatformAnchoredPopup",
                summary = "锚定弹出，降级为居中浮层",
                onClick = { showPopup = true },
            )
        }

        if (showDialog) {
            PlatformDialogOverlay(onDismissRequest = { showDialog = false }) {
                Card(modifier = Modifier.padding(horizontal = 32.dp)) {
                    Text(
                        text = "PlatformDialogOverlay",
                        modifier = Modifier.padding(20.dp),
                        style = AppleWidgetsTheme.textStyles.headline,
                    )
                }
            }
        }
        if (showPopup) {
            PlatformAnchoredPopup(onDismissRequest = { showPopup = false }) {
                Card(modifier = Modifier.padding(horizontal = 32.dp)) {
                    Text(
                        text = "PlatformAnchoredPopup",
                        modifier = Modifier.padding(20.dp),
                        style = AppleWidgetsTheme.textStyles.headline,
                    )
                }
            }
        }
    }
}
