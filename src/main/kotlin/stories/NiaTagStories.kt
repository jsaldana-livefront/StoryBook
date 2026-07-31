package stories

import androidx.compose.material3.Text
import niadesignsystem.component.NiaTopicTag
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.Story
import storybook.TextControl

fun niaTagStories(): List<Story> {
    val labelControl = TextControl(label = "Label", default = "Topic")
    val followedControl = BooleanControl(label = "Followed", default = true)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(labelControl, followedControl, enabledControl),
            content = { values ->
                NiaTheme {
                    NiaTopicTag(
                        followed = values[followedControl],
                        onClick = {},
                        enabled = values[enabledControl],
                    ) {
                        Text(values[labelControl].uppercase())
                    }
                }
            },
        ),
        Story(
            name = "Unfollowed",
            content = {
                NiaTheme {
                    NiaTopicTag(followed = false, onClick = {}) { Text("TOPIC") }
                }
            },
        ),
        Story(
            name = "Disabled",
            content = {
                NiaTheme {
                    NiaTopicTag(followed = true, onClick = {}, enabled = false) { Text("TOPIC") }
                }
            },
        ),
    )
}
