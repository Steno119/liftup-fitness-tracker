package com.example.fitnessappcs446team14.ui.pages.createExercise.userActions

import com.example.fitnessappcs446team14.types.Exercise

sealed interface CreateExerciseEvent {
    data class GetExercise(val exerciseId: String): CreateExerciseEvent
    data class EditExercise(val exercise: Exercise): CreateExerciseEvent
    data class DeleteExercise(val exerciseId: String, val navigate: () -> Unit): CreateExerciseEvent
    data class SaveExercise(val exercise: Exercise, val navigate: () -> Unit): CreateExerciseEvent
    data object DismissSnackbar: CreateExerciseEvent
}