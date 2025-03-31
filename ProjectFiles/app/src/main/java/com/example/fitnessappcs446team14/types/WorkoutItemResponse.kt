package com.example.fitnessappcs446team14.types

// converts the workout format returned by backend into frontend format
data class WorkoutItemResponse(
    val _id: String = "",
    val user: String = "",
    val yearMonth: String = "",
    val workout: WorkoutItem = WorkoutItem()
)

fun WorkoutItemResponse.toWorkoutItem(): WorkoutItem {
    return this.workout.copy(id = this._id, yearMonth = this.yearMonth)
}

data class ExerciseResponse(
    val _id: String = "",
    val exercise: Exercise = Exercise(),
)

fun ExerciseResponse.toExercise(): Exercise {
    return this.exercise.copy(id = this._id)
}
