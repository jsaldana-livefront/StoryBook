package stories.components

import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

enum class ButtonVariant { Filled, Outlined, Text }

@Composable
fun SampleButton(
    text: String,
    enabled: Boolean = true,
    variant: ButtonVariant = ButtonVariant.Filled,
    onClick: () -> Unit = {},
) {
    when (variant) {
        ButtonVariant.Filled -> Button(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Outlined -> OutlinedButton(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Text -> TextButton(onClick = onClick, enabled = enabled) { Text(text) }
    }
}
