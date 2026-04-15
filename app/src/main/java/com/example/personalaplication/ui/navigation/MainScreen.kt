package com.example.personalaplication.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.personalaplication.ui.screen.AboutScreen
import com.example.personalaplication.ui.screen.HobbiesScreen
import com.example.personalaplication.ui.screen.InterestsScreen
import com.example.personalaplication.ui.screen.ProfileScreen

@Composable
fun MainScreen() {

    // Esto guarda qué pantalla está activa
    var selectedItem by remember {
        mutableStateOf<BottomNavItem>(BottomNavItem.Home)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(
                    BottomNavItem.Home,
                    BottomNavItem.About,
                    BottomNavItem.Hobbies,
                    BottomNavItem.Interests
                ).forEach { item ->

                    NavigationBarItem(
                        selected = selectedItem == item,
                        onClick = { selectedItem = item },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(item.title)
                        }
                    )
                }
            }
        }
    ) { paddingValues ->

        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedItem) {
                is BottomNavItem.Home -> ProfileScreen()
                is BottomNavItem.About -> AboutScreen()
                is BottomNavItem.Hobbies -> HobbiesScreen()
                is BottomNavItem.Interests -> InterestsScreen()
            }
        }
    }
}