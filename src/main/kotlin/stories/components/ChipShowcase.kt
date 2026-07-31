package stories.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

enum class ChipVariant { Assist, Filter, Input, Suggestion }

@Composable
fun ChipShowcase(
    variant: ChipVariant = ChipVariant.Assist,
    label: String = "Chip",
    selected: Boolean = false,
    onClick: () -> Unit = {},
) {
    when (variant) {
        ChipVariant.Assist -> AssistChip(onClick = onClick, label = { Text(label) })
        ChipVariant.Filter -> FilterChip(
            selected = selected,
            onClick = onClick,
            label = { Text(label) },
            leadingIcon = if (selected) {
                { Icon(imageVector = Icons.Filled.Check, contentDescription = null) }
            } else {
                null
            },
        )
        ChipVariant.Input -> InputChip(selected = selected, onClick = onClick, label = { Text(label) })
        ChipVariant.Suggestion -> SuggestionChip(onClick = onClick, label = { Text(label) })
    }
}
