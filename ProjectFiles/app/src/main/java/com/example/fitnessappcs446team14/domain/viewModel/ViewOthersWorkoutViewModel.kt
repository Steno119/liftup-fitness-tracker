package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.CurrentTime
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ViewOthersWorkoutViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewOthersWorkoutUIState())
    val uiState: StateFlow<ViewOthersWorkoutUIState> = _uiState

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

    fun onViewOthersWorkout(viewOthersWorkoutEvent: ViewOthersWorkoutEvent) {
        when(viewOthersWorkoutEvent) {
            is ViewOthersWorkoutEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is ViewOthersWorkoutEvent.GetWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutById(
                        id = viewOthersWorkoutEvent.workoutId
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
                            workout = response.data
                        )
                    }
                }
            }
            is ViewOthersWorkoutEvent.AddWorkoutToSelf -> {
                viewModelScope.launch {
                    val currentTime = CurrentTime()
                    val workoutToCopy = uiState.value.workout?.copy(
                        id = "",
                        yearMonth = currentTime.yearMonth,
                        day = currentTime.day,
                        startTime = currentTime.time,
                        endTime = currentTime.oneHourLater,
                    )
                    if (workoutToCopy == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = "An unexpected error has occurred"
                        )
                        return@launch
                    }

                    val response = workoutUseCases.addWorkout(
                        workout = workoutToCopy
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to copy workout"
                        )
                        return@launch
                    }
                    viewOthersWorkoutEvent.moveToDetails(response.data)
                }
            }
        }
    }
}