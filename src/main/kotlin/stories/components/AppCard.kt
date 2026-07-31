package stories.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class CardVariant { Add, Avatar, Icon, Primary }

@Composable
fun AppCard(
    variant: CardVariant = CardVariant.Icon,
    label: String = "",
    icon: ImageVector = Icons.Filled.AccountBalance,
    onClick: () -> Unit = {},
) {
    val isPrimary = variant == CardVariant.Primary

    Card(
        onClick = onClick,
        modifier = Modifier.width(112.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPrimary) Tokens.Primary else Tokens.OnPrimary,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            when (variant) {
                CardVariant.Add -> Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Tokens.Disabled, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Add",
                        tint = Tokens.TextSecondary,
                    )
                }

                CardVariant.Avatar -> {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Tokens.Disabled, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = null,
                            tint = Tokens.TextSecondary,
                        )
                    }
                    Text(
                        text = label,
                        color = Tokens.TextSecondary,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }

                CardVariant.Icon -> {
                    Icon(imageVector = icon, contentDescription = null, tint = Tokens.Primary)
                    Text(
                        text = label,
                        color = Tokens.TextSecondary,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }

                CardVariant.Primary -> {
                    Icon(imageVector = icon, contentDescription = null, tint = Tokens.OnPrimary)
                    Text(
                        text = label,
                        color = Tokens.OnPrimary,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }
        }
    }
}
