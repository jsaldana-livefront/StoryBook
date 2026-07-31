package stories

import storybook.StoryGroup

val storyRegistry: List<StoryGroup> = listOf(
    StoryGroup("Button", niaButtonStories()),
    StoryGroup("Chip", niaChipStories()),
    StoryGroup("Tag", niaTagStories()),
    StoryGroup("Tabs", niaTabsStories()),
    StoryGroup("Icon Button", niaIconButtonStories()),
    StoryGroup("View Toggle", niaViewToggleStories()),
    StoryGroup("Background", niaBackgroundStories()),
)
