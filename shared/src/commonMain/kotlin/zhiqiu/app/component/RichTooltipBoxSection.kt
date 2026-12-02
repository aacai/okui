package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.RichTooltipBox
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Tooltip

fun LazyListScope.richTooltipBoxSection() {
    item(key = "rich-tooltip-box") {
        SmallTitle(text = "RichTooltipBox")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.padding(16.dp)) {
                RichTooltipBox(
                    title = "同步完成",
                    message = "你的设置已同步到所有设备。",
                    actionLabel = "知道了",
                    onAction = {},
                )
                Spacer(Modifier.height(12.dp))
                Tooltip(text = "简短提示")
            }
        }
    }
}
