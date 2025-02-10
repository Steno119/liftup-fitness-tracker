package com.example.fitnessappcs446team14.ui.pages.register.userActions

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isRegisterEnabled: Boolean = false,
    val loading: Boolean = false,
    val success: Boolean = false,
    val errorMessage: String = ""
)