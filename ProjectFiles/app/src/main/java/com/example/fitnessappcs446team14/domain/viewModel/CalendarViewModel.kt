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
import kotlinx.datetime.LocalDate
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState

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
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve workouts",
                        )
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
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = addWorkoutResponse.message?: "Failed to create workout",
                        )
                        return@launch
                    }
                    showSnackbar(
                        type = SnackbarType.SUCCESS,
                        message = "Workout successfully created",
                    )

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = refreshWorkoutsResponse.message?: "Failed to retrieve workouts",
                        )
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
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = deleteWorkoutResponse.message?: "Failed to remove workout",
                        )
                        return@launch
                    }
                    showSnackbar(
                        type = SnackbarType.SUCCESS,
                        message = "Workout successfully removed",
                    )

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = refreshWorkoutsResponse.message?: "Failed to retrieve workouts",
                        )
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
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = updateWorkoutResponse.message?: "Failed to update workout",
                        )
                        return@launch
                    }
                    showSnackbar(
                        type = SnackbarType.SUCCESS,
                        message = "Workout successfully updated",
                    )

                    val refreshWorkoutsResponse = workoutUseCases.getWorkoutByMonth(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        yearMonth = _uiState.value.currentMonth
                    )
                    if (refreshWorkoutsResponse.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = refreshWorkoutsResponse.message?: "Failed to retrieve workouts",
                        )
                        return@launch
                    }

                    _uiState.update {
                        it.copy(
                            workoutItems = refreshWorkoutsResponse.data,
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
            is CalendarEvent.CopyWorkoutDate -> {
                // Instead of using a different use case, we can just call the addWorkout use case
                // But we want to copy the workout to a different date (being today) using LocalDate.now()
                // We need to set the day to be today's day and the yearMonth to be the current yearMonth ("yyyy/MM")
                val newWorkout = calendarEvent.workout.copy(
                    yearMonth = SimpleDateFormat("yyyy/MM", Locale.US).format(Date()),
                    day = SimpleDateFormat("dd", Locale.US).format(Date()).toInt(),
                    // Set the start time to be the current time (hh:mm AM/PM)
                    startTime = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time),
                    // Set the end time to be the current time + 1 hour (hh:mm AM/PM)
                    endTime = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time + 3600000)
                )

                // Call the addWorkout use case with the new workout
                // Then navigate to the new workout
                viewModelScope.launch {
                    val addWorkoutResponse = workoutUseCases.addWorkout(
                        user = Constants.TEST_USERNAME, // TODO: update this user
                        workout = newWorkout
                    )
                    if (addWorkoutResponse.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = addWorkoutResponse.message?: "Failed to create workout",
                        )
                        return@launch
                    }
                    showSnackbar(
                        type = SnackbarType.SUCCESS,
                        message = "Workout successfully created",
                    )

                    calendarEvent.moveToPage(addWorkoutResponse.data)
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