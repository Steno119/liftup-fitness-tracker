package com.example.fitnessappcs446team14.ui.pages.createExercise.userActions

import com.example.fitnessappcs446team14.types.Exercise

sealed interface CreateExerciseEvent {
    data class GetExercise(val exerciseId: String): CreateExerciseEvent
    data class EditExercise(val exercise: Exercise): CreateExerciseEvent
    data class DeleteExercise(val exerciseId: String): CreateExerciseEvent
    data class SaveExercise(val exercise: Exercise): CreateExerciseEvent
    data object DismissSnackbar: CreateExerciseEvent
}