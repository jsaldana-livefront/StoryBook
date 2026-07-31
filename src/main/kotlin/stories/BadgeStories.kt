package stories

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import storybook.Story
import storybook.TextControl

fun badgeStories(): List<Story> {
    val countControl = TextControl(label = "Count", default = "3")

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(countControl),
            content = { values ->
                BadgedBox(badge = { Badge { Text(values[countControl]) } }) {
                    Icon(imageVector = Icons.Filled.Notifications, contentDescription = null)
                }
            },
        ),
        Story(
            name = "With count",
            content = {
                BadgedBox(badge = { Badge { Text("8") } }) {
                    Icon(imageVector = Icons.Filled.Notifications, contentDescription = null)
                }
            },
        ),
        Story(
            name = "Dot",
            content = {
                BadgedBox(badge = { Badge() }) {
                    Icon(imageVector = Icons.Filled.Notifications, contentDescription = null)
                }
            },
        ),
    )
}
