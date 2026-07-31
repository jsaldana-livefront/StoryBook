package stories

import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import stories.components.IconButtonShowcase
import stories.components.IconButtonVariant

fun iconButtonStories(): List<Story> {
    val enabledControl = BooleanControl(label = "Enabled", default = true)
    val variantControl = ChoiceControl(
        label = "Variant",
        default = IconButtonVariant.Standard,
        options = IconButtonVariant.entries,
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(enabledControl, variantControl),
            content = { values ->
                IconButtonShowcase(
                    enabled = values[enabledControl],
                    variant = values[variantControl],
                )
            },
        ),
        Story(name = "Standard", content = { IconButtonShowcase(variant = IconButtonVariant.Standard) }),
        Story(name = "Filled", content = { IconButtonShowcase(variant = IconButtonVariant.Filled) }),
        Story(name = "Filled tonal", content = { IconButtonShowcase(variant = IconButtonVariant.FilledTonal) }),
        Story(name = "Outlined", content = { IconButtonShowcase(variant = IconButtonVariant.Outlined) }),
        Story(name = "Disabled", content = { IconButtonShowcase(enabled = false) }),
    )
}
