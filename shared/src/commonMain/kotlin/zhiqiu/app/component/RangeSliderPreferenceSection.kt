package zhiqiu.app.component

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import zhiqiu.applewidgets.kmp.basic.Card
import zhiqiu.applewidgets.kmp.basic.SmallTitle
import zhiqiu.applewidgets.kmp.preference.RangeSliderPreference

fun LazyListScope.rangeSliderPreferenceSection() {
    item(key = "range-slider-preference") {
        var range by remember { mutableStateOf(0.2f..0.8f) }
        val disabledRange = 0.3f..0.7f

        SmallTitle(text = "RangeSliderPreference")
        Card(modifier = Modifier.demoCard()) {
            RangeSliderPreference(
                onValueChange = { range = it },
                value = range,
                title = "Range",
                summary = "Drag to adjust",
            )
            RangeSliderPreference(
                onValueChange = {},
                value = disabledRange,
                title = "Disabled",
                enabled = false,
            )
        }
    }
}
