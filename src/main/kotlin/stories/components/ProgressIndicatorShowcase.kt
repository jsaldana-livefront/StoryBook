package stories.components

import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class ProgressIndicatorVariant { Linear, Circular }

@Composable
fun ProgressIndicatorShowcase(
    variant: ProgressIndicatorVariant = ProgressIndicatorVariant.Linear,
    progress: Float? = 0.6f,
) {
    when (variant) {
        ProgressIndicatorVariant.Linear -> {
            val modifier = Modifier.width(200.dp)
            if (progress != null) {
                LinearProgressIndicator(progress = { progress }, modifier = modifier)
            } else {
                LinearProgressIndicator(modifier = modifier)
            }
        }
        ProgressIndicatorVariant.Circular -> {
            if (progress != null) {
                CircularProgressIndicator(progress = { progress })
            } else {
                CircularProgressIndicator()
            }
        }
    }
}
