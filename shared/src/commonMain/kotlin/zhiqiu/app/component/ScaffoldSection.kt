package zhiqiu.app.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.layout.NavigationBar
import zhiqiu.applewidgets.kmp.layout.Scaffold
import zhiqiu.applewidgets.kmp.layout.ScaffoldOverlayHost
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.scaffoldSection() {
    item(key = "scaffold") {
        var showOverlay by remember { mutableStateOf(false) }

        SmallTitle(text = "Scaffold / ScaffoldOverlayHost")
        Card(modifier = Modifier.demoCard()) {
            ScaffoldOverlayHost(
                modifier = Modifier.height(260.dp),
                overlay = {
                    if (showOverlay) {
                        Card(modifier = Modifier.padding(horizontal = 32.dp)) {
                            Text(
                                text = "Overlay 内容",
                                modifier = Modifier.padding(16.dp),
                                style = AppleWidgetsTheme.textStyles.headline,
                            )
                        }
                    }
                },
            ) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        NavigationBar(title = "Scaffold")
                    },
                    bottomBar = {
                        Button(
                            text = "切换 Overlay",
                            onClick = { showOverlay = !showOverlay },
                            modifier = Modifier.padding(12.dp),
                            style = ButtonStyle.Filled,
                        )
                    },
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Scaffold 内容区",
                            style = AppleWidgetsTheme.textStyles.body,
                        )
                    }
                }
            }
        }
    }
}
