package com.example.fitnessappcs446team14.ui.pages.register.userActions

import com.example.fitnessappcs446team14.types.Password

sealed interface RegisterEvent {
    data class ChangeName(val name: String = ""): RegisterEvent
    data class ChangeEmail(val email: String = ""): RegisterEvent
    data class ChangePassword(val password: Password = Password()): RegisterEvent
    data class ChangeConfirmPassword(val confirmPassword: Password = Password()): RegisterEvent
    data object Register: RegisterEvent
}