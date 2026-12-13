package com.grupo1lapaz.sirejapp.presentation

import androidx.compose.runtime.Composable
import com.grupo1lapaz.sirejapp.presentation.navigation.AppNavigation
import com.grupo1lapaz.sirejapp.presentation.theme.SirejTheme

@Composable
fun App() {
    SirejTheme {
        AppNavigation()
    }
}
