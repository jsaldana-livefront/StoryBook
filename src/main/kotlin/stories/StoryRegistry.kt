package stories

import storybook.StoryGroup
import storybook.loadDesignReference

val storyRegistry: List<StoryGroup> = listOf(
    StoryGroup("Button", buttonStories(), designReference = loadDesignReference("button")),
    StoryGroup("Card", cardStories(), designReference = loadDesignReference("card")),
    StoryGroup("TextField", textFieldStories(), designReference = loadDesignReference("textfield")),
)
