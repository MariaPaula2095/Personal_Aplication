package com.example.personalaplication.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.SportsTennis
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.personalaplication.ui.components.Footer
import com.example.personalaplication.ui.components.ScreenTitleBanner
import com.example.personalaplication.viewmodel.ProfileViewModel
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
@Composable
fun InterestsScreen(
    profileViewModel: ProfileViewModel = viewModel()
) {
    val profile = profileViewModel.profile

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        ScreenTitleBanner("Intereses")

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Las áreas que motivan mi crecimiento y guían mis objetivos",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Lo que me motiva",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        text = "Mis intereses combinan creatividad, aprendizaje continuo, tecnología y desarrollo personal. Esto define quién soy y en quién quiero convertirme.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Text(
                text = "Intereses Profesionales",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            profile.interests.forEach { interest ->
                InterestCard(
                    title = interest,
                    icon = interestIcon(interest)
                )
            }

            Text(
                text = "Intereses Deportivos",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            profile.favoriteSports.forEach { sport ->
                InterestCard(
                    title = sport,
                    icon = sportIcon(sport)
                )
            }
        }

        Footer()
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun InterestCard(
    title: String,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

fun interestIcon(interest: String): ImageVector {
    return when (interest.lowercase()) {
        "idiomas" -> Icons.Default.Language
        "habilidades blandas" -> Icons.Default.AutoAwesome
        "desarrollo" -> Icons.Default.Code
        "ui/ux" -> Icons.Default.Palette
        else -> Icons.Default.Star
    }
}
fun sportIcon(sport: String): ImageVector {
    return when (sport.lowercase()) {
        "tenis" -> Icons.Default.SportsTennis
        else -> Icons.Default.Favorite
    }
}