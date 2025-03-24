package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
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
                viewModelScope.launch {
                    val response = workoutUseCases.addWorkout(
                        user = Constants.TEST_USERNAME, // TODO: User State - We don't have state for user right now so hardcode a value
                        workout = addWorkoutEvent.newWorkout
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
        }
    }
}