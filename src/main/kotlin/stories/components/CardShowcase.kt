package stories.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class CardVariant { Elevated, Filled, Outlined }

@Composable
fun CardShowcase(
    variant: CardVariant = CardVariant.Elevated,
    title: String = "Card title",
    body: String = "Supporting text for this card.",
) {
    val cardContent: @Composable () -> Unit = {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = body, style = MaterialTheme.typography.bodyMedium)
        }
    }

    when (variant) {
        CardVariant.Elevated -> ElevatedCard(modifier = Modifier.width(260.dp)) { cardContent() }
        CardVariant.Filled -> Card(modifier = Modifier.width(260.dp)) { cardContent() }
        CardVariant.Outlined -> OutlinedCard(modifier = Modifier.width(260.dp)) { cardContent() }
    }
}
