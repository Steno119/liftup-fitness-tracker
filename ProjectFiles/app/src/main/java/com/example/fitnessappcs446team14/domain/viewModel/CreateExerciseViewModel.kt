package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseEvent
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseUIState
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateEvent
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CreateExerciseViewModel @Inject constructor(
//    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateExerciseUIState())
    val uiState: StateFlow<CreateExerciseUIState> = _uiState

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

    fun onCreateExerciseEvent(createExerciseEvent: CreateExerciseEvent) {
        when (createExerciseEvent) {
            is CreateExerciseEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is CreateExerciseEvent.GetExercise -> {
                // viewModelScope.launch { // TODO: Implement get template
                // val response = workoutUseCases.getWorkoutById(
                //     id = detailsEvent.workoutId
                // )
                // if (response.data == null) {
                //     showSnackbar(
                //         SnackbarType.ERROR,
                //         "Failed to get template"
                //     )
                //     return@launch
                // }
                // _uiState.update {
                //     it.copy(
                //         currentTemplate = response.data
                //     )
                // }
                // }
                // For now, just return a fake exercise
                _uiState.update {
                    it.copy(
                        currentExercise = Exercise(
                            name = "Bench Press",
                            kpis = listOf(
                                Metric(
                                    name = KpiType.WEIGHT,
                                    value = "",
                                    unit = KpiUnit.KG
                                ), Metric(
                                    name = KpiType.REPS,
                                    value = "",
                                    unit = KpiUnit.REPS
                                ), Metric(
                                    name = KpiType.SETS,
                                    value = "",
                                    unit = KpiUnit.SETS
                                )
                            ),
                            id = "1"
                        )
                    )
                }
            }
            is CreateExerciseEvent.EditExercise -> {
                _uiState.update {
                    it.copy(
                        currentExercise = createExerciseEvent.exercise
                    )
                }
            }
            is CreateExerciseEvent.DeleteExercise -> {
                // viewModelScope.launch { // TODO: Implement delete template
                // val response = workoutUseCases.deleteWorkoutById(
                //     id = detailsEvent.workoutId
                // )
                // if (response.data == null) {
                //     showSnackbar(
                //         SnackbarType.ERROR,
                //         "Failed to delete template"
                //     )
                //     return@launch
                // }
                // showSnackbar(
                //     SnackbarType.SUCCESS,
                //     "Template deleted"
                // )
                // }
            }
            is CreateExerciseEvent.SaveExercise -> {
                // viewModelScope.launch { // TODO: Implement save template
                // val response = workoutUseCases.saveWorkout(
                //     workout = detailsEvent.workout
                // )
                // if (response.data == null) {
                //     showSnackbar(
                //         SnackbarType.ERROR,
                //         "Failed to save template"
                //     )
                //     return@launch
                // }
                // showSnackbar(
                //     SnackbarType.SUCCESS,
                //     "Template saved"
                // )
                // }
            }
        }
    }
}