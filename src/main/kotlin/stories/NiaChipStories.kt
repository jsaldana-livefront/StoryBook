package stories

import androidx.compose.material3.Text
import niadesignsystem.component.NiaFilterChip
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.Story
import storybook.TextControl

fun niaChipStories(): List<Story> {
    val labelControl = TextControl(label = "Label", default = "Chip")
    val selectedControl = BooleanControl(label = "Selected", default = true)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(labelControl, selectedControl, enabledControl),
            content = { values ->
                NiaTheme {
                    NiaFilterChip(
                        selected = values[selectedControl],
                        onSelectedChange = {},
                        enabled = values[enabledControl],
                    ) {
                        Text(values[labelControl])
                    }
                }
            },
        ),
        Story(
            name = "Unselected",
            content = {
                NiaTheme {
                    NiaFilterChip(selected = false, onSelectedChange = {}) { Text("Chip") }
                }
            },
        ),
        Story(
            name = "Disabled",
            content = {
                NiaTheme {
                    NiaFilterChip(selected = true, onSelectedChange = {}, enabled = false) { Text("Chip") }
                }
            },
        ),
    )
}
