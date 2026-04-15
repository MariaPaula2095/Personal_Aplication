package com.example.personalaplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.personalaplication.ui.navigation.MainScreen
import com.example.personalaplication.ui.screen.WelcomeScreen
import com.example.personalaplication.ui.theme.PersonalAplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PersonalAplicationTheme {

                // controla si seguimos en splash o pasamos al contenido principal
                var showSplash by remember { mutableStateOf(true) }

                if (showSplash) {
                    WelcomeScreen(
                        onNavigateToHome = {
                            showSplash = false
                        }
                    )
                } else {
                    MainScreen()
                }
            }
        }
    }
}