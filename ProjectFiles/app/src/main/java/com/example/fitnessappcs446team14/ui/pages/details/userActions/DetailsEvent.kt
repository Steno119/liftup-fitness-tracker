package com.example.fitnessappcs446team14.ui.pages.details.userActions

import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.WorkoutItem

interface DetailsEvent {
    data class GetDetails(val workoutId: String): DetailsEvent
    data class EditWorkout(val workout: WorkoutItem): DetailsEvent
    data class DeleteWorkout(val workoutId: String, val navigate: () -> Unit): DetailsEvent
    data class SaveWorkout(val workout: WorkoutItem, val navigate: () -> Unit): DetailsEvent
    data object GetExercises: DetailsEvent
    data class CreateExercises(val exercise: Exercise, val moveToCreateExercise: (id: String) -> Unit): DetailsEvent
    data object DismissSnackbar: DetailsEvent
}