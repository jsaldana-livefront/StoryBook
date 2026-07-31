package stories.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import storybook.MerriweatherFontFamily

@Composable
fun SampleCard(
    title: String,
    body: String,
    elevation: Float = 2f,
) {
    Card(
        modifier = Modifier.width(280.dp),
        shape = RoundedCornerShape(19.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD0CBFF)),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontFamily = MerriweatherFontFamily, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = body, fontSize = 14.sp)
        }
    }
}
