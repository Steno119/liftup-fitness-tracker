package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileEvent
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenManager: TokenManager
): ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState

    fun onProfileEvent(profileEvent: ProfileEvent) {
        when (profileEvent) {
            ProfileEvent.Logout -> {
                onLogoutClicked()
            }
            ProfileEvent.GetInfo -> {
                onGetInfoClicked()
            }
            ProfileEvent.flipFakeSetting -> {
                onFlipFakeSettingClicked()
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