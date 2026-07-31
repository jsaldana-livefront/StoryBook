package stories

import androidx.compose.material3.Text
import niadesignsystem.component.NiaButton
import niadesignsystem.component.NiaOutlinedButton
import niadesignsystem.component.NiaTextButton
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl

enum class NiaButtonVariant { Filled, Outlined, Text }

fun niaButtonStories(): List<Story> {
    val textControl = TextControl(label = "Text", default = "Click me")
    val enabledControl = BooleanControl(label = "Enabled", default = true)
    val variantControl = ChoiceControl(
        label = "Variant",
        default = NiaButtonVariant.Filled,
        options = NiaButtonVariant.entries,
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(textControl, enabledControl, variantControl),
            content = { values ->
                NiaTheme {
                    val text = values[textControl]
                    val enabled = values[enabledControl]
                    when (values[variantControl]) {
                        NiaButtonVariant.Filled ->
                            NiaButton(onClick = {}, enabled = enabled, text = { Text(text) })
                        NiaButtonVariant.Outlined ->
                            NiaOutlinedButton(onClick = {}, enabled = enabled, text = { Text(text) })
                        NiaButtonVariant.Text ->
                            NiaTextButton(onClick = {}, enabled = enabled, text = { Text(text) })
                    }
                }
            },
        ),
        Story(
            name = "Disabled",
            content = {
                NiaTheme { NiaButton(onClick = {}, enabled = false, text = { Text("Disabled") }) }
            },
        ),
        Story(
            name = "Outlined",
            content = {
                NiaTheme { NiaOutlinedButton(onClick = {}, text = { Text("Outlined") }) }
            },
        ),
        Story(
            name = "Text",
            content = {
                NiaTheme { NiaTextButton(onClick = {}, text = { Text("Text button") }) }
            },
        ),
    )
}
