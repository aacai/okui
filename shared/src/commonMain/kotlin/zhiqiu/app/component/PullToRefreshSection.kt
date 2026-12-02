package zhiqiu.app.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.PullToRefresh
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.pullToRefreshSection() {
    item(key = "pullToRefresh") {
        var refreshing by remember { mutableStateOf(false) }

        if (refreshing) {
            LaunchedEffect(Unit) {
                delay(1200)
                refreshing = false
            }
        }

        SmallTitle(text = "PullToRefresh")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "向下拖动触发刷新",
                    style = AppleWidgetsTheme.textStyles.footnote,
                    color = AppleWidgetsTheme.colorScheme.secondaryLabel,
                )
                PullToRefresh(
                    refreshing = refreshing,
                    onRefresh = { refreshing = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (refreshing) "刷新中…" else "内容区域",
                            style = AppleWidgetsTheme.textStyles.body,
                        )
                    }
                }
            }
        }
    }
}
