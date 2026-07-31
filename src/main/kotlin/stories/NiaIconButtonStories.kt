package stories

import androidx.compose.material3.Icon
import niadesignsystem.component.NiaIconToggleButton
import niadesignsystem.icon.NiaIcons
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.Story

fun niaIconButtonStories(): List<Story> {
    val checkedControl = BooleanControl(label = "Checked", default = true)

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(checkedControl),
            content = { values ->
                NiaTheme {
                    NiaIconToggleButton(
                        checked = values[checkedControl],
                        onCheckedChange = {},
                        icon = { Icon(imageVector = NiaIcons.BookmarkBorder, contentDescription = null) },
                        checkedIcon = { Icon(imageVector = NiaIcons.Bookmark, contentDescription = null) },
                    )
                }
            },
        ),
        Story(
            name = "Checked",
            content = {
                NiaTheme {
                    NiaIconToggleButton(
                        checked = true,
                        onCheckedChange = {},
                        icon = { Icon(imageVector = NiaIcons.BookmarkBorder, contentDescription = null) },
                        checkedIcon = { Icon(imageVector = NiaIcons.Bookmark, contentDescription = null) },
                    )
                }
            },
        ),
        Story(
            name = "Unchecked",
            content = {
                NiaTheme {
                    NiaIconToggleButton(
                        checked = false,
                        onCheckedChange = {},
                        icon = { Icon(imageVector = NiaIcons.BookmarkBorder, contentDescription = null) },
                        checkedIcon = { Icon(imageVector = NiaIcons.Bookmark, contentDescription = null) },
                    )
                }
            },
        ),
    )
}
