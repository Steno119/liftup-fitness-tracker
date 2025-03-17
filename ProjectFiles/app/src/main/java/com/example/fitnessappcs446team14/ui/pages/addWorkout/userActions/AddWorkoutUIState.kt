package com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions

import com.example.fitnessappcs446team14.types.SnackbarState

data class AddWorkoutUIState(
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val workoutName: String = "",
    val snackbarState: SnackbarState = SnackbarState(),
)