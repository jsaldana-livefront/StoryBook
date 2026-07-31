package storybook

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.weight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StorybookApp(storyGroups: List<StoryGroup>) {
    var isDarkTheme by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }
    var selectedStory by remember {
        mutableStateOf(storyGroups.firstOrNull()?.stories?.firstOrNull())
    }

    MaterialTheme(colorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Compose Storybook") },
                    actions = {
                        IconButton(onClick = { isDarkTheme = !isDarkTheme }) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                contentDescription = "Toggle theme",
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    },
                )
            },
        ) { paddingValues ->
            Row(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                Sidebar(
                    groups = storyGroups,
                    searchText = searchText,
                    onSearchTextChange = { searchText = it },
                    selectedStory = selectedStory,
                    onStorySelected = { selectedStory = it },
                )

                val currentStory = selectedStory
                val currentGroup = storyGroups.firstOrNull { group -> group.stories.contains(currentStory) }
                val controlValues = currentStory?.let { story ->
                    val stateMap = remember(story) {
                        mutableStateMapOf<Control<*>, Any?>().apply {
                            story.controls.forEach { control -> put(control, control.default) }
                        }
                    }
                    remember(stateMap) { ControlValues(stateMap) }
                }

                PreviewCanvas(
                    story = currentStory,
                    controlValues = controlValues,
                    isDarkTheme = isDarkTheme,
                    modifier = Modifier.weight(1f),
                )

                val designReference = currentGroup?.designReference
                if (currentStory != null && controlValues != null &&
                    (currentStory.controls.isNotEmpty() || designReference != null)
                ) {
                    ControlsPanel(
                        story = currentStory,
                        controlValues = controlValues,
                        designReference = designReference,
                    )
                }
            }
        }
    }
}
