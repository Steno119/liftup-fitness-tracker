package com.example.fitnessappcs446team14.ui.pages.details.userActions

import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class DetailsUIState (
    val currentWorkout: WorkoutItem? = null,
    val exercises: List<Exercise> = emptyList(),
    val snackbarState: SnackbarState = SnackbarState(),
)