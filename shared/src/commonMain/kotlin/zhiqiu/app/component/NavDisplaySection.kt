package zhiqiu.app.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Button
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.nav.NavDisplay
import zhiqiu.applewidgets.kmp.nav.rememberNavController
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.navDisplaySection() {
    item(key = "nav-display") {
        val controller = rememberNavController(startRoute = "Home") { route ->
            Text(
                text = "Start: $route",
                color = AppleWidgetsTheme.colorScheme.label,
            )
        }

        SmallTitle(text = "NavDisplay")
        Card(modifier = Modifier.demoCard()) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "Stack: ${controller.size} · ${controller.currentEntry.route}",
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                )
                Button(
                    text = "Push Detail",
                    onClick = {
                        controller.navigate(route = "Detail") { route ->
                            Text(
                                text = "Detail: $route",
                                color = AppleWidgetsTheme.colorScheme.label,
                            )
                        }
                    },
                )
                Button(
                    text = "Back",
                    enabled = controller.canGoBack,
                    onClick = { controller.goBack() },
                )
                Box(Modifier.height(160.dp).padding(top = 12.dp)) {
                    NavDisplay(controller = controller)
                }
            }
        }
    }
}
