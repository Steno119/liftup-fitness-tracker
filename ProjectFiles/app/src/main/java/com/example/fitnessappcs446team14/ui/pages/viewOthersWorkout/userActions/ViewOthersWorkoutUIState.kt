package com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions

import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class ViewOthersWorkoutUIState (
    val workout: WorkoutItem? = null,
    val snackbarState: SnackbarState = SnackbarState(),
)