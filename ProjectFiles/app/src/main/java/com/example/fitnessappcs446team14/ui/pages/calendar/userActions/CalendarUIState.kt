package com.example.fitnessappcs446team14.ui.pages.calendar.userActions

import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class CalendarUiState(
    val currentMonth: String = "",
    val workoutItems: List<WorkoutItem> = emptyList(),
    val showAddEventDialog: Boolean = false,
    val addDate: String = "",
    val showEditEventDialog: Boolean = false,
    val selectedEvent: WorkoutItem? = null,
    val showWorkoutList: Boolean = false,
    val showWorkoutListItems: List<WorkoutItem> = emptyList(),
    val snackbarState: SnackbarState = SnackbarState(),
)
