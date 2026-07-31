package stories.components

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable

enum class TextFieldVariant { Filled, Outlined }

@Composable
fun TextFieldShowcase(
    variant: TextFieldVariant = TextFieldVariant.Outlined,
    label: String = "Label",
    value: String = "",
    enabled: Boolean = true,
    isError: Boolean = false,
    onValueChange: (String) -> Unit = {},
) {
    when (variant) {
        TextFieldVariant.Filled -> TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            enabled = enabled,
            isError = isError,
            singleLine = true,
        )
        TextFieldVariant.Outlined -> OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            enabled = enabled,
            isError = isError,
            singleLine = true,
        )
    }
}
