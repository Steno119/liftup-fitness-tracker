package com.example.fitnessappcs446team14.ui.pages.settings

import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.navigation.Screen

class SettingsViewModel : ViewModel() {
    fun onLogoutClicked(navController: NavHostController) {
        // Handle any logout logic (e.g., clearing user session)
        navController.navigate(Screen.Login.route) {
            popUpTo(Screen.Home.route) { inclusive = true } // Clears back stack so user can't navigate back
        }
    }
}
