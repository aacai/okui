package zhiqiu.app.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.SnackbarHost
import zhiqiu.applewidgets.kmp.basic.rememberSnackbarHostState

fun LazyListScope.snackbarHostSection() {
    item(key = "snackbar-host") {
        val state = rememberSnackbarHostState()

        SmallTitle(text = "SnackbarHost")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Button(
                    text = "Show snackbar",
                    onClick = { state.show(message = "已保存", actionLabel = "撤销") {} },
                )
                Box(modifier = Modifier.fillMaxWidth().height(150.dp)) {
                    SnackbarHost(state = state, modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
