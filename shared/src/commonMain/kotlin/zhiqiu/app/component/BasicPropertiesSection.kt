package zhiqiu.app.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import zhiqiu.applewidgets.kmp.basic.Badge
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.Checkbox
import zhiqiu.applewidgets.kmp.basic.CheckboxDefaults
import zhiqiu.applewidgets.kmp.basic.IconButton
import zhiqiu.applewidgets.kmp.basic.IconButtonDefaults
import zhiqiu.applewidgets.kmp.basic.LinearProgressView
import zhiqiu.applewidgets.kmp.basic.ProgressIndicatorDefaults
import zhiqiu.applewidgets.kmp.basic.ProgressView
import zhiqiu.applewidgets.kmp.basic.Separator
import zhiqiu.applewidgets.kmp.basic.Slider
import zhiqiu.applewidgets.kmp.basic.SliderDefaults
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.basic.Stepper
import zhiqiu.applewidgets.kmp.basic.TabRow
import zhiqiu.applewidgets.kmp.basic.Text
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

fun LazyListScope.basicPropertiesSection() {
    item(key = "basic-properties") {
        var sliderValue by remember { mutableFloatStateOf(0.4f) }
        var finishCount by remember { mutableIntStateOf(0) }
        var stepValue by remember { mutableIntStateOf(10) }
        var checked by remember { mutableStateOf(true) }
        var tab by remember { mutableIntStateOf(0) }
        val accent = AppleWidgetsTheme.colorScheme.accent

        SmallTitle(text = "Basic Properties")
        Card(modifier = Modifier.demoCard()) {
            Column(Modifier.padding(16.dp)) {
                IconButton(
                    onClick = {},
                    colors = IconButtonDefaults.colors(contentColor = accent),
                    shape = RoundedCornerShape(8.dp),
                ) { Text("★") }

                Slider(
                    value = sliderValue,
                    onValueChange = { sliderValue = it },
                    steps = 4,
                    onValueChangeFinished = { finishCount++ },
                    colors = SliderDefaults.colors(activeTrackColor = accent),
                )
                Text(text = "finished = $finishCount")

                ProgressView(colors = ProgressIndicatorDefaults.colors(indicatorColor = accent))
                LinearProgressView(
                    progress = sliderValue,
                    colors = ProgressIndicatorDefaults.colors(indicatorColor = accent),
                )

                Card(onClick = { finishCount++ }, modifier = Modifier.padding(vertical = 8.dp)) {
                    Text(text = "Clickable card")
                }
                Badge(count = 3, contentColor = accent)
                Separator(thickness = 2.dp)
                Stepper(value = stepValue, onValueChange = { stepValue = it }, step = 5)
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = CheckboxDefaults.colors(checkedContainerColor = accent),
                )
                TabRow(
                    tabs = listOf("A", "B"),
                    selectedIndex = tab,
                    onSelect = { tab = it },
                    enabled = false,
                )
            }
        }
    }
}
