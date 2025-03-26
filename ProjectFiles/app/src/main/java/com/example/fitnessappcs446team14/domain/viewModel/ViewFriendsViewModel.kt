package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.types.Friend
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsEvent
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsUIState
import kotlinx.coroutines.launch

@HiltViewModel
class ViewFriendsViewModel @Inject constructor(
//    private val friendUseCases: friendUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewFriendsUIState())
    val uiState: StateFlow<ViewFriendsUIState> = _uiState

    fun onViewFriendsEvent(viewFriendsEvent: ViewFriendsEvent) {
        when(viewFriendsEvent) {
            is ViewFriendsEvent.GetFriends -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getFriends(
//                        user = Constants.TEST_USERNAME // TODO: update this user
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just return a fake list of friends
                        _uiState.update {
                            it.copy(
                                friends = listOf(
                                    Friend("John Doe", "0"),
                                    Friend("Jane Doe", "1"),
                                    Friend("Justin Metivier", "2"),
                                    Friend("Nicholas Sweerts", "3"),
                                    Friend("Stone Hu", "4"),
                                    Friend("Dom Boyle", "5"),
                                    Friend("Ronaz", "6"),
                                    Friend("Franklin", "7"),
                                    Friend("Kai", "8"),
                                    Friend("Kai1", "9"),
                                    Friend("Kai2", "10"),
                                )
                            )
                        }

                    }
                }
            }
            is ViewFriendsEvent.CheckFriendRequests -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getFriendRequests(
//                        user = Constants.TEST_USERNAME // TODO: update this user
//                    )

                    if (true) { // TODO: Was response.data == null
                        _uiState.update {
                            it.copy(
                                hasFriendRequests = true // For testing the red dot on the add section
                            )
                        }
                    }
                }
            }
        }
    }
}