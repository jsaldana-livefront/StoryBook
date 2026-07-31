package stories

import storybook.SliderControl
import storybook.Story
import storybook.TextControl
import stories.components.SampleCard

fun cardStories(): List<Story> {
    val titleControl = TextControl(label = "Title", default = "Card title")
    val bodyControl = TextControl(label = "Body", default = "Some supporting card content goes here.")
    val elevationControl = SliderControl(label = "Elevation", default = 2f, range = 0f..16f)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(titleControl, bodyControl, elevationControl),
            content = { values ->
                SampleCard(
                    title = values[titleControl],
                    body = values[bodyControl],
                    elevation = values[elevationControl],
                )
            },
        ),
        Story(
            name = "Basic",
            content = { SampleCard(title = "Basic card", body = "A simple card with default elevation.") },
        ),
        Story(
            name = "Elevated",
            content = { SampleCard(title = "Elevated card", body = "A card with higher elevation.", elevation = 12f) },
        ),
    )
}
