package com.example.fitnessappcs446team14.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fitnessappcs446team14.ui.pages.home.HomeScreen
import com.example.fitnessappcs446team14.ui.pages.login.LoginScreen
import com.example.fitnessappcs446team14.ui.pages.register.RegisterScreen
import com.example.fitnessappcs446team14.ui.pages.settings.SettingsScreen
import com.example.fitnessappcs446team14.ui.pages.welcome.WelcomeScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Welcome.route) {
        composable(Screen.Welcome.route) { WelcomeScreen(navController = navController) }
        composable(Screen.Login.route) { LoginScreen(navController = navController) }
        composable(Screen.Register.route) { RegisterScreen(navController = navController) }
        composable(Screen.Home.route) { HomeScreen(navController = navController) }
        composable(Screen.Settings.route) { SettingsScreen(navController) }
//        composable(Screen.Details.route) { backStackEntry ->
//            val itemId = backStackEntry.arguments?.getString("itemId") ?: "DefaultID"
//            DetailsScreen(navController, itemId)
//        }
    }
}
