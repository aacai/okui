package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.Separator
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.separatorSection() {
    item(key = "separator") {
        SmallTitle(text = "Separator")
        Card(modifier = Modifier.demoCard()) {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = "Default · startIndent = 16.dp",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = AppleWidgetsTheme.textStyles.body,
                )
                Separator()
                Text(
                    text = "Variant · startIndent = 0.dp",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = AppleWidgetsTheme.textStyles.body,
                )
                Separator(startIndent = 0.dp)
                Text(
                    text = "Variant · accent color",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = AppleWidgetsTheme.textStyles.body,
                )
                Separator(color = AppleWidgetsTheme.colorScheme.accent)
            }
        }
    }
}
