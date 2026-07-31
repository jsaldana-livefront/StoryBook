package stories

import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import storybook.Story

fun tabsStories(): List<Story> {
    return listOf(
        Story(
            name = "Tab row",
            content = {
                var selectedIndex by remember { mutableStateOf(0) }
                val titles = listOf("Home", "Cards", "Settings")
                PrimaryTabRow(selectedTabIndex = selectedIndex) {
                    titles.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index },
                            text = { Text(title) },
                        )
                    }
                }
            },
        ),
        Story(
            name = "Scrollable tab row",
            content = {
                var selectedIndex by remember { mutableStateOf(0) }
                val titles = listOf("Home", "Cards", "Payments", "Transfers", "Settings", "Support")
                PrimaryScrollableTabRow(selectedTabIndex = selectedIndex) {
                    titles.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index },
                            text = { Text(title) },
                        )
                    }
                }
            },
        ),
    )
}
