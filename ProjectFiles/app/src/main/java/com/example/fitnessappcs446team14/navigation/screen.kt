package com.example.fitnessappcs446team14.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Home : Screen("home")
    object Register : Screen("register")
    object Login : Screen("login")
    object Settings : Screen("settings")
    object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: String) = "details/$itemId"
    } // This is left here as an example of something we may do down the road
}