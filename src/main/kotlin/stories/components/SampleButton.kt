package stories.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import storybook.MerriweatherFontFamily

enum class ButtonVariant { Filled, Outlined, Text }

@Composable
fun SampleButton(
    text: String,
    enabled: Boolean = true,
    variant: ButtonVariant = ButtonVariant.Filled,
    onClick: () -> Unit = {},
) {
    when (variant) {
        ButtonVariant.Filled -> Button(
            onClick = onClick,
            enabled = enabled,
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A62B7)),
        ) {
            Text(text, fontFamily = MerriweatherFontFamily, fontSize = 16.sp)
        }
        ButtonVariant.Outlined -> OutlinedButton(onClick = onClick, enabled = enabled) { Text(text) }
        ButtonVariant.Text -> TextButton(onClick = onClick, enabled = enabled) { Text(text) }
    }
}
