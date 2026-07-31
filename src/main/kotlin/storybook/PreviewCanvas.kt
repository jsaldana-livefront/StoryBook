package storybook

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PreviewCanvas(
    story: Story?,
    controlValues: ControlValues?,
    isDarkTheme: Boolean,
    designReference: DesignReference? = null,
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

        if (designReference == null) {
            LivePreview(story, controlValues)
        } else {
            Row(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    LivePreview(story, controlValues)
                }
                DesignReferencePanel(designReference, modifier = Modifier.weight(1f))
            }
        }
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

@Composable
private fun DesignReferencePanel(designReference: DesignReference, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 24.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        Text(
            text = "Figma reference",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
        Image(
            bitmap = designReference.image,
            contentDescription = "Figma frame",
            modifier = Modifier.fillMaxWidth(),
        )
        Column(modifier = Modifier.padding(top = 16.dp)) {
            designReference.tokens.forEach { token ->
                Text(
                    text = "${token.label}: ${token.value}",
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}
