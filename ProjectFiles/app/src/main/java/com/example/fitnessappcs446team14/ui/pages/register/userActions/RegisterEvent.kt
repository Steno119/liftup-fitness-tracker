package com.example.fitnessappcs446team14.ui.pages.register.userActions

sealed interface RegisterEvent {
    data class ChangeName(val name: String = ""): RegisterEvent
    data class ChangeEmail(val email: String = ""): RegisterEvent
    data class ChangePassword(val password: String = ""): RegisterEvent
    data class ChangeConfirmPassword(val confirmPassword: String = ""): RegisterEvent
    data object Register: RegisterEvent
}