package com.example.fitnessappcs446team14.ui.pages.login.userActions

import com.example.fitnessappcs446team14.types.Password

data class LoginUiState(
    val email: String = "",
    val password: Password = Password(),
    val loading: Boolean = false,
    val success: Boolean = false,
    val isLoginEnabled: Boolean = false,
    val errorMessage: String = ""
)