package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.KpiItem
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
    private val workoutUseCases: WorkoutUseCases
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

            is HomeEvent.getHasRequests -> {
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
                //     _uiState.value = DetailsUIState(
                //         currentWorkout = response.data
                //     )
                // }
                _uiState.update {
                    it.copy(
                        hasRequests = true
                    )
                }
            }

            is HomeEvent.getKPIs -> {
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
                //     _uiState.value = DetailsUIState(
                //         KPIs = response.data
                //     )
                // }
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