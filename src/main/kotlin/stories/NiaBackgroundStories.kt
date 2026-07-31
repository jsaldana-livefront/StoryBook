package stories

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import niadesignsystem.component.NiaBackground
import niadesignsystem.component.NiaGradientBackground
import niadesignsystem.theme.NiaTheme
import storybook.BooleanControl
import storybook.Story

fun niaBackgroundStories(): List<Story> {
    val darkThemeControl = BooleanControl(label = "Dark theme", default = false)
    val androidThemeControl = BooleanControl(label = "Android theme", default = false)

    return listOf(
        Story(
            name = "Background",
            controls = listOf(darkThemeControl, androidThemeControl),
            content = { values ->
                NiaTheme(darkTheme = values[darkThemeControl], androidTheme = values[androidThemeControl]) {
                    NiaBackground(modifier = Modifier.size(200.dp, 100.dp)) { Text("Background") }
                }
            },
        ),
        Story(
            name = "Gradient background",
            controls = listOf(darkThemeControl, androidThemeControl),
            content = { values ->
                NiaTheme(darkTheme = values[darkThemeControl], androidTheme = values[androidThemeControl]) {
                    NiaGradientBackground(modifier = Modifier.size(200.dp, 100.dp)) { Text("Gradient background") }
                }
            },
        ),
    )
}
