package com.example.fitnessappcs446team14.ui.pages.profile.userActions

import com.example.fitnessappcs446team14.types.SnackbarState

data class ProfileUiState(
    val editing: Boolean = false,
    val logout: Boolean = false,
    val name: String = "",
    val email: String = "",
    val username: String = "",
    val workoutPrivacy: Boolean = false,
    val kpiPrivacy: Boolean = false,
    val error: String = "",
    val snackbarState: SnackbarState = SnackbarState(),
)