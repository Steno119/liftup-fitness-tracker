package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.ui.pages.calendar.userActions.CalendarEvent
import com.example.fitnessappcs446team14.ui.pages.calendar.userActions.CalendarUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import kotlinx.coroutines.launch

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState

    fun onCalendarEvent(calendarEvent: CalendarEvent) {
        when(calendarEvent) {
            is CalendarEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is CalendarEvent.GetMonth -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = calendarEvent.YearMonth
                    )

                    if (response.data == null) {
                        // TODO: Actually handle error response properly
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            workoutItems = response.data,
                        )
                    }
                }
                _uiState.update {
                    it.copy(
                        currentMonth = calendarEvent.YearMonth
                    )
                }
            }
            is CalendarEvent.AddWorkoutDate -> {
                viewModelScope.launch {
                    val addWorkoutResponse = workoutUseCases.addWorkout(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        workout = calendarEvent.newWorkout
                    )
                    if (addWorkoutResponse.data == null) {
                        // TODO: handle error response when adding
                        return@launch
                    }

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        // TODO: handle error response when re-fetching
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            workoutItems = refreshWorkoutsResponse.data
                        )
                    }
                }
            }
            is CalendarEvent.RemoveWorkoutDate -> {
                viewModelScope.launch {
                    val deleteWorkoutResponse = workoutUseCases.deleteWorkoutByIdUC(
                        id = calendarEvent.workout.id
                    )
                    if (deleteWorkoutResponse is Resource.Error) {
                        // TODO: handle error response when deleting workout
                        return@launch
                    }

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        // TODO: handle error response when re-fetching
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            workoutItems = refreshWorkoutsResponse.data
                        )
                    }
                }
            }
            is CalendarEvent.EditWorkoutDate -> {
                viewModelScope.launch {
                    val updateWorkoutResponse = workoutUseCases.updateWorkoutById(
                        workout = calendarEvent.newWorkout
                    )
                    if (updateWorkoutResponse.data != true) {
                        // TODO: handle error response when updating
                        return@launch
                    }

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        // TODO: handle error response when updating
                        return@launch
                    }

                    _uiState.update {
                        it.copy(
                            workoutItems = refreshWorkoutsResponse.data,
                            snackbarState = SnackbarState(
                                showMessage = true,
                                type = SnackbarType.INFO,
                                message = "Workout successfully updated"
                            )
                        )
                    }
                }
            }
            is CalendarEvent.ShowAddEventDialog -> {
                _uiState.update {
                    it.copy(
                        showAddEventDialog = calendarEvent.show,
                        addDate = calendarEvent.date
                    )
                }
            }
            is CalendarEvent.ShowEditEventDialog -> {
                _uiState.update {
                    it.copy(
                        showEditEventDialog = calendarEvent.show,
                        selectedEvent = calendarEvent.selectedEvent
                    )
                }
            }
            is CalendarEvent.ShowWorkoutList -> {
                _uiState.update {
                    it.copy(
                        showWorkoutList = calendarEvent.show,
                        showWorkoutListItems = calendarEvent.workoutItems
                    )
                }
            }
        }
    }
}