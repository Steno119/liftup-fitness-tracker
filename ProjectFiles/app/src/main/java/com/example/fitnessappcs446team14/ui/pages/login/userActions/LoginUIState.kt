package com.example.fitnessappcs446team14.ui.pages.login.userActions

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val success: Boolean = false,
    val isLoginEnabled: Boolean = false,
    val errorMessage: String = ""
)