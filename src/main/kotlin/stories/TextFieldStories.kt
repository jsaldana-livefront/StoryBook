package stories

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import storybook.BooleanControl
import storybook.Story
import storybook.TextControl
import stories.components.SampleTextField

fun textFieldStories(): List<Story> {
    val labelControl = TextControl(label = "Label", default = "Email")
    val valueControl = TextControl(label = "Value", default = "")
    val errorControl = BooleanControl(label = "Error", default = false)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(labelControl, valueControl, errorControl),
            content = { values ->
                SampleTextField(
                    label = values[labelControl],
                    value = values[valueControl],
                    onValueChange = { values.set(valueControl, it) },
                    isError = values[errorControl],
                )
            },
        ),
        Story(
            name = "Empty",
            content = {
                var value by remember { mutableStateOf("") }
                SampleTextField(label = "Name", value = value, onValueChange = { value = it })
            },
        ),
        Story(
            name = "With Value",
            content = {
                var value by remember { mutableStateOf("Ada Lovelace") }
                SampleTextField(label = "Name", value = value, onValueChange = { value = it })
            },
        ),
        Story(
            name = "Error state",
            content = {
                var value by remember { mutableStateOf("not-an-email") }
                SampleTextField(label = "Email", value = value, onValueChange = { value = it }, isError = true)
            },
        ),
    )
}
