package stories

import androidx.compose.material3.Slider
import storybook.BooleanControl
import storybook.SliderControl
import storybook.Story

fun sliderStories(): List<Story> {
    val valueControl = SliderControl(label = "Value", default = 0.5f, range = 0f..1f)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(valueControl, enabledControl),
            content = { values ->
                Slider(
                    value = values[valueControl],
                    onValueChange = { values.set(valueControl, it) },
                    enabled = values[enabledControl],
                )
            },
        ),
        Story(name = "Default", content = { Slider(value = 0.5f, onValueChange = {}) }),
        Story(name = "Disabled", content = { Slider(value = 0.5f, onValueChange = {}, enabled = false) }),
    )
}
