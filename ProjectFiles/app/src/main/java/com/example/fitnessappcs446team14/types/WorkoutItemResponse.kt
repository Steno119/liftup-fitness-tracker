package com.example.fitnessappcs446team14.types

// TODO: currently the backend returns the workout in a weird format
// This is a temporary fix to change the format into what the frontend expects
// We should eventually change the backend to return a better format
data class WorkoutItemResponse(
    val _id: String = "",
    val user: String = "",
    val yearMonth: String = "",
    val workout: WorkoutItem = WorkoutItem()
)

fun WorkoutItemResponse.toWorkoutItem(): WorkoutItem {
    return this.workout.copy(id = this._id, yearMonth = this.yearMonth)
}
