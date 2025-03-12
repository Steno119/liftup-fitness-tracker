package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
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

    fun onAddWorkoutEvent(addWorkoutEvent: AddWorkoutEvent) {
        when(addWorkoutEvent) {
            is AddWorkoutEvent.AddWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.addWorkout(
                        user = Constants.TEST_USERNAME, // TODO: User State - We don't have state for user right now so hardcode a value
                        workout = addWorkoutEvent.newWorkout
                    )

                    if (response.data == null) {
                        // TODO: Handle error response
                        return@launch
                    }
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