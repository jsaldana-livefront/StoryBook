package stories.components

import androidx.compose.foundation.layout.width
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class TopAppBarVariant { Small, CenterAligned, Medium, Large }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarShowcase(
    variant: TopAppBarVariant = TopAppBarVariant.Small,
    title: String = "Storybook",
) {
    val modifier = Modifier.width(360.dp)
    when (variant) {
        TopAppBarVariant.Small -> TopAppBar(title = { Text(title) }, modifier = modifier)
        TopAppBarVariant.CenterAligned -> CenterAlignedTopAppBar(title = { Text(title) }, modifier = modifier)
        TopAppBarVariant.Medium -> MediumTopAppBar(title = { Text(title) }, modifier = modifier)
        TopAppBarVariant.Large -> LargeTopAppBar(title = { Text(title) }, modifier = modifier)
    }
}
