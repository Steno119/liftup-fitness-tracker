package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FriendsUseCases
import com.example.fitnessappcs446team14.types.FriendRequestAction
import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileEvent
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileUIState
import kotlinx.coroutines.launch

@HiltViewModel
class ViewProfileViewModel @Inject constructor(
    private val friendsUseCases: FriendsUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewProfileUIState())
    val uiState: StateFlow<ViewProfileUIState> = _uiState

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

    fun onViewProfileEvent(viewProfileEvent: ViewProfileEvent) {
        when(viewProfileEvent) {
            is ViewProfileEvent.GetProfile -> {
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(
                            ProfileName = viewProfileEvent.uid,
                            ProfileId = viewProfileEvent.uid
                        )
                    }
                }
            }
            is ViewProfileEvent.GetKPIs -> {
                viewModelScope.launch {
                    // TODO: Connect this to backend
                    // In the meantime, just fake set the KPIs
                    _uiState.update {
                        it.copy(
                            KPIs = listOf(
                                KpiItem("Workouts", "10", "In the Past 14 Days"),
                                KpiItem("Calories Burned", "1000", "In the Past 14 Days"),
                                KpiItem("Average Heart Rate", "100", "In the Past 14 Days"),
                            )
                        )
                    }
                }
            }
            is ViewProfileEvent.GetIsFriendOrRequested -> {
                viewModelScope.launch {
                    val response = friendsUseCases.checkFriendStatus(
                        targetUser = viewProfileEvent.uid
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to check friend status"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            isFriend = response.data.is_friend,
                            isRequested = response.data.is_requested
                        )
                    }
                }
            }
            is ViewProfileEvent.GetWorkouts -> {
                viewModelScope.launch {
                    val response = friendsUseCases.getFriendWorkouts(
                        user = viewProfileEvent.uid
                    )

                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve friend's workouts"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            PastWorkouts = response.data
                        )
                    }
                }
            }
            is ViewProfileEvent.AddFriend -> {
                viewModelScope.launch {
                    val addFriendResponse = friendsUseCases.updateFriendRequest(
                        targetUser = viewProfileEvent.uid,
                        action = FriendRequestAction.SEND,
                    )
                    if (addFriendResponse.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = addFriendResponse.message?: "Failed to send friend request"
                        )
                        // don't return because we want to refresh status regardless
                    }
                    // refresh friend status
                    onViewProfileEvent(ViewProfileEvent.GetIsFriendOrRequested(viewProfileEvent.uid))
                }
            }
            is ViewProfileEvent.RemoveRequest -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = viewProfileEvent.uid,
                        action = FriendRequestAction.UNSEND,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to remove friend request"
                        )
                        // don't return because we want to refresh status regardless
                    }
                    // refresh friend status
                    onViewProfileEvent(ViewProfileEvent.GetIsFriendOrRequested(viewProfileEvent.uid))
                }
            }
            is ViewProfileEvent.RemoveFriend -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = viewProfileEvent.uid,
                        action = FriendRequestAction.REMOVE,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to remove friend"
                        )
                        // don't return because we want to refresh status regardless
                    }
                    // refresh friend status
                    onViewProfileEvent(ViewProfileEvent.GetIsFriendOrRequested(viewProfileEvent.uid))
                }
            }
        }
    }
}