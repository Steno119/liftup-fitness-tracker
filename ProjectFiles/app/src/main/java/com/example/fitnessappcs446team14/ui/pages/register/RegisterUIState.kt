package com.example.fitnessappcs446team14.ui.pages.register

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isRegisterEnabled: Boolean = false,
    val errorMessage: String = ""
)
