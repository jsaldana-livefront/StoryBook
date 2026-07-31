package stories

import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.ChipShowcase
import stories.components.ChipVariant

fun chipStories(): List<Story> {
    val variantControl = ChoiceControl(label = "Variant", default = ChipVariant.Assist, options = ChipVariant.entries)
    val labelControl = TextControl(label = "Label", default = "Chip")
    val selectedControl = BooleanControl(label = "Selected", default = false)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(variantControl, labelControl, selectedControl),
            content = { values ->
                ChipShowcase(
                    variant = values[variantControl],
                    label = values[labelControl],
                    selected = values[selectedControl],
                )
            },
        ),
        Story(name = "Assist", content = { ChipShowcase(variant = ChipVariant.Assist, label = "Assist") }),
        Story(
            name = "Filter",
            content = { ChipShowcase(variant = ChipVariant.Filter, label = "Filter", selected = true) },
        ),
        Story(
            name = "Input",
            content = { ChipShowcase(variant = ChipVariant.Input, label = "Input", selected = true) },
        ),
        Story(
            name = "Suggestion",
            content = { ChipShowcase(variant = ChipVariant.Suggestion, label = "Suggestion") },
        ),
    )
}
