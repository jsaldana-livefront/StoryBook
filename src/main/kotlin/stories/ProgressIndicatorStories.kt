package stories

import storybook.ChoiceControl
import storybook.SliderControl
import storybook.Story
import stories.components.ProgressIndicatorShowcase
import stories.components.ProgressIndicatorVariant

fun progressIndicatorStories(): List<Story> {
    val variantControl = ChoiceControl(
        label = "Variant",
        default = ProgressIndicatorVariant.Linear,
        options = ProgressIndicatorVariant.entries,
    )
    val progressControl = SliderControl(label = "Progress", default = 0.6f, range = 0f..1f)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(variantControl, progressControl),
            content = { values ->
                ProgressIndicatorShowcase(
                    variant = values[variantControl],
                    progress = values[progressControl],
                )
            },
        ),
        Story(
            name = "Linear",
            content = { ProgressIndicatorShowcase(variant = ProgressIndicatorVariant.Linear, progress = 0.6f) },
        ),
        Story(
            name = "Linear indeterminate",
            content = { ProgressIndicatorShowcase(variant = ProgressIndicatorVariant.Linear, progress = null) },
        ),
        Story(
            name = "Circular",
            content = { ProgressIndicatorShowcase(variant = ProgressIndicatorVariant.Circular, progress = 0.6f) },
        ),
        Story(
            name = "Circular indeterminate",
            content = { ProgressIndicatorShowcase(variant = ProgressIndicatorVariant.Circular, progress = null) },
        ),
    )
}
