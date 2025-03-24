package com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions

interface ViewOthersWorkoutEvent {
    data class GetWorkout(val workoutId: String): ViewOthersWorkoutEvent
    data class AddWorkoutToSelf(val workoutId: String, val moveToDetails: (id: String) -> Unit): ViewOthersWorkoutEvent
}