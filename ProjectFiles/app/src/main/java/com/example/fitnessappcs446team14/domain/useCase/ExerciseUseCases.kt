package com.example.fitnessappcs446team14.domain.useCase

import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.AddExerciseUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.DeleteExerciseByIdUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.GetExerciseByIdUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.GetUserExercisesUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.UpdateExerciseByIdUC

data class ExerciseUseCases(
    val addExercise: AddExerciseUC,
    val getExerciseById: GetExerciseByIdUC,
    val getUserExercises: GetUserExercisesUC,
    val updateExerciseById: UpdateExerciseByIdUC,
    val deleteExerciseById: DeleteExerciseByIdUC,
)