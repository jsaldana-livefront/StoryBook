package storybook

sealed interface Control<T> {
    val label: String
    val default: T
}

data class BooleanControl(
    override val label: String,
    override val default: Boolean,
) : Control<Boolean>

data class TextControl(
    override val label: String,
    override val default: String,
) : Control<String>

data class SliderControl(
    override val label: String,
    override val default: Float,
    val range: ClosedFloatingPointRange<Float>,
) : Control<Float>

data class ChoiceControl<T>(
    override val label: String,
    override val default: T,
    val options: List<T>,
) : Control<T>
