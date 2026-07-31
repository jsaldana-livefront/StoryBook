package stories

import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.AppButton
import stories.components.ButtonVariant

fun buttonStories(): List<Story> {
    val textControl = TextControl(label = "Text", default = "Sign in")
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
                AppButton(
                    text = values[textControl],
                    enabled = values[enabledControl],
                    variant = values[variantControl],
                )
            },
        ),
        Story(
            name = "Filled",
            content = { AppButton(text = "Sign in", variant = ButtonVariant.Filled) },
        ),
        Story(
            name = "Filled disabled",
            content = { AppButton(text = "Sign in", enabled = false, variant = ButtonVariant.Filled) },
        ),
        Story(
            name = "Text",
            content = { AppButton(text = "Button", variant = ButtonVariant.Text) },
        ),
        Story(
            name = "Text disabled",
            content = { AppButton(text = "Button", enabled = false, variant = ButtonVariant.Text) },
        ),
        Story(
            name = "Icon",
            content = { AppButton(variant = ButtonVariant.Icon) },
        ),
        Story(
            name = "Icon disabled",
            content = { AppButton(enabled = false, variant = ButtonVariant.Icon) },
        ),
        Story(
            name = "Link",
            content = { AppButton(text = "Link", variant = ButtonVariant.Link) },
        ),
    )
}
