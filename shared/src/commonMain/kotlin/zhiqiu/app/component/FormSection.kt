package zhiqiu.app.component

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.BasicComponent
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.layout.Form
import zhiqiu.applewidgets.kmp.layout.FormSection

fun LazyListScope.formSection() {
    item(key = "form") {
        SmallTitle(text = "Form / FormSection")
        Card(modifier = Modifier.demoCard()) {
            Form(modifier = Modifier.height(240.dp)) {
                FormSection(
                    header = "账户",
                    footer = "FormSection footer",
                ) {
                    BasicComponent(title = "名称", summary = "zhiqiu")
                    BasicComponent(title = "状态", summary = "默认态")
                    BasicComponent(title = "禁用", summary = "enabled = false", enabled = false)
                }
                FormSection(header = "通知") {
                    BasicComponent(title = "推送", summary = "已开启")
                }
            }
        }
    }
}
