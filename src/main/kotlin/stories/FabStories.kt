package stories

import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.FabShowcase
import stories.components.FabVariant

fun fabStories(): List<Story> {
    val variantControl = ChoiceControl(
        label = "Variant",
        default = FabVariant.Regular,
        options = FabVariant.entries,
    )
    val textControl = TextControl(label = "Text", default = "Create")

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(variantControl, textControl),
            content = { values ->
                FabShowcase(
                    variant = values[variantControl],
                    text = values[textControl],
                )
            },
        ),
        Story(name = "Regular", content = { FabShowcase(variant = FabVariant.Regular) }),
        Story(name = "Small", content = { FabShowcase(variant = FabVariant.Small) }),
        Story(name = "Large", content = { FabShowcase(variant = FabVariant.Large) }),
        Story(name = "Extended", content = { FabShowcase(variant = FabVariant.Extended, text = "Create") }),
    )
}
