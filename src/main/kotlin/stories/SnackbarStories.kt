package stories

import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import storybook.Story
import storybook.TextControl

fun snackbarStories(): List<Story> {
    val messageControl = TextControl(label = "Message", default = "This is a snackbar message")

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(messageControl),
            content = { values ->
                Snackbar(action = { TextButton(onClick = {}) { Text("Undo") } }) {
                    Text(values[messageControl])
                }
            },
        ),
        Story(
            name = "With action",
            content = {
                Snackbar(action = { TextButton(onClick = {}) { Text("Undo") } }) {
                    Text("Message sent")
                }
            },
        ),
        Story(
            name = "Without action",
            content = { Snackbar { Text("Message sent") } },
        ),
    )
}
