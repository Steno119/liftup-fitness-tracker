package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FriendsUseCases
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeEvent
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases,
    private val friendsUseCases: FriendsUseCases,
    private val profileUseCases: ProfileUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUIState())
    val uiState: StateFlow<HomeUIState> = _uiState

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

    fun onHomeEvent(homeEvent: HomeEvent) {
        when (homeEvent) {
            is HomeEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }

            is HomeEvent.CheckValidWorkout -> {
                 viewModelScope.launch {
                     val response = workoutUseCases.getWorkoutById(
                         id = homeEvent.workoutId
                     )
                     if (response.data == null) {
                         showSnackbar(
                             type = SnackbarType.ERROR,
                             message = response.message ?: "Failed to retrieve workout details"
                         )
                         return@launch
                     }
                     homeEvent.moveToView(response.data.id)
                 }
            }

            is HomeEvent.openSearchWorkout -> {
                _uiState.update {
                    it.copy(
                        showSearchWorkout = true
                    )
                }
            }

            is HomeEvent.closeSearchWorkout -> {
                _uiState.update {
                    it.copy(
                        showSearchWorkout = false
                    )
                }
            }

            is HomeEvent.getHasRequests -> {
                 viewModelScope.launch {
                     val response = friendsUseCases.getFriendRequests()
                     if (response.data.isNullOrEmpty()) {
                         // just don't show red dot if this fails
                         _uiState.update {
                             it.copy(
                                 hasRequests = false
                             )
                         }
                         return@launch
                     }
                     _uiState.update {
                         it.copy(
                             hasRequests = true
                         )
                     }
                 }
            }

            is HomeEvent.getKPIs -> {
                viewModelScope.launch {
                    val response = profileUseCases.getUserProfile()
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = "Failed to retrieve KPIs"
                        )
                        return@launch
                    }
                    _uiState.update { it.copy(
                        KPIs = response.data.first
                    ) }
                }
            }

            is HomeEvent.getNextWorkout -> {
                 viewModelScope.launch {
                     val response = workoutUseCases.getNextWorkout()
                     // don't need error checking: UI expects nullable data and handles this case

                     _uiState.update {
                         it.copy(
                             nextWorkout = response.data
                         )
                     }
                 }
            }
        }
    }
}