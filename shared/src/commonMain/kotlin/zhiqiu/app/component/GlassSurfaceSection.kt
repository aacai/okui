package zhiqiu.app.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.GlassSurface
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.glassSurfaceSection() {
    item(key = "glassSurface") {
        SmallTitle(text = "GlassSurface")
        Card(modifier = Modifier.demoCard()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                GlassSurface(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Default · 半透明降级",
                        modifier = Modifier.padding(16.dp),
                        style = AppleWidgetsTheme.textStyles.body,
                    )
                }
                GlassSurface(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 8.dp,
                ) {
                    Text(
                        text = "Variant · cornerRadius = 8.dp",
                        modifier = Modifier.padding(16.dp),
                        style = AppleWidgetsTheme.textStyles.footnote,
                    )
                }
            }
        }
    }
}
