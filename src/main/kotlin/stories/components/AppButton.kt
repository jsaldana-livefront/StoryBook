package stories.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import storybook.MerriweatherFontFamily

enum class ButtonVariant { Filled, Text, Icon, Link }

@Composable
fun AppButton(
    text: String = "",
    enabled: Boolean = true,
    variant: ButtonVariant = ButtonVariant.Filled,
    icon: ImageVector = Icons.AutoMirrored.Filled.ArrowForward,
    onClick: () -> Unit = {},
) {
    when (variant) {
        ButtonVariant.Filled -> Button(
            onClick = onClick,
            enabled = enabled,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Tokens.Primary,
                contentColor = Tokens.OnPrimary,
                disabledContainerColor = Tokens.Disabled,
                disabledContentColor = Tokens.OnDisabled,
            ),
        ) {
            Text(text, fontFamily = MerriweatherFontFamily, fontSize = 16.sp)
        }

        ButtonVariant.Text -> TextButton(
            onClick = onClick,
            enabled = enabled,
            colors = ButtonDefaults.textButtonColors(
                contentColor = Tokens.Danger,
                disabledContentColor = Tokens.TextSecondary,
            ),
        ) {
            Text(text, fontSize = 16.sp)
        }

        ButtonVariant.Icon -> Button(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier.size(56.dp),
            shape = CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Tokens.Primary,
                contentColor = Tokens.OnPrimary,
                disabledContainerColor = Tokens.Disabled,
                disabledContentColor = Tokens.OnDisabled,
            ),
        ) {
            Icon(imageVector = icon, contentDescription = text.ifBlank { "Icon button" })
        }

        ButtonVariant.Link -> TextButton(
            onClick = onClick,
            enabled = enabled,
            colors = ButtonDefaults.textButtonColors(contentColor = Tokens.Primary),
        ) {
            Text(text, fontSize = 16.sp)
        }
    }
}
