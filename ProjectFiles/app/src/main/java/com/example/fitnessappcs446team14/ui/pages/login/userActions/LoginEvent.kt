package com.example.fitnessappcs446team14.ui.pages.login.userActions

sealed interface LoginEvent {
    data object ClickLogin: LoginEvent
    data class ChangeEmail(val email: String = ""): LoginEvent
    data class ChangePassword(val password: String = ""): LoginEvent
}