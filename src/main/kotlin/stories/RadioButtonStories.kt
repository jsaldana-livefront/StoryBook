package stories

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import storybook.BooleanControl
import storybook.Story

fun radioButtonStories(): List<Story> {
    val selectedControl = BooleanControl(label = "Selected", default = true)
    val enabledControl = BooleanControl(label = "Enabled", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(selectedControl, enabledControl),
            content = { values ->
                RadioButton(
                    selected = values[selectedControl],
                    onClick = { values.set(selectedControl, !values[selectedControl]) },
                    enabled = values[enabledControl],
                )
            },
        ),
        Story(name = "Selected", content = { RadioButton(selected = true, onClick = {}) }),
        Story(name = "Unselected", content = { RadioButton(selected = false, onClick = {}) }),
        Story(name = "Disabled", content = { RadioButton(selected = true, onClick = {}, enabled = false) }),
        Story(
            name = "Group",
            content = {
                var selectedIndex by remember { mutableStateOf(0) }
                val options = listOf("Option 1", "Option 2", "Option 3")
                Column {
                    options.forEachIndexed { index, label ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.selectable(
                                selected = index == selectedIndex,
                                onClick = { selectedIndex = index },
                            ),
                        ) {
                            RadioButton(selected = index == selectedIndex, onClick = { selectedIndex = index })
                            Text(label)
                        }
                    }
                }
            },
        ),
    )
}
