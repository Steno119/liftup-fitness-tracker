package com.example.fitnessappcs446team14.domain.useCase

import com.example.fitnessappcs446team14.domain.useCase.workoutUC.AddWorkoutUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.DeleteWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetNextWorkoutUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByDayUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByMonthUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutTemplatesUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.UpdateWorkoutByIdUC

data class WorkoutUseCases(
    val addWorkout: AddWorkoutUC,
    val getWorkoutByDay: GetWorkoutByDayUC,
    val getWorkoutById: GetWorkoutByIdUC,
    val getWorkoutByMonth: GetWorkoutByMonthUC,
    val updateWorkoutById: UpdateWorkoutByIdUC,
    val deleteWorkoutById: DeleteWorkoutByIdUC,
    val getNextWorkout: GetNextWorkoutUC,
    val getWorkoutTemplates: GetWorkoutTemplatesUC,
)