package stories

import androidx.compose.material3.Switch
import storybook.BooleanControl
import storybook.Story

fun switchStories(): List<Story> {
    val checkedControl = BooleanControl(label = "Checked", default = true)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(checkedControl, enabledControl),
            content = { values ->
                Switch(
                    checked = values[checkedControl],
                    onCheckedChange = { values.set(checkedControl, it) },
                    enabled = values[enabledControl],
                )
            },
        ),
        Story(name = "On", content = { Switch(checked = true, onCheckedChange = {}) }),
        Story(name = "Off", content = { Switch(checked = false, onCheckedChange = {}) }),
        Story(name = "Disabled", content = { Switch(checked = true, onCheckedChange = {}, enabled = false) }),
    )
}
