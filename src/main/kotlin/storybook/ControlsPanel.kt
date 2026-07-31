package storybook

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ControlsPanel(
    story: Story,
    controlValues: ControlValues,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(280.dp)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        Text(
            text = "Controls",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        story.controls.forEach { control ->
            ControlRow(control, controlValues)
        }
    }
}

@Composable
private fun ControlRow(control: Control<*>, controlValues: ControlValues) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
        Text(text = control.label, style = MaterialTheme.typography.labelLarge)
        Spacer(modifier = Modifier.height(4.dp))

        when (control) {
            is BooleanControl -> {
                val value = controlValues[control]
                Switch(checked = value, onCheckedChange = { controlValues.set(control, it) })
            }

            is TextControl -> {
                val value = controlValues[control]
                OutlinedTextField(
                    value = value,
                    onValueChange = { controlValues.set(control, it) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            is SliderControl -> {
                val value = controlValues[control]
                Column {
                    Slider(
                        value = value,
                        onValueChange = { controlValues.set(control, it) },
                        valueRange = control.range,
                    )
                    Text(
                        text = "%.1f".format(value),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

            is ChoiceControl<*> -> ChoiceControlRow(control, controlValues)
        }
    }
}

@Composable
private fun <T> ChoiceControlRow(control: ChoiceControl<T>, controlValues: ControlValues) {
    val value = controlValues[control]
    var expanded by remember { mutableStateOf(false) }

    Row {
        OutlinedButton(onClick = { expanded = true }) {
            Text(value.toString())
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            control.options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.toString()) },
                    onClick = {
                        controlValues.set(control, option)
                        expanded = false
                    },
                )
            }
        }
    }
}
