package com.example.fitnessappcs446team14.ui.pages.welcome

import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class WelcomeViewModel : ViewModel() {
    fun onGetStartedPressed(navController: NavHostController) {
        navController.navigate("register")
    }

    fun onLoginPressed(navController: NavHostController) {
        navController.navigate("login")
    }
}