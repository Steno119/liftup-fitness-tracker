package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsEvent
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsUIState
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeEvent
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
//    private val workoutUseCases: WorkoutUseCases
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
                // TODO: Implement this
                // viewModelScope.launch {
                //     val response = workoutUseCases.getWorkoutById(
                //         id = detailsEvent.workoutId
                //     )
                //     if (response.data == null) {
                //         showSnackbar(
                //             type = SnackbarType.ERROR,
                //             message = response.message?: "Failed to retrieve workout details"
                //         )
                //         return@launch
                //     }
                // Otherwise we check if the workout is public or not using isPublic
                //     if (response.data.isPublic) {
                //         moveToView(response.data.id)
                //     } else {
                //         showSnackbar(
                //             type = SnackbarType.ERROR,
                //             message = "Workout is private"
                //         )
                //     }
                // }

                // This is a placeholder for the above code
                homeEvent.moveToView(homeEvent.workoutId)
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
        }
    }
    }