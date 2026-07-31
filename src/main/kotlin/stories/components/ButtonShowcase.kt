package stories.components

import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

enum class ButtonVariant { Filled, Elevated, FilledTonal, Outlined, Text }

@Composable
fun ButtonShowcase(
    text: String = "Button",
    enabled: Boolean = true,
    variant: ButtonVariant = ButtonVariant.Filled,
    onClick: () -> Unit = {},
) {
    when (variant) {
        ButtonVariant.Filled -> Button(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Elevated -> ElevatedButton(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.FilledTonal -> FilledTonalButton(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Outlined -> OutlinedButton(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Text -> TextButton(onClick = onClick, enabled = enabled) { Text(text) }
    }
}
