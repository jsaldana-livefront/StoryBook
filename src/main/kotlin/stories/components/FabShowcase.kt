package stories.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

enum class FabVariant { Regular, Small, Large, Extended }

@Composable
fun FabShowcase(
    variant: FabVariant = FabVariant.Regular,
    text: String = "Create",
    icon: ImageVector = Icons.Filled.Add,
    onClick: () -> Unit = {},
) {
    when (variant) {
        FabVariant.Regular -> FloatingActionButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = null)
        }
        FabVariant.Small -> SmallFloatingActionButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = null)
        }
        FabVariant.Large -> LargeFloatingActionButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(36.dp))
        }
        FabVariant.Extended -> ExtendedFloatingActionButton(
            onClick = onClick,
            icon = { Icon(imageVector = icon, contentDescription = null) },
            text = { Text(text) },
        )
    }
}
