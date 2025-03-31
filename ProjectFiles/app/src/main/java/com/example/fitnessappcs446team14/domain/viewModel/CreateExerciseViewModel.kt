package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.ExerciseUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseEvent
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateExerciseViewModel @Inject constructor(
    private val exerciseUseCases: ExerciseUseCases,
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
                viewModelScope.launch {
                    val response = exerciseUseCases.getExerciseById(
                        id = createExerciseEvent.exerciseId
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message ?: "Failed to retrieve exercise"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            currentExercise = response.data
                        )
                    }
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
                viewModelScope.launch {
                    val response = exerciseUseCases.deleteExerciseById(
                        id = createExerciseEvent.exerciseId
                    )
                    if (response.data == null) {
                        showSnackbar(
                            SnackbarType.ERROR,
                            "Failed to delete exercise"
                        )
                        return@launch
                    }
                    createExerciseEvent.navigate()
                }
            }

            is CreateExerciseEvent.SaveExercise -> {
                viewModelScope.launch {
                    val response = exerciseUseCases.updateExerciseById(
                        exercise = createExerciseEvent.exercise
                    )
                    if (response.data == null) {
                        showSnackbar(
                            SnackbarType.ERROR,
                            "Failed to update exercise"
                        )
                        return@launch
                    }
                    createExerciseEvent.navigate()
                }
            }
        }
    }
}