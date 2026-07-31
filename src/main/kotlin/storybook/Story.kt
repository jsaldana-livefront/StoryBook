package storybook

import androidx.compose.runtime.Composable

data class Story(
    val name: String,
    val controls: List<Control<*>> = emptyList(),
    val content: @Composable (ControlValues) -> Unit,
)

data class StoryGroup(
    val name: String,
    val stories: List<Story>,
    val designReference: DesignReference? = null,
)
