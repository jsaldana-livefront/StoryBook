package stories.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AppTab(
    text: String = "Tab",
    selected: Boolean = true,
    onClick: () -> Unit = {},
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        contentPadding = ButtonDefaults.ContentPadding,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Tokens.Primary else Tokens.TabInactiveBg,
            contentColor = if (selected) Tokens.OnPrimary else Tokens.TabInactiveText,
        ),
    ) {
        Text(text, fontSize = 16.sp, modifier = Modifier.padding(horizontal = 8.dp))
    }
}
