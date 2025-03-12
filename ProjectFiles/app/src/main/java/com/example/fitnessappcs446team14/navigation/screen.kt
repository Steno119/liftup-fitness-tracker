package com.example.fitnessappcs446team14.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Home : Screen("home")
    data object Register : Screen("register")
    data object Login : Screen("login")
    data object Settings : Screen("settings")
    data object Calendar : Screen("calendar")
    data object AddWorkout : Screen("addWorkout")
    data object Today : Screen("today")
    data object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: String) = "details/$itemId"
    }
    data object Kpis : Screen("kpis")
}