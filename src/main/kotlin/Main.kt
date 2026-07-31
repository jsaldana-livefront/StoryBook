import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import storybook.StorybookApp
import stories.storyRegistry

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Compose Storybook",
        state = rememberWindowState(size = DpSize(1200.dp, 800.dp)),
    ) {
        StorybookApp(storyGroups = storyRegistry)
    }
}
