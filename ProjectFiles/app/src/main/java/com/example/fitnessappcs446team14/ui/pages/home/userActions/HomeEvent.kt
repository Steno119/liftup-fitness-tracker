package com.example.fitnessappcs446team14.ui.pages.home.userActions

interface HomeEvent {
    data class CheckValidWorkout(val workoutId: String, val moveToView: (id: String) -> Unit): HomeEvent
    data object openSearchWorkout: HomeEvent
    data object closeSearchWorkout: HomeEvent
    data object DismissSnackbar: HomeEvent
    data object getHasRequests: HomeEvent
    data object getNextWorkout: HomeEvent
    data object getKPIs: HomeEvent
    data object create
}