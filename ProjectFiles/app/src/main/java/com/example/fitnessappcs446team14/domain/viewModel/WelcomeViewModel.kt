package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.AuthUseCases
import com.example.fitnessappcs446team14.ui.pages.welcome.userActions.WelcomeUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    authUseCases: AuthUseCases
): ViewModel() {
    private val _uiState = MutableStateFlow(WelcomeUIState())
    val uiState: StateFlow<WelcomeUIState> = _uiState

    init {
        viewModelScope.launch {
            val response = authUseCases.authUC()
            _uiState.update {
                it.copy(authenticated = response.data == true)
            }
        }
    }
}