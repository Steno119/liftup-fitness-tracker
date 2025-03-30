package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.types.WorkoutItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutUIState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class AddWorkoutViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddWorkoutUIState())
    val uiState: StateFlow<AddWorkoutUIState> = _uiState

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

    fun onAddWorkoutEvent(addWorkoutEvent: AddWorkoutEvent) {
        when(addWorkoutEvent) {
            is AddWorkoutEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is AddWorkoutEvent.AddWorkout -> {
                // If a template is selected, use the template's exercises but with the new workout's other details
                val newWorkout = addWorkoutEvent.currentTemplate?.let {
                    addWorkoutEvent.newWorkout.copy(
                        exercises = it.exercises
                    )
                } ?: addWorkoutEvent.newWorkout
                viewModelScope.launch {
                    val response = workoutUseCases.addWorkout(
                        workout = newWorkout
                    )

                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to create workout",
                        )
                        return@launch
                    }

                    // Note: can't show success Snackbar here because we navigate away from the page
                    addWorkoutEvent.moveToDetails(response.data)
                }
            }
            is AddWorkoutEvent.UpdateWorkoutName -> {
                _uiState.update {
                    it.copy(
                        workoutName = addWorkoutEvent.workoutName
                    )
                }
            }
            is AddWorkoutEvent.UpdateDate -> {
                _uiState.update {
                    it.copy(
                        date = addWorkoutEvent.date
                    )
                }
            }
            is AddWorkoutEvent.UpdateStartTime -> {
                _uiState.update {
                    it.copy(
                        startTime = addWorkoutEvent.startTime
                    )
                }
            }
            is AddWorkoutEvent.UpdateEndTime -> {
                _uiState.update {
                    it.copy(
                        endTime = addWorkoutEvent.endTime
                    )
                }
            }
            is AddWorkoutEvent.ChooseTemplate -> {
                _uiState.update {
                    it.copy(
                        currentTemplate = addWorkoutEvent.template
                    )
                }
            }
            is AddWorkoutEvent.GetTemplates -> {
//                viewModelScope.launch {
//                    val response = workoutUseCases.getWorkouts() // TODO: Implement get templates
//
//                    if (response.data == null) {
//                        showSnackbar(
//                            type = SnackbarType.ERROR,
//                            message = response.message?: "Failed to retrieve templates",
//                        )
//                        return@launch
//                    }
//
//                    _uiState.update {
//                        it.copy(
//                            Templates = response.data
//                        )
//                    }
//                }
                // At this point, we don't have a backend to get templates from, so we'll just return a fake list of templates
                _uiState.update {
                    it.copy(
                        Templates = listOf(
                            WorkoutItem(
                                id = "0",
                                yearMonth = "2025-03",
                                day = 30,
                                startTime = "10:00 AM",
                                endTime = "11:00 AM",
                                workoutName = "Legs",
                                exercises = listOf(
                                    Exercise(
                                        name = "Squats",
                                        listOf(
                                            Metric(KpiType.REPS, "", KpiUnit.REPS),
                                            Metric(KpiType.WEIGHT, "", KpiUnit.LBS),
                                            Metric(KpiType.SETS, "", KpiUnit.SETS)
                                        ),
                                        id = "0"
                                    ),
                                    Exercise(
                                        name = "Deadlifts",
                                        listOf(
                                            Metric(KpiType.REPS, "", KpiUnit.REPS),
                                            Metric(KpiType.WEIGHT, "", KpiUnit.LBS),
                                            Metric(KpiType.SETS, "", KpiUnit.SETS)
                                        ),
                                        id = "1"
                                    ),
                                    Exercise(
                                        name = "Run",
                                        listOf(
                                            Metric(KpiType.DISTANCE, "", KpiUnit.KM),
                                            Metric(KpiType.DURATION, "", KpiUnit.MIN)
                                        ),
                                        id = "2"
                                    )
                                )
                            ),
                            WorkoutItem(
                                id = "1",
                                yearMonth = "2025-03",
                                day = 30,
                                startTime = "10:00 AM",
                                endTime = "11:00 AM",
                                workoutName = "Arms",
                                exercises = emptyList()
                            ),
                            WorkoutItem(
                                id = "2",
                                yearMonth = "2025-03",
                                day = 30,
                                startTime = "11:00 AM",
                                endTime = "12:00 PM",
                                workoutName = "Chest",
                                exercises = emptyList()
                            ),
                            WorkoutItem(
                                id = "3",
                                yearMonth = "2025-03",
                                day = 30,
                                startTime = "11:00 PM",
                                endTime = "12:00 PM",
                                workoutName = "Back",
                                exercises = emptyList()
                            ),
                        )
                    )
                }
            }
            is AddWorkoutEvent.CreateTemplate -> {
//                viewModelScope.launch {
//                    val response = workoutUseCases.addWorkout(
//                        workout = addWorkoutEvent.template
//                    )
//
//                    if (response.data == null) {
//                        showSnackbar(
//                            type = SnackbarType.ERROR,
//                            message = response.message?: "Failed to create template",
//                        )
//                        return@launch
//                    }
//
//                    showSnackbar(
//                        type = SnackbarType.SUCCESS,
//                        message = "Template created successfully",
//                    )
//                }
                // At this point, we don't have a backend to create templates with, so we'll just show a success Snackbar
                showSnackbar(
                    type = SnackbarType.SUCCESS,
                    message = "Template created successfully",
                )

                addWorkoutEvent.moveToCreateTemplate("0")
            }
        }
    }
}