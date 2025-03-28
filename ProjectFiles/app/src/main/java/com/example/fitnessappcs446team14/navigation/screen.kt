package com.example.fitnessappcs446team14.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Home : Screen("home")
    data object Register : Screen("register")
    data object Login : Screen("login")
    data object Profile : Screen("profile")
    data object Calendar : Screen("calendar")
    data object AddWorkout : Screen("addWorkout")
    data object Today : Screen("today")
    data object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: String) = "details/$itemId"
    }
    data object Kpis : Screen("kpis")
    data object Feed: Screen("feed")
    data object Friends : Screen("friends")
    data object FriendRequests : Screen("friendRequests")
    data object ViewProfile : Screen("viewProfile/{uid}") {
        fun createRoute(uid: String) = "viewProfile/$uid"
    }
    data object ViewOthersWorkout : Screen("viewOthersWorkout/{uid}") {
        fun createRoute(uid: String) = "viewOthersWorkout/$uid"
    }
    data object CreateTemplate : Screen("createTemplate/{uid}") {
        fun createRoute(uid: String) = "createTemplate/$uid"
    }
    data object CreateExercise : Screen("createExercise/{uid}") {
        fun createRoute(uid: String) = "createExercise/$uid"
    }
}