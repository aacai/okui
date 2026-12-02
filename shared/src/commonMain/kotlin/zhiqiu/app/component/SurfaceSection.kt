package zhiqiu.app.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Surface
import zhiqiu.applewidgets.kmp.basic.SurfaceDefaults
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.surfaceSection() {
    item(key = "surface") {
        SmallTitle(text = "Surface")
        Card(modifier = Modifier.demoCard()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Default · RectangleShape",
                        modifier = Modifier.padding(12.dp),
                        style = AppleWidgetsTheme.textStyles.body,
                    )
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text(
                        text = "Variant · RoundedCornerShape(12.dp)",
                        modifier = Modifier.padding(12.dp),
                        style = AppleWidgetsTheme.textStyles.body,
                    )
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = SurfaceDefaults.surfaceColors(
                        containerColor = AppleWidgetsTheme.colorScheme.accent,
                        contentColor = AppleWidgetsTheme.colorScheme.onAccent,
                    ),
                ) {
                    Text(
                        text = "Variant · 自定义颜色",
                        modifier = Modifier.padding(12.dp),
                        style = AppleWidgetsTheme.textStyles.body,
                    )
                }
            }
        }
    }
}
