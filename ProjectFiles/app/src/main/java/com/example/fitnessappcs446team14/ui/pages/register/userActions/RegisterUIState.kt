package com.example.fitnessappcs446team14.ui.pages.register.userActions

import com.example.fitnessappcs446team14.types.Password

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: Password = Password(),
    val confirmPassword: Password = Password(),
    val isRegisterEnabled: Boolean = false,
    val loading: Boolean = false,
    val success: Boolean = false,
    val errorMessage: String = ""
)