package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsEvent
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsUIState
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUIState())
    val uiState: StateFlow<DetailsUIState> = _uiState

    fun onDetailsEvent(detailsEvent: DetailsEvent) {
        when(detailsEvent) {
            is DetailsEvent.GetDetails -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutById(
                        id = detailsEvent.workoutId
                    )
                    if (response.data == null) {
                        // TODO: handle error in getting workout
                        return@launch
                    }
                    _uiState.value = DetailsUIState(
                        currentWorkout = response.data
                    )
                }
            }
            is DetailsEvent.EditWorkout -> {
                _uiState.value = DetailsUIState(
                    currentWorkout = detailsEvent.workout
                )
            }
            is DetailsEvent.DeleteWorkout -> {
                viewModelScope.launch {
                    val deleteWorkoutResponse = workoutUseCases.deleteWorkoutByIdUC(
                        id = detailsEvent.workoutId
                    )
                    if (deleteWorkoutResponse is Resource.Error) {
                        // TODO: handle error response when deleting workout
                        return@launch
                    }
                }
            }
            is DetailsEvent.SaveWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.updateWorkoutById(
                        workout = detailsEvent.workout
                    )
                    if (response.data != true) {
                        // TODO: handle error in updating workout
                        return@launch
                    }
                }
            }
        }
    }
}