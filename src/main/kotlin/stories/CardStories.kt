package stories

import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.CardShowcase
import stories.components.CardVariant

fun cardStories(): List<Story> {
    val variantControl = ChoiceControl(
        label = "Variant",
        default = CardVariant.Elevated,
        options = CardVariant.entries,
    )
    val titleControl = TextControl(label = "Title", default = "Card title")
    val bodyControl = TextControl(label = "Body", default = "Supporting text for this card.")

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(variantControl, titleControl, bodyControl),
            content = { values ->
                CardShowcase(
                    variant = values[variantControl],
                    title = values[titleControl],
                    body = values[bodyControl],
                )
            },
        ),
        Story(name = "Elevated", content = { CardShowcase(variant = CardVariant.Elevated) }),
        Story(name = "Filled", content = { CardShowcase(variant = CardVariant.Filled) }),
        Story(name = "Outlined", content = { CardShowcase(variant = CardVariant.Outlined) }),
    )
}
