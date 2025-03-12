package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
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

    fun onTodayEvent(todayEvent: TodayEvent) {
        when(todayEvent) {
            is TodayEvent.TodaysWorkouts -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutByDay(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        date =  todayEvent.today
                    )
                    if (response.data == null) {
                        // TODO: handle error in getting workouts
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