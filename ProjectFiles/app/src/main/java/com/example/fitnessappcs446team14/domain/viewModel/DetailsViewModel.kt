package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.useCase.ExerciseUseCases
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsEvent
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsUIState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases,
    private val exerciseUseCases: ExerciseUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUIState())
    val uiState: StateFlow<DetailsUIState> = _uiState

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

    fun onDetailsEvent(detailsEvent: DetailsEvent) {
        when (detailsEvent) {
            is DetailsEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }

            is DetailsEvent.GetDetails -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutById(
                        id = detailsEvent.workoutId
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message ?: "Failed to retrieve workout details"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            currentWorkout = response.data
                        )
                    }
                }
            }

            is DetailsEvent.EditWorkout -> {
                for (exercise in detailsEvent.workout.exercises) {
                    for (metric in exercise.kpis) {
                        if (!metric.value.all { it.isDigit() }) {
                            showSnackbar(
                                type = SnackbarType.ERROR,
                                message = "Metrics must be numbers only."
                            )
                            return
                        }
                    }
                }
                _uiState.update {
                    it.copy(
                        currentWorkout = detailsEvent.workout
                    )
                }
            }

            is DetailsEvent.DeleteWorkout -> {
                viewModelScope.launch {
                    val deleteWorkoutResponse = workoutUseCases.deleteWorkoutById(
                        id = detailsEvent.workoutId
                    )
                    if (deleteWorkoutResponse is Resource.Error) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = deleteWorkoutResponse.message ?: "Failed to remove workout"
                        )
                        return@launch
                    }
                    // only navigate out if successful
                    detailsEvent.navigate()
                }
            }

            is DetailsEvent.SaveWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.updateWorkoutById(
                        workout = detailsEvent.workout
                    )
                    if (response.data != true) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message ?: "Failed to save workout"
                        )
                        return@launch
                    }
                    // only navigate out if successful
                    detailsEvent.navigate()
                }
            }

            is DetailsEvent.GetExercises -> {
                viewModelScope.launch {
                    val response = exerciseUseCases.getUserExercises()
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message ?: "Failed to retrieve exercises"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            exercises = response.data
                        )
                    }
                }
            }

            is DetailsEvent.CreateExercises -> {
                for (exercise in detailsEvent.exercise.kpis) { // Fixed detailsEvent.workout -> detailsEvent.exercise
                    if (!exercise.value.all { it.isDigit() }) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = "Metrics must be numbers only."
                        )
                        return@launch
                    }
                }
                viewModelScope.launch {
                    val response = exerciseUseCases.addExercise(detailsEvent.exercise)
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message ?: "Failed to create exercise"
                        )
                        return@launch
                    }
                    detailsEvent.moveToCreateExercise(response.data)
                }
            }
        }
    }
}