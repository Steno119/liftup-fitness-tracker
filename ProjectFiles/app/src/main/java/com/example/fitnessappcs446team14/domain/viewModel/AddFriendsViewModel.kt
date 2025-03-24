package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.types.RequestedFriend
import com.example.fitnessappcs446team14.types.SearchedUser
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
//    private val friendUseCases: friendUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddFriendsUIState())
    val uiState: StateFlow<AddFriendsUIState> = _uiState

    fun onAddFriendsEvent(addFriendsEvent: AddFriendsEvent) {
        when(addFriendsEvent) {
            is AddFriendsEvent.GetFriendRequests -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getFriendRequests(
//                        user = Constants.TEST_USERNAME // TODO: update this user
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just return a fake list of friend requests
                        _uiState.update {
                            it.copy(
                                requests = listOf(
                                    RequestedFriend("John Doe", "0"),
                                    RequestedFriend("Jane Doe", "1"),
                                    RequestedFriend("Justin Metivier", "2"),
                                    RequestedFriend("Nicholas Sweerts", "3"),
                                    RequestedFriend("Stone Hu", "4"),
                                    RequestedFriend("Dom Boyle", "5"),
                                    RequestedFriend("Ronaz", "6"),
                                    RequestedFriend("Franklin", "7"),
                                    RequestedFriend("Kai", "8"),
                                    RequestedFriend("Kai1", "9"),
                                    RequestedFriend("Kai2", "10"),
                                )
                            )
                        }
                    }
                }
            }
            is AddFriendsEvent.SearchUsers -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.searchUsers(
//                        user = Constants.TEST_USERNAME, // TODO: update this user
//                        query = addFriendsEvent.query
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just return a fake list of searched users
                        _uiState.update {
                            it.copy(
                                searchedUsers = listOf(
                                    SearchedUser("John Doe", "0", true, false),
                                    SearchedUser("Jane Doe", "1", false, true),
                                    SearchedUser("Justin Metivier", "2", false, false),
                                ),
                            )
                        }
                    }
                }
            }
            is AddFriendsEvent.SendFriendRequest -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.sendFriendRequest(
//                        user = Constants.TEST_USERNAME, // TODO: update this user
//                        uid = addFriendsEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just update the UI to reflect the change
                        _uiState.update {
                            it.copy(
                                searchedUsers = it.searchedUsers.map {
                                    if (it.uid == addFriendsEvent.uid) {
                                        it.copy(isRequested = true)
                                    } else {
                                        it
                                    }
                                }
                            )
                        }
                    }
                }
            }
            is AddFriendsEvent.RemoveOutgoingFriendRequest -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.removeOutgoingFriendRequest(
//                        user = Constants.TEST_USERNAME, // TODO: update this user
//                        uid = addFriendsEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just update the UI to reflect the change
                        _uiState.update {
                            it.copy(
                                searchedUsers = it.searchedUsers.map {
                                    if (it.uid == addFriendsEvent.uid) {
                                        it.copy(isRequested = false)
                                    } else {
                                        it
                                    }
                                }
                            )
                        }
                    }
                }
            }
            is AddFriendsEvent.AcceptFriendRequest -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.acceptFriendRequest(
//                        user = Constants.TEST_USERNAME, // TODO: update this user
//                        uid = addFriendsEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just update the UI to reflect the change
                        _uiState.update {
                            it.copy(
                                requests = it.requests.filter { it.uid != addFriendsEvent.uid }
                            )
                        }
                    }
                }
            }
            is AddFriendsEvent.RejectFriendRequest -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.rejectFriendRequest(
//                        user = Constants.TEST_USERNAME, // TODO: update this user
//                        uid = addFriendsEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just update the UI to reflect the change
                        _uiState.update {
                            it.copy(
                                requests = it.requests.filter { it.uid != addFriendsEvent.uid }
                            )
                        }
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