package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FriendsUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsEvent
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsUIState
import kotlinx.coroutines.launch

@HiltViewModel
class ViewFriendsViewModel @Inject constructor(
    private val friendsUseCases: FriendsUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewFriendsUIState())
    val uiState: StateFlow<ViewFriendsUIState> = _uiState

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

    fun onViewFriendsEvent(viewFriendsEvent: ViewFriendsEvent) {
        when(viewFriendsEvent) {
            is ViewFriendsEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is ViewFriendsEvent.GetFriends -> {
                viewModelScope.launch {
                    val response = friendsUseCases.getFriends()
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve friends list"
                        )

                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            friends = response.data
                        )
                    }
                }
            }
            is ViewFriendsEvent.CheckFriendRequests -> {
                viewModelScope.launch {
                    val response = friendsUseCases.getFriendRequests()
                    // checks to see if red dot should be rendered on friend requests button
                    // don't need error checking here, just don't show red dot if error
                    _uiState.update {
                        it.copy(
                            hasFriendRequests = !response.data.isNullOrEmpty()
                        )
                    }
                }
            }
        }
    }
}