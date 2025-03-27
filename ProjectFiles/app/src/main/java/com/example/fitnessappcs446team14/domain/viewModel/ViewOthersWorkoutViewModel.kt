package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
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

    fun onViewOthersWorkout(viewOthersWorkoutEvent: ViewOthersWorkoutEvent) {
        when(viewOthersWorkoutEvent) {
            is ViewOthersWorkoutEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is ViewOthersWorkoutEvent.GetWorkout -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutById(
                        id = viewOthersWorkoutEvent.workoutId
                    )

                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve friend's workouts"
                        )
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
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = "An unexpected error has occurred"
                        )
                        return@launch
                    }

                    val response = workoutUseCases.addWorkout(
                        workout = workoutToCopy
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to copy workout"
                        )
                        return@launch
                    }
                    viewOthersWorkoutEvent.moveToDetails(response.data)
                }
            }
        }
    }
}