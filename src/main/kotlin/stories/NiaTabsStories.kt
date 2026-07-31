package stories

import androidx.compose.material3.Text
import niadesignsystem.component.NiaTab
import niadesignsystem.component.NiaTabRow
import niadesignsystem.theme.NiaTheme
import storybook.ChoiceControl
import storybook.Story

private val tabTitles = listOf("Topics", "People", "Saved")

fun niaTabsStories(): List<Story> {
    val selectedTabControl = ChoiceControl(
        label = "Selected tab",
        default = 0,
        options = tabTitles.indices.toList(),
    )

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(selectedTabControl),
            content = { values ->
                NiaTheme {
                    val selectedIndex = values[selectedTabControl]
                    NiaTabRow(selectedTabIndex = selectedIndex) {
                        tabTitles.forEachIndexed { index, title ->
                            NiaTab(
                                selected = index == selectedIndex,
                                onClick = {},
                                text = { Text(title) },
                            )
                        }
                    }
                }
            },
        ),
    )
}
