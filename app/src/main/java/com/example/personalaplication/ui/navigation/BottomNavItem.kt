package com.example.personalaplication.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", "Inicio", Icons.Default.Home)
    object About : BottomNavItem("about", "Sobre Mí", Icons.Default.Info)
    object Hobbies : BottomNavItem("hobbies", "Hobbies", Icons.Default.Favorite)
    object Interests : BottomNavItem("interests", "Intereses", Icons.Default.Star)
}