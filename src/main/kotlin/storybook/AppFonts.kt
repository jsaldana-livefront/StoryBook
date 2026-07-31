package storybook

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import java.io.File

@OptIn(ExperimentalTextApi::class)
val MerriweatherFontFamily: FontFamily by lazy {
    val file = extractResourceToTempFile("/font/Merriweather.ttf")
    FontFamily(
        Font(file, FontWeight.Normal, variationSettings = FontVariation.Settings(FontWeight.Normal, FontStyle.Normal)),
        Font(file, FontWeight.Bold, variationSettings = FontVariation.Settings(FontWeight.Bold, FontStyle.Normal)),
    )
}

private fun extractResourceToTempFile(resourceName: String): File {
    val bytes = requireNotNull(object {}.javaClass.getResourceAsStream(resourceName)) {
        "Missing font resource: $resourceName"
    }.use { it.readBytes() }

    return File.createTempFile("storybook-font-", ".ttf").apply {
        deleteOnExit()
        writeBytes(bytes)
    }
}
