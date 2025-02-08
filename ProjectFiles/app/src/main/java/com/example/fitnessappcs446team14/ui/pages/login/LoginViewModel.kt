package com.example.fitnessappcs446team14.ui.pages.login

import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun onEmailChanged(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail, isLoginEnabled = isValidInput(newEmail, _uiState.value.password))
    }

    fun onPasswordChanged(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword, isLoginEnabled = isValidInput(_uiState.value.email, newPassword))
    }

    // TODO: Actually connect this up to our DB and save in a singleton of some sort
    fun onLoginClick(navHostController: NavHostController) {
        if (_uiState.value.email == "test@example.com" && _uiState.value.password == "password") {
            navHostController.navigate("home") {
                popUpTo("login") { inclusive = true }
            }
        } else {
            _uiState.value = _uiState.value.copy(errorMessage = "Invalid credentials")
        }
    }

    // TODO: Implement a better valid input check and add informative error messages
    private fun isValidInput(email: String, password: String): Boolean {
        return email.isNotBlank() && password.length >= 6
    }
}
