package com.example.fitnessappcs446team14.ui.pages.login

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoginEnabled: Boolean = false,
    val errorMessage: String = ""
)
