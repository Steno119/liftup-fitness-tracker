package com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions

import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.WorkoutItem

data class ViewProfileUIState(
    val ProfileName: String = "",
    val ProfileId: String = "",
    val KPIs: List<KpiItem> = emptyList(),
    val isFriend: Boolean = false,
    val isRequested: Boolean = false,
    val PastWorkouts: List<WorkoutItem> = emptyList(),
    val snackbarState: SnackbarState = SnackbarState(),
)
