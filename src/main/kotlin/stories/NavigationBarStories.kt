package stories

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import storybook.Story

private data class NavItem(val label: String, val icon: ImageVector)

fun navigationBarStories(): List<Story> {
    val items = listOf(
        NavItem("Home", Icons.Filled.Home),
        NavItem("Favorites", Icons.Filled.Favorite),
        NavItem("Settings", Icons.Filled.Settings),
    )

    return listOf(
        Story(
            name = "Default",
            content = {
                var selectedIndex by remember { mutableStateOf(0) }
                NavigationBar {
                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index },
                            icon = { Icon(imageVector = item.icon, contentDescription = null) },
                            label = { Text(item.label) },
                        )
                    }
                }
            },
        ),
    )
}
