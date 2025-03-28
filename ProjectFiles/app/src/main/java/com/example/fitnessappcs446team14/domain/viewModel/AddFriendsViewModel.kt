package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FriendsUseCases
import com.example.fitnessappcs446team14.types.FriendRequestAction
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.addFriends.userActions.AddFriendsEvent
import com.example.fitnessappcs446team14.ui.pages.addFriends.userActions.AddFriendsUIState
import kotlinx.coroutines.launch

@HiltViewModel
class AddFriendsViewModel @Inject constructor(
    private val friendsUseCases: FriendsUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddFriendsUIState())
    val uiState: StateFlow<AddFriendsUIState> = _uiState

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

    fun onAddFriendsEvent(addFriendsEvent: AddFriendsEvent) {
        when(addFriendsEvent) {
            is AddFriendsEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is AddFriendsEvent.GetFriendRequests -> {
                viewModelScope.launch {
                    val response = friendsUseCases.getFriendRequests()
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve friend requests"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            requests = response.data
                        )
                    }
                }
            }
            is AddFriendsEvent.SearchUsers -> {
                viewModelScope.launch {
                    // if search key is empty, don't call the backend
                    if (addFriendsEvent.query == "") {
                        _uiState.update {
                            it.copy(
                                searchedUsers = emptyList()
                            )
                        }
                        return@launch
                    }
                    val response = friendsUseCases.searchUsers(
                        searchKey = addFriendsEvent.query
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve find users"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            searchedUsers = response.data
                        )
                    }
                }
            }
            is AddFriendsEvent.SendFriendRequest -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = addFriendsEvent.uid,
                        action = FriendRequestAction.SEND,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to send friend request"
                        )
                        return@launch
                    }
                    val newSearchedUserMap = _uiState.value.searchedUsers.map { user ->
                        if (user.uid == addFriendsEvent.uid) {
                            user.copy(isRequested = true)
                        } else {
                            user
                        }
                    }
                    _uiState.update {
                        it.copy(searchedUsers = newSearchedUserMap)
                    }
                }
            }
            is AddFriendsEvent.RemoveOutgoingFriendRequest -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = addFriendsEvent.uid,
                        action = FriendRequestAction.UNSEND,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to remove friend request"
                        )
                        return@launch
                    }
                    val newSearchedUserMap = _uiState.value.searchedUsers.map { user ->
                        if (user.uid == addFriendsEvent.uid) {
                            user.copy(isRequested = false)
                        } else {
                            user
                        }
                    }
                    _uiState.update {
                        it.copy(searchedUsers = newSearchedUserMap)
                    }
                }
            }
            is AddFriendsEvent.AcceptFriendRequest -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = addFriendsEvent.uid,
                        action = FriendRequestAction.ACCEPT,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to accept friend request"
                        )
                        return@launch
                    }
                    val newSearchedUserMap = _uiState.value.searchedUsers.map { user ->
                        if (user.uid == addFriendsEvent.uid) {
                            user.copy(isRequested = false, isFriend = true)
                        } else {
                            user
                        }
                    }
                    val newRequestsList = _uiState.value.requests.filter {
                        it.uid != addFriendsEvent.uid
                    }
                    _uiState.update {
                        it.copy(
                            searchedUsers = newSearchedUserMap,
                            requests = newRequestsList,
                        )
                    }
                }
            }
            is AddFriendsEvent.RejectFriendRequest -> {
                viewModelScope.launch {
                    val response = friendsUseCases.updateFriendRequest(
                        targetUser = addFriendsEvent.uid,
                        action = FriendRequestAction.DECLINE,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to reject friend request"
                        )
                        return@launch
                    }
                    val newSearchedUserMap = _uiState.value.searchedUsers.map { user ->
                        if (user.uid == addFriendsEvent.uid) {
                            user.copy(isRequested = false, isFriend = false)
                        } else {
                            user
                        }
                    }
                    val newRequestsList = _uiState.value.requests.filter {
                        it.uid != addFriendsEvent.uid
                    }
                    _uiState.update {
                        it.copy(
                            searchedUsers = newSearchedUserMap,
                            requests = newRequestsList,
                        )
                    }
                }
            }
            is AddFriendsEvent.OpenSearchBar -> {
                _uiState.update {
                    it.copy(
                        isSearching = true
                    )
                }
            }
            is AddFriendsEvent.CloseSearchBar -> {
                _uiState.update {
                    it.copy(
                        isSearching = false
                    )
                }
            }
        }
    }
}