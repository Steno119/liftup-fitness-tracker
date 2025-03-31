package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.AuthUseCases
import com.example.fitnessappcs446team14.ui.pages.register.userActions.RegisterEvent
import com.example.fitnessappcs446team14.ui.pages.register.userActions.RegisterUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authUseCases: AuthUseCases
) : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState

    fun onRegisterEvent(registerEvent: RegisterEvent) {
        when(registerEvent) {
            is RegisterEvent.ChangeName -> {
                _uiState.update {
                    it.copy(
                        name = registerEvent.name
                    )
                }
                checkValidInput()
            }
            is RegisterEvent.ChangeEmail -> {
                _uiState.update {
                    it.copy(
                        email = registerEvent.email
                    )
                }
                checkValidInput()
            }
            is RegisterEvent.ChangePassword -> {
                _uiState.update {
                    it.copy(
                        password = registerEvent.password
                    )
                }
                checkValidInput()
            }
            is RegisterEvent.ChangeConfirmPassword -> {
                _uiState.update {
                    it.copy(
                        confirmPassword = registerEvent.confirmPassword
                    )
                }
                checkValidInput()
            }
            RegisterEvent.Register -> {
                _uiState.update {
                    it.copy(
                        loading = true
                    )
                }
                validRegisterData()
            }
        }
    }

    private fun validRegisterData() {
        if (_uiState.value.password != _uiState.value.confirmPassword) {
            _uiState.update {
                it.copy(
                    loading = false,
                    errorMessage = "Passwords do not match"
                )
            }
        } else {
            verifyRegister()
            _uiState.value.password.clear()
            _uiState.value.confirmPassword.clear()
        }
    }

    private fun verifyRegister() {
        viewModelScope.launch {
            try {
                val response = authUseCases.loginRegister(
                    username = uiState.value.email,
                    password = uiState.value.password,
                    newUser = true
                )
                if (response.data == true) {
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
                            errorMessage = "Invalid register"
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

    private fun checkValidInput() {
        _uiState.update {
            it.copy(
                isRegisterEnabled = isValidInput()
            )
        }
    }

    // TODO: Implement a better valid input check and add informative error messages
    private fun isValidInput(): Boolean {
        val state = _uiState.value
        return state.email.isNotBlank()
                && state.name.isNotBlank()
                && state.password.size >= 6
                && state.confirmPassword == state.password
                && state.email.contains('@')
                && state.email.contains('.')
                && state.email.indexOf('@') < state.email.indexOf('.')
                && state.email.toCharArray().any { c -> c.toInt() in 0..127 }
                && state.password.toCharArray().any { c -> c.toInt() in 0..127 }
    }
}