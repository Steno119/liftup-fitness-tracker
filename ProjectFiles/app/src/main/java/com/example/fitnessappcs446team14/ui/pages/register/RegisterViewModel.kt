package com.example.fitnessappcs446team14.ui.pages.register

import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState

    fun onNameChanged(newName: String) {
        _uiState.value = _uiState.value.copy(name = newName, isRegisterEnabled = isValidInput())
    }

    fun onEmailChanged(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail, isRegisterEnabled = isValidInput())
    }

    fun onPasswordChanged(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword, isRegisterEnabled = isValidInput())
    }

    fun onConfirmPasswordChanged(newConfirmPassword: String) {
        _uiState.value = _uiState.value.copy(confirmPassword = newConfirmPassword, isRegisterEnabled = isValidInput())
    }

    // TODO: Actually connect this up to our DB and save in a singleton of some sort
    fun onRegisterClick(navHostController: NavHostController) {
        if (_uiState.value.password == _uiState.value.confirmPassword) {
            navHostController.navigate("home") {
                popUpTo("login") { inclusive = true }
            }
        } else {
            _uiState.value = _uiState.value.copy(errorMessage = "Passwords do not match")
        }
    }

    // TODO: Implement a better valid input check and add informative error messages
    private fun isValidInput(): Boolean {
        val state = _uiState.value
        return state.name.isNotBlank() &&
                state.email.isNotBlank() &&
                state.password.length >= 6 &&
                state.confirmPassword == state.password
    }
}
