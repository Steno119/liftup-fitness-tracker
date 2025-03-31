package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.AuthUseCases
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginEvent
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authUseCases: AuthUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    // TODO: Actually connect this up to our DB and save in a singleton of some sort
    fun onLoginEvent(loginEvent: LoginEvent) {
        when(loginEvent) {
            is LoginEvent.ClickLogin -> {
                _uiState.update {
                    it.copy(
                        loading = true
                    )
                }
                verifyLogin()
            }
            is LoginEvent.ChangePassword -> {
                _uiState.update {
                    it.copy(
                        password = loginEvent.password
                    )
                }
                checkLoginEnabled()
            }
            is LoginEvent.ChangeEmail -> {
                _uiState.update {
                    it.copy(
                        email = loginEvent.email
                    )
                }
                checkLoginEnabled()
            }
        }
    }

    private fun verifyLogin() {
        viewModelScope.launch {
            try {
                val response = authUseCases.loginRegister(
                    username = uiState.value.email,
                    password = uiState.value.password,
                    newUser = false
                )
                _uiState.value.password.clear()
                if (response.data != null) {
                    _uiState.update {
                        it.copy(
                            loading = false,
                            success = response.data,
                            errorMessage = ""
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            loading = false,
                            errorMessage = "Invalid credentials: ${response.message}"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        loading = false,
                        errorMessage = "Unexpected error"
                    )
                }
            }
        }
    }

    private fun checkLoginEnabled() {
        _uiState.update {
            it.copy(
                isLoginEnabled = isValidInput()
            )
        }
    }

    // TODO: Implement a better valid input check and add informative error messages
    private fun isValidInput(): Boolean {
        val state = _uiState.value
        return state.email.isNotBlank()
                && state.password.size >= 6
                && state.email.contains('@')
                && state.email.contains('.')
                && state.email.indexOf('@') < state.email.indexOf('.')
                && state.email.toCharArray().any { c -> c.toInt() in 0..127 }
                && state.password.toCharArray().any { c -> c.toInt() in 0..127 }
    }
}