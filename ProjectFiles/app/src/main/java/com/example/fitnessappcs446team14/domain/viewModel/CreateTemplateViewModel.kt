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
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateEvent
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateTemplateViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateTemplateUIState())
    val uiState: StateFlow<CreateTemplateUIState> = _uiState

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

    fun onCreateTemplateEvent(createTemplateEvent: CreateTemplateEvent) {
        when(createTemplateEvent) {
            is CreateTemplateEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is CreateTemplateEvent.GetTemplate -> {
                viewModelScope.launch {
                     val response = workoutUseCases.getWorkoutById(
                         id = createTemplateEvent.templateId,
                         isTemplate = true
                     )
                     if (response.data == null) {
                         showSnackbar(
                             type = SnackbarType.ERROR,
                             message = response.message?: "Failed to retrieve template details"
                         )
                         return@launch
                     }
                    _uiState.update {
                        it.copy(
                            currentTemplate = response.data
                        )
                    }
                }
            }
            is CreateTemplateEvent.EditTemplate -> {
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(
                            currentTemplate = createTemplateEvent.template
                        )
                    }
                }

            }
            is CreateTemplateEvent.DeleteTemplate -> {
                viewModelScope.launch {
                     val deleteWorkoutResponse = workoutUseCases.deleteWorkoutById(
                         id = createTemplateEvent.templateId,
                         isTemplate = true,
                     )
                     if (deleteWorkoutResponse is Resource.Error) {
                         showSnackbar(
                             type = SnackbarType.ERROR,
                             message = deleteWorkoutResponse.message?: "Failed to remove template"
                         )
                         return@launch
                     }
                    createTemplateEvent.navigate()
                }
            }
            is CreateTemplateEvent.SaveTemplate -> {
                viewModelScope.launch {
                     val response = workoutUseCases.updateWorkoutById(
                         workout = createTemplateEvent.template,
                         isTemplate = true
                     )
                     if (response.data != true) {
                         showSnackbar(
                             type = SnackbarType.ERROR,
                             message = response.message?: "Failed to save workout template"
                         )
                         return@launch
                     }
                    createTemplateEvent.navigate()
                }
            }
            is CreateTemplateEvent.GetExercises -> {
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
                                    name = "Bench Press2",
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
                                    name = "Squat2",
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
                                    name = "Deadlift2",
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
            is CreateTemplateEvent.CreateExercises -> {
                // At this point, we don't have a backend to create exercises with, so we'll just show a success Snackbar
                // TODO: Implement create exercises
                showSnackbar(
                    type = SnackbarType.SUCCESS,
                    message = "Exercise created successfully",
                )

                createTemplateEvent.moveToCreateExercise("0")
            }
        }
    }
}