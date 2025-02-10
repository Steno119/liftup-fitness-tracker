package com.example.fitnessappcs446team14.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitnessappcs446team14.ui.pages.home.HomeScreen
import com.example.fitnessappcs446team14.ui.pages.login.LoginScreen
import com.example.fitnessappcs446team14.domain.viewModel.LoginViewModel
import com.example.fitnessappcs446team14.ui.pages.register.RegisterScreen
import com.example.fitnessappcs446team14.domain.viewModel.RegisterViewModel
import com.example.fitnessappcs446team14.domain.viewModel.SettingsViewModel
import com.example.fitnessappcs446team14.ui.pages.settings.SettingsScreen
import com.example.fitnessappcs446team14.ui.pages.welcome.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Welcome.route) {
        composable(Screen.Welcome.route) { WelcomeScreen(navController = navController) }
        composable(Screen.Login.route) {
            val loginViewModel: LoginViewModel = hiltViewModel()
            val loginUiState by loginViewModel.uiState.collectAsState()
            LoginScreen(
                uiState = loginUiState,
                navController = navController,
                onLoginEvent = loginViewModel::onLoginClick
            )
        }
        composable(Screen.Register.route) {
            val registerViewModel: RegisterViewModel = hiltViewModel()
            val registerUiState by registerViewModel.uiState.collectAsState()
            RegisterScreen(
                uiState = registerUiState,
                navController = navController,
                onRegisterEvent = registerViewModel::onRegisterEvent
            )
        }
        composable(Screen.Home.route) { HomeScreen(navController = navController) }
        composable(Screen.Settings.route) {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val settingsUiState by settingsViewModel.uiState.collectAsState()
            SettingsScreen(
                uiState = settingsUiState,
                onSettingsEvent = settingsViewModel::onSettingsEvent,
                navController = navController
            )
        }
//        composable(Screen.Details.route) { backStackEntry ->
//            val itemId = backStackEntry.arguments?.getString("itemId") ?: "DefaultID"
//            DetailsScreen(navController, itemId)
//        }
    }
}