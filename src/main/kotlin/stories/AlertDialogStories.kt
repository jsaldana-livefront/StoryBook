package stories

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import storybook.Story
import storybook.TextControl

fun alertDialogStories(): List<Story> {
    val titleControl = TextControl(label = "Title", default = "Dialog title")
    val textControl = TextControl(
        label = "Message",
        default = "This is a supporting message for the alert dialog.",
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(titleControl, textControl),
            content = { values ->
                var showDialog by remember { mutableStateOf(false) }
                Button(onClick = { showDialog = true }) { Text("Show dialog") }
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text(values[titleControl]) },
                        text = { Text(values[textControl]) },
                        confirmButton = { TextButton(onClick = { showDialog = false }) { Text("Confirm") } },
                        dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Dismiss") } },
                    )
                }
            },
        ),
        Story(
            name = "Default",
            content = {
                var showDialog by remember { mutableStateOf(false) }
                Button(onClick = { showDialog = true }) { Text("Show dialog") }
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Delete item?") },
                        text = { Text("This action cannot be undone.") },
                        confirmButton = { TextButton(onClick = { showDialog = false }) { Text("Delete") } },
                        dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancel") } },
                    )
                }
            },
        ),
    )
}
