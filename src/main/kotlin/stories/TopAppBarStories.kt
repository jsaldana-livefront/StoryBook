package stories

import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.TopAppBarShowcase
import stories.components.TopAppBarVariant

fun topAppBarStories(): List<Story> {
    val titleControl = TextControl(label = "Title", default = "Storybook")
    val variantControl = ChoiceControl(
        label = "Variant",
        default = TopAppBarVariant.Small,
        options = TopAppBarVariant.entries,
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(titleControl, variantControl),
            content = { values ->
                TopAppBarShowcase(variant = values[variantControl], title = values[titleControl])
            },
        ),
        Story(name = "Small", content = { TopAppBarShowcase(variant = TopAppBarVariant.Small) }),
        Story(name = "Center aligned", content = { TopAppBarShowcase(variant = TopAppBarVariant.CenterAligned) }),
        Story(name = "Medium", content = { TopAppBarShowcase(variant = TopAppBarVariant.Medium) }),
        Story(name = "Large", content = { TopAppBarShowcase(variant = TopAppBarVariant.Large) }),
    )
}
