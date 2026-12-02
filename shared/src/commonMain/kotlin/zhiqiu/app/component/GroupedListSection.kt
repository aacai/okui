package zhiqiu.app.component

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import zhiqiu.applewidgets.kmp.basic.BasicComponent
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.layout.GroupedDivider
import zhiqiu.applewidgets.kmp.layout.GroupedList
import zhiqiu.applewidgets.kmp.layout.GroupedSection

fun LazyListScope.groupedListSection() {
    item(key = "groupedList") {
        SmallTitle(text = "GroupedList / GroupedSection")
        Card(modifier = Modifier.demoCard()) {
            GroupedList {
                GroupedSection(
                    header = "默认态",
                    footer = "Inset grouped 风格",
                ) {
                    BasicComponent(title = "第一行", summary = "默认")
                    GroupedDivider()
                    BasicComponent(title = "第二行", summary = "变体")
                    GroupedDivider()
                    BasicComponent(title = "禁用行", summary = "enabled = false", enabled = false)
                }
                GroupedSection(header = "变体") {
                    BasicComponent(title = "无 footer 的分区")
                }
            }
        }
    }
}
