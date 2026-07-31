package storybook

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import java.util.Properties
import org.jetbrains.skia.Image

data class DesignToken(val label: String, val value: String)

data class DesignReference(
    val image: ImageBitmap,
    val tokens: List<DesignToken>,
)

fun loadDesignReference(resourceName: String): DesignReference? {
    val imageBytes = DesignReference::class.java
        .getResourceAsStream("/figma/$resourceName.png")
        ?.use { it.readBytes() }
        ?: return null

    val tokens = DesignReference::class.java
        .getResourceAsStream("/figma/$resourceName.properties")
        ?.use { stream -> Properties().apply { load(stream) } }
        ?.entries
        ?.map { (key, value) -> DesignToken(key.toString(), value.toString()) }
        ?.sortedBy { it.label }
        ?: emptyList()

    return DesignReference(
        image = Image.makeFromEncoded(imageBytes).toComposeImageBitmap(),
        tokens = tokens,
    )
}
