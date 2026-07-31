package stories.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

enum class IconButtonVariant { Standard, Filled, FilledTonal, Outlined }

@Composable
fun IconButtonShowcase(
    enabled: Boolean = true,
    variant: IconButtonVariant = IconButtonVariant.Standard,
    icon: ImageVector = Icons.Filled.Favorite,
    onClick: () -> Unit = {},
) {
    val content: @Composable () -> Unit = { Icon(imageVector = icon, contentDescription = null) }
    when (variant) {
        IconButtonVariant.Standard -> IconButton(onClick = onClick, enabled = enabled, content = content)
        IconButtonVariant.Filled -> FilledIconButton(onClick = onClick, enabled = enabled, content = content)
        IconButtonVariant.FilledTonal -> FilledTonalIconButton(onClick = onClick, enabled = enabled, content = content)
        IconButtonVariant.Outlined -> OutlinedIconButton(onClick = onClick, enabled = enabled, content = content)
    }
}
