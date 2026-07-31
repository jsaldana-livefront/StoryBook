package stories

import storybook.StoryGroup
import storybook.loadDesignReference

val storyRegistry: List<StoryGroup> = listOf(
    StoryGroup("Button", buttonStories(), designReference = loadDesignReference("components")),
    StoryGroup("Card", cardStories(), designReference = loadDesignReference("components")),
    StoryGroup("Tab", tabStories(), designReference = loadDesignReference("components")),
)
