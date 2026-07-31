package stories

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.TextFieldShowcase
import stories.components.TextFieldVariant

fun textFieldStories(): List<Story> {
    val labelControl = TextControl(label = "Label", default = "Email")
    val valueControl = TextControl(label = "Value", default = "")
    val errorControl = BooleanControl(label = "Error", default = false)
    val variantControl = ChoiceControl(
        label = "Variant",
        default = TextFieldVariant.Outlined,
        options = TextFieldVariant.entries,
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(labelControl, valueControl, errorControl, variantControl),
            content = { values ->
                TextFieldShowcase(
                    variant = values[variantControl],
                    label = values[labelControl],
                    value = values[valueControl],
                    isError = values[errorControl],
                    onValueChange = { values.set(valueControl, it) },
                )
            },
        ),
        Story(
            name = "Outlined",
            content = {
                var value by remember { mutableStateOf("Ada Lovelace") }
                TextFieldShowcase(
                    variant = TextFieldVariant.Outlined,
                    label = "Name",
                    value = value,
                    onValueChange = { value = it },
                )
            },
        ),
        Story(
            name = "Filled",
            content = {
                var value by remember { mutableStateOf("Ada Lovelace") }
                TextFieldShowcase(
                    variant = TextFieldVariant.Filled,
                    label = "Name",
                    value = value,
                    onValueChange = { value = it },
                )
            },
        ),
        Story(
            name = "Error state",
            content = {
                var value by remember { mutableStateOf("not-an-email") }
                TextFieldShowcase(label = "Email", value = value, onValueChange = { value = it }, isError = true)
            },
        ),
        Story(
            name = "Disabled",
            content = { TextFieldShowcase(label = "Name", value = "Ada Lovelace", enabled = false) },
        ),
    )
}
