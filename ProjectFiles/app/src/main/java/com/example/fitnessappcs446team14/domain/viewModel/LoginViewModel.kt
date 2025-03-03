package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.types.Password
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginEvent
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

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
        // PlaceHolder
        if (_uiState.value.email == "test@example.com" &&
            _uiState.value.password == Password("password".toCharArray())
        ) {
            _uiState.value.password.clear()
            _uiState.update {
                it.copy(
                    loading = false,
                    success = true,
                    errorMessage = ""
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    loading = false,
                    errorMessage = "Invalid credentials"
                )
            }
        }

        viewModelScope.launch {
            /* call repo */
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
        return state.email.isNotBlank() && state.password.size >= 6
    }
}