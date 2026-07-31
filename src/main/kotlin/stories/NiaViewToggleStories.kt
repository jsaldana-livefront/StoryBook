package stories

import androidx.compose.material3.Text
import niadesignsystem.component.NiaViewToggleButton
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.Story

fun niaViewToggleStories(): List<Story> {
    val expandedControl = BooleanControl(label = "Expanded", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(expandedControl),
            content = { values ->
                NiaTheme {
                    NiaViewToggleButton(
                        expanded = values[expandedControl],
                        onExpandedChange = {},
                        compactText = { Text("Compact view") },
                        expandedText = { Text("Expanded view") },
                    )
                }
            },
        ),
        Story(
            name = "Compact",
            content = {
                NiaTheme {
                    NiaViewToggleButton(
                        expanded = false,
                        onExpandedChange = {},
                        compactText = { Text("Compact view") },
                        expandedText = { Text("Expanded view") },
                    )
                }
            },
        ),
    )
}
