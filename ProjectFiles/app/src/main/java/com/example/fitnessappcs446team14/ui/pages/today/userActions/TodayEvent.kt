package com.example.fitnessappcs446team14.ui.pages.today.userActions

interface TodayEvent {
    data class TodaysWorkouts(val today: String) : TodayEvent
    data object DismissSnackbar: TodayEvent
}