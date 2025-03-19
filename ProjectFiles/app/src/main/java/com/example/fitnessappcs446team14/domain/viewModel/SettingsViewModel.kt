package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import com.example.fitnessappcs446team14.ui.pages.settings.userActions.SettingsEvent
import com.example.fitnessappcs446team14.ui.pages.settings.userActions.SettingsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(): ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState

    fun onSettingsEvent(settingsEvent: SettingsEvent) {
        when (settingsEvent) {
            SettingsEvent.Logout -> {
                onLogoutClicked()
            }
        }
    }

    private fun onLogoutClicked() {
        _uiState.update {
            it.copy(
                logout = true
            )
        }
    }
}