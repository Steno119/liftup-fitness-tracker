package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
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

    fun onProfileEvent(profileEvent: ProfileEvent) {
        when (profileEvent) {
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
            ProfileEvent.FlipFakeSetting -> {
                onFlipFakeSettingClicked()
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
        _uiState.update {
            it.copy(
                name = "John Doe",
                email = "jdoe4@gmail.com",
                username = "jdoe4",
                fakeSetting = true
            )
        }
    }

    private fun onFlipFakeSettingClicked() {
        _uiState.update {
            it.copy(
                fakeSetting = !it.fakeSetting
            )
        }
    }
}