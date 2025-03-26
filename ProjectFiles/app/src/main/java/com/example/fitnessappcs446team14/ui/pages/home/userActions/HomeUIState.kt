package com.example.fitnessappcs446team14.ui.pages.home.userActions

import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class HomeUIState (
    val searchWorkoutStr: String = "",
    val showSearchWorkout: Boolean = false,
    val snackbarState: SnackbarState = SnackbarState(),
    val hasRequests: Boolean = false,
    val KPIs: List<KpiItem> = emptyList(),
    val nextWorkout: WorkoutItem? = null,
)