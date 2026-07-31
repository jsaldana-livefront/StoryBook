package stories

import storybook.BooleanControl
import storybook.Story
import storybook.TextControl
import stories.components.AppTab

fun tabStories(): List<Story> {
    val textControl = TextControl(label = "Text", default = "Tab")
    val selectedControl = BooleanControl(label = "Selected", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(textControl, selectedControl),
            content = { values ->
                AppTab(
                    text = values[textControl],
                    selected = values[selectedControl],
                )
            },
        ),
        Story(
            name = "Selected",
            content = { AppTab(text = "Tab", selected = true) },
        ),
        Story(
            name = "Unselected",
            content = { AppTab(text = "Tab", selected = false) },
        ),
    )
}
