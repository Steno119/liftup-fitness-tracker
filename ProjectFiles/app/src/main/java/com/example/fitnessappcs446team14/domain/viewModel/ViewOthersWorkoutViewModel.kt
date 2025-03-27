package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@HiltViewModel
class ViewOthersWorkoutViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewOthersWorkoutUIState())
    val uiState: StateFlow<ViewOthersWorkoutUIState> = _uiState

    fun onViewOthersWorkout(viewOthersWorkoutEvent: ViewOthersWorkoutEvent) {
        when(viewOthersWorkoutEvent) {
            is ViewOthersWorkoutEvent.GetWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutById(
                        id = viewOthersWorkoutEvent.workoutId
                    )

                    if (response.data == null) {
                        // TODO: Actually handle error response properly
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
                    val workoutToCopy = uiState.value.workout?.copy(
                        id = "",
                        yearMonth = SimpleDateFormat("yyyy/MM", Locale.US).format(Date()),
                        day = SimpleDateFormat("dd", Locale.US).format(Date()).toInt(),
                        startTime = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time),
                        endTime = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time + 3600000)
                    )
                    if (workoutToCopy == null) {
                        // TODO: deal with case where workout isn't set
                        return@launch
                    }

                    val response = workoutUseCases.addWorkout(
                        workout = workoutToCopy
                    )
                    if (response.data == null) {
                        // TODO: Actually handle error response properly
                        return@launch
                    }
                    viewOthersWorkoutEvent.moveToDetails(response.data)
                }
            }
        }
    }
}