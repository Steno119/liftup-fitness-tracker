package com.example.fitnessappcs446team14.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Home : Screen("home")
    data object Register : Screen("register")
    data object Login : Screen("login")
    data object Settings : Screen("settings")
    data object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: String) = "details/$itemId"
    } // This is left here as an example of something we may do down the road
}