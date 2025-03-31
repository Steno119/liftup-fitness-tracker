package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileEvent
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenManager: TokenManager,
    private val profileUseCases: ProfileUseCases
): ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState

    private fun showSnackbar(type: SnackbarType, message: String) {
        _uiState.update {
            it.copy(
                snackbarState = SnackbarState(
                    showMessage = true,
                    type = type,
                    message = message,
                )
            )
        }
    }

    fun onProfileEvent(profileEvent: ProfileEvent) {
        when (profileEvent) {
            ProfileEvent.DismissSnackbar -> {
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(
                            snackbarState = SnackbarState()
                        )
                    }
                }
            }
            ProfileEvent.Edit -> {
                if (_uiState.value.editing) {
                    onSaveEdit()
                } else {
                    _uiState.update {
                        it.copy(
                            editing = !it.editing
                        )
                    }
                }
            }
            ProfileEvent.Logout -> {
                onLogoutClicked()
            }
            ProfileEvent.GetInfo -> {
                onGetInfoClicked()
            }
            ProfileEvent.FlipKpiPrivacySetting -> {
                viewModelScope.launch {
                    val current = uiState.value.kpiPrivacy
                    val response = profileUseCases.setUserPrivacy(isKpi = true, public = !current)
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to update setting"
                        )
                        return@launch
                    }
                    _uiState.update { it.copy(
                        kpiPrivacy = !current
                    ) }
                }
            }
            ProfileEvent.FlipWorkoutPrivacySetting -> {
                viewModelScope.launch {
                    val current = uiState.value.workoutPrivacy
                    val response = profileUseCases.setUserPrivacy(isKpi = false, public = !current)
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to update setting"
                        )
                        return@launch
                    }
                    _uiState.update { it.copy(
                        workoutPrivacy = !current
                    ) }
                }
            }
            is ProfileEvent.ChangeName -> {
                _uiState.update {
                    it.copy(
                        name = profileEvent.name
                    )
                }
            }
            is ProfileEvent.ChangeEmail -> {
                _uiState.update {
                    it.copy(
                        email = profileEvent.email
                    )
                }
            }
            is ProfileEvent.ChangeUsername -> {
                _uiState.update {
                    it.copy(
                        username = profileEvent.username
                    )
                }
            }
        }
    }

    private fun onSaveEdit() {
        viewModelScope.launch {
            val response = profileUseCases.saveEditProfile(
                _uiState.value.name,
                _uiState.value.email,
                _uiState.value.username
            )
            if (response.data == true) {
                _uiState.update {
                    it.copy(
                        editing = !it.editing,
                        error = ""
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        error = response.message ?: "Failed to save profile changes"
                    )
                }
            }
        }
    }

    private fun onLogoutClicked() {
        tokenManager.clearToken()
        _uiState.update {
            it.copy(
                logout = true
            )
        }
    }

    private fun onGetInfoClicked() {
        viewModelScope.launch {
            val response = profileUseCases.getUserProfile()
            if (response.data == null) {
                return@launch
            }
            _uiState.update { it.copy(
                name = response.data.second.username,
                workoutPrivacy = response.data.second.public,
                kpiPrivacy = response.data.second.kpi_public,
            ) }
        }
    }
}