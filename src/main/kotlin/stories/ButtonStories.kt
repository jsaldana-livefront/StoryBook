package stories

import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.ButtonShowcase
import stories.components.ButtonVariant

fun buttonStories(): List<Story> {
    val textControl = TextControl(label = "Text", default = "Button")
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
                ButtonShowcase(
                    text = values[textControl],
                    enabled = values[enabledControl],
                    variant = values[variantControl],
                )
            },
        ),
        Story(name = "Filled", content = { ButtonShowcase(text = "Filled", variant = ButtonVariant.Filled) }),
        Story(name = "Elevated", content = { ButtonShowcase(text = "Elevated", variant = ButtonVariant.Elevated) }),
        Story(
            name = "Filled tonal",
            content = { ButtonShowcase(text = "Filled tonal", variant = ButtonVariant.FilledTonal) },
        ),
        Story(name = "Outlined", content = { ButtonShowcase(text = "Outlined", variant = ButtonVariant.Outlined) }),
        Story(name = "Text", content = { ButtonShowcase(text = "Text", variant = ButtonVariant.Text) }),
        Story(name = "Disabled", content = { ButtonShowcase(text = "Disabled", enabled = false) }),
    )
}
