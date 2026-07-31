package stories

import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.ButtonVariant
import stories.components.SampleButton

fun buttonStories(): List<Story> {
    val textControl = TextControl(label = "Text", default = "Click me")
    val enabledControl = BooleanControl(label = "Enabled", default = true)
    val variantControl = ChoiceControl(
        label = "Variant",
        default = ButtonVariant.Filled,
        options = ButtonVariant.entries,
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(textControl, enabledControl, variantControl),
            content = { values ->
                SampleButton(
                    text = values[textControl],
                    enabled = values[enabledControl],
                    variant = values[variantControl],
                )
            },
        ),
        Story(
            name = "Disabled",
            content = { SampleButton(text = "Disabled", enabled = false) },
        ),
        Story(
            name = "Outlined",
            content = { SampleButton(text = "Outlined", variant = ButtonVariant.Outlined) },
        ),
        Story(
            name = "Text",
            content = { SampleButton(text = "Text button", variant = ButtonVariant.Text) },
        ),
    )
}
