package com.example.fitnessappcs446team14.ui.pages.createExercise.userActions

import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.SnackbarState

data class CreateExerciseUIState (
    val currentExercise: Exercise? = null,
    val snackbarState: SnackbarState = SnackbarState(),
)