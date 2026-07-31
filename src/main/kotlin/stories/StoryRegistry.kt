package stories

import storybook.StoryGroup

val storyRegistry: List<StoryGroup> = listOf(
    StoryGroup("Button", buttonStories()),
    StoryGroup("Card", cardStories()),
    StoryGroup("TextField", textFieldStories()),
)
