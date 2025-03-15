package com.example.fitnessappcs446team14.domain.useCase

data class WorkoutUseCases(
    val addWorkout: AddWorkoutUC,
    val getWorkoutByDay: GetWorkoutByDayUC,
    val getWorkoutById: GetWorkoutByIdUC,
    val getWorkoutByMonth: GetWorkoutByMonthUC,
    val updateWorkoutById: UpdateWorkoutByIdUC,
    val deleteWorkoutByIdUC: DeleteWorkoutByIdUC
)