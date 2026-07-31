package stories

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import storybook.ChoiceControl
import storybook.Story
import storybook.TextControl
import stories.components.AppCard
import stories.components.CardVariant

fun cardStories(): List<Story> {
    val variantControl = ChoiceControl(
        label = "Variant",
        default = CardVariant.Icon,
        options = CardVariant.entries,
    )
    val labelControl = TextControl(label = "Label", default = "Account and Card")

    return listOf(
        Story(
            name = "Playground",
            controls = listOf(variantControl, labelControl),
            content = { values ->
                AppCard(
                    variant = values[variantControl],
                    label = values[labelControl],
                )
            },
        ),
        Story(
            name = "Add",
            content = { AppCard(variant = CardVariant.Add) },
        ),
        Story(
            name = "Avatar",
            content = { AppCard(variant = CardVariant.Avatar, label = "Amanda") },
        ),
        Story(
            name = "Icon",
            content = {
                AppCard(
                    variant = CardVariant.Icon,
                    label = "Account and Card",
                    icon = Icons.Filled.AccountBalanceWallet,
                )
            },
        ),
        Story(
            name = "Primary",
            content = {
                AppCard(
                    variant = CardVariant.Primary,
                    label = "Transfer via card number",
                    icon = Icons.Filled.AccountBalance,
                )
            },
        ),
    )
}
