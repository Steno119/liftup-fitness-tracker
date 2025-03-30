package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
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
    private val workoutUseCases: WorkoutUseCases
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
        when(detailsEvent) {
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
                            message = response.message?: "Failed to retrieve workout details"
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
                            message = deleteWorkoutResponse.message?: "Failed to remove workout"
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
                            message = response.message?: "Failed to save workout"
                        )
                        return@launch
                    }
                    // only navigate out if successful
                    detailsEvent.navigate()
                }
            }
            is DetailsEvent.GetExercises -> {
                // TODO: Implement get exercises
                // viewModelScope.launch {
                //     val response = workoutUseCases.getExercises()
                //     if (response.data == null) {
                //         showSnackbar(
                //             type = SnackbarType.ERROR,
                //             message = response.message?: "Failed to retrieve exercises"
                //         )
                //         return@launch
                //     }
                //     _uiState.value = DetailsUIState(
                //         exercises = response.data
                //     )
                // }
                // For now, just send back fake data
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(
                            exercises = listOf(
                                Exercise(
                                    name = "Bench Press3",
                                    kpis = listOf(
                                        Metric(
                                            name = KpiType.SETS,
                                            value = "",
                                            unit = KpiUnit.SETS
                                        ),
                                        Metric(
                                            name = KpiType.REPS,
                                            value = "",
                                            unit = KpiUnit.REPS
                                        ),
                                        Metric(
                                            name = KpiType.WEIGHT,
                                            value = "",
                                            unit = KpiUnit.KG
                                        )
                                    ),
                                    id = "1"
                                ),
                                Exercise(
                                    name = "Squat3",
                                    kpis = listOf(
                                        Metric(
                                            name = KpiType.SETS,
                                            value = "",
                                            unit = KpiUnit.SETS
                                        ),
                                        Metric(
                                            name = KpiType.REPS,
                                            value = "",
                                            unit = KpiUnit.REPS
                                        ),
                                        Metric(
                                            name = KpiType.WEIGHT,
                                            value = "",
                                            unit = KpiUnit.KG
                                        )
                                    ),
                                    id = "2"
                                ),
                                Exercise(
                                    name = "Deadlift3",
                                    kpis = listOf(
                                        Metric(
                                            name = KpiType.SETS,
                                            value = "",
                                            unit = KpiUnit.SETS
                                        ),
                                        Metric(
                                            name = KpiType.REPS,
                                            value = "",
                                            unit = KpiUnit.REPS
                                        ),
                                        Metric(
                                            name = KpiType.WEIGHT,
                                            value = "",
                                            unit = KpiUnit.KG
                                        )
                                    ),
                                    id = "3"
                                )
                            )
                        )
                    }
                    println("Got exercises")
                    println(_uiState.value.exercises)
                }
            }
            is DetailsEvent.CreateExercises -> {
                // At this point, we don't have a backend to create exercises with, so we'll just show a success Snackbar
                // TODO: Implement create exercises
                showSnackbar(
                    type = SnackbarType.SUCCESS,
                    message = "Exercise created successfully",
                )

                detailsEvent.moveToCreateExercise("0")
            }
        }
    }
}