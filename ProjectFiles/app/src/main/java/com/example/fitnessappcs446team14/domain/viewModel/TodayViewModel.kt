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
import com.example.fitnessappcs446team14.ui.pages.today.userActions.TodayEvent
import com.example.fitnessappcs446team14.ui.pages.today.userActions.TodayUIState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class TodayViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodayUIState())
    val uiState: StateFlow<TodayUIState> = _uiState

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

    fun onTodayEvent(todayEvent: TodayEvent) {
        when(todayEvent) {
            is TodayEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is TodayEvent.TodaysWorkouts -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutByDay(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        date =  todayEvent.today
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve workouts"
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            workoutItems = response.data
                        )
                    }
                }
                _uiState.update {
                    it.copy(todayDate = todayEvent.today)
                }
            }
        }
    }
}