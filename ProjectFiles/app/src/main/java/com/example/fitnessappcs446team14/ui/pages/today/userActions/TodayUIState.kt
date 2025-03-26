package com.example.fitnessappcs446team14.ui.pages.today.userActions

import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class TodayUIState(
    val todayDate: String = "",
    val workoutItems: List<WorkoutItem> = emptyList(),
    val snackbarState: SnackbarState = SnackbarState(),
)