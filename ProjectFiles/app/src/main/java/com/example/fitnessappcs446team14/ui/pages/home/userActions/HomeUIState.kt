package com.example.fitnessappcs446team14.ui.pages.home.userActions

import com.example.fitnessappcs446team14.types.SnackbarState

data class HomeUIState (
    val searchWorkoutStr: String = "",
    val showSearchWorkout: Boolean = false,
    val snackbarState: SnackbarState = SnackbarState(),
)