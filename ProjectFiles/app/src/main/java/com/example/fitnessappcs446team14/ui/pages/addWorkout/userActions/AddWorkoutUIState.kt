package com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions

import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class AddWorkoutUIState(
    val date: String = "",
    val isPublic: Boolean = false,
    val startTime: String = "",
    val endTime: String = "",
    val workoutName: String = "",
    val Templates: List<WorkoutItem> = emptyList(),
    val currentTemplate: WorkoutItem? = null,
    val snackbarState: SnackbarState = SnackbarState(),
)