package stories

import androidx.compose.material3.Checkbox
import storybook.BooleanControl
import storybook.Story

fun checkboxStories(): List<Story> {
    val checkedControl = BooleanControl(label = "Checked", default = true)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(checkedControl, enabledControl),
            content = { values ->
                Checkbox(
                    checked = values[checkedControl],
                    onCheckedChange = { values.set(checkedControl, it) },
                    enabled = values[enabledControl],
                )
            },
        ),
        Story(name = "Checked", content = { Checkbox(checked = true, onCheckedChange = {}) }),
        Story(name = "Unchecked", content = { Checkbox(checked = false, onCheckedChange = {}) }),
        Story(name = "Disabled", content = { Checkbox(checked = true, onCheckedChange = {}, enabled = false) }),
    )
}
