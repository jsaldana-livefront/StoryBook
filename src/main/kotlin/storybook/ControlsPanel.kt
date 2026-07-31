package storybook

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ControlsPanel(
    story: Story,
    controlValues: ControlValues,
    designReference: DesignReference? = null,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(280.dp)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        if (story.controls.isNotEmpty()) {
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

        if (designReference != null) {
            if (story.controls.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
            }
            DesignReferenceSection(designReference)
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

@Composable
private fun DesignReferenceSection(designReference: DesignReference) {
    var expanded by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Figma reference",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = if (expanded) "Collapse" else "Expand",
            )
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        if (expanded) {
            Image(
                bitmap = designReference.image,
                contentDescription = "Figma frame",
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
            )

            if (designReference.tokens.isNotEmpty()) {
                Text(
                    text = "Tokens",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 20.dp, bottom = 8.dp),
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                ) {
                    designReference.tokens.forEachIndexed { index, token ->
                        TokenRow(token)
                        if (index != designReference.tokens.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TokenRow(token: DesignToken) {
    val swatchColor = remember(token.value) { parseHexColor(token.value) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(swatchColor ?: MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(6.dp)),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = formatTokenLabel(token.label),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = token.value.uppercase(),
            style = MaterialTheme.typography.bodySmall,
            fontFamily = FontFamily.Monospace,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private fun formatTokenLabel(label: String): String =
    label.replace(Regex("([a-z])([A-Z])"), "$1 $2").replaceFirstChar { it.uppercase() }

private fun parseHexColor(hex: String): Color? {
    val cleaned = hex.removePrefix("#")
    if (cleaned.length != 6 && cleaned.length != 8) return null
    return try {
        val colorLong = if (cleaned.length == 6) 0xFF000000L or cleaned.toLong(16) else cleaned.toLong(16)
        Color(colorLong)
    } catch (e: NumberFormatException) {
        null
    }
}
