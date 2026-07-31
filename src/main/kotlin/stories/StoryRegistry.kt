package stories

import storybook.StoryGroup

val storyRegistry: List<StoryGroup> = listOf(
    StoryGroup("Button", buttonStories()),
    StoryGroup("Icon Button", iconButtonStories()),
    StoryGroup("Floating Action Button", fabStories()),
    StoryGroup("Card", cardStories()),
    StoryGroup("Checkbox", checkboxStories()),
    StoryGroup("Radio Button", radioButtonStories()),
    StoryGroup("Switch", switchStories()),
    StoryGroup("Slider", sliderStories()),
    StoryGroup("Text Field", textFieldStories()),
    StoryGroup("Chip", chipStories()),
    StoryGroup("Progress Indicator", progressIndicatorStories()),
    StoryGroup("Badge", badgeStories()),
    StoryGroup("Tabs", tabsStories()),
    StoryGroup("Navigation Bar", navigationBarStories()),
    StoryGroup("Top App Bar", topAppBarStories()),
    StoryGroup("Snackbar", snackbarStories()),
    StoryGroup("Alert Dialog", alertDialogStories()),
)
