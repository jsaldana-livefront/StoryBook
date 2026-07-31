package storybook

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PreviewCanvas(
    story: Story?,
    controlValues: ControlValues?,
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(if (isDarkTheme) Color(0xFF1E1E1E) else Color(0xFFF2F2F2))
            .padding(32.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (story == null || controlValues == null) {
            Text(
                text = "Select a story from the sidebar",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            return@Box
        }

        LivePreview(story, controlValues)
    }
}

@Composable
private fun LivePreview(story: Story, controlValues: ControlValues) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 2.dp,
        shadowElevation = 4.dp,
    ) {
        Box(modifier = Modifier.padding(48.dp), contentAlignment = Alignment.Center) {
            story.content(controlValues)
        }
    }
}
