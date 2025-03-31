package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutTemplates.GetWorkoutTemplatesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdResponse
import com.example.fitnessappcs446team14.types.WorkoutItem


interface WorkoutRepository {
    suspend fun updateWorkoutById(
        workout: WorkoutItem,
        isTemplate: Boolean = false,
    ): Resource<UpdateWorkoutByIdResponse>

    suspend fun addWorkout(
        workout: WorkoutItem,
        isTemplate: Boolean = false,
    ): Resource<AddWorkoutResponse>

    suspend fun getWorkoutById(
        id: String = "",
        isTemplate: Boolean = false
    ): Resource<GetWorkoutByIdResponse>

    suspend fun getWorkoutByMonth(
        yearMonth: String = "",
    ): Resource<GetWorkoutByMonthResponse>

    suspend fun deleteWorkoutById(
        id: String = "",
        isTemplate: Boolean = false,
    ): Resource<DeleteWorkoutByIdResponse>

    suspend fun getNextWorkout(): Resource<GetNextWorkoutResponse>

    suspend fun getWorkoutTemplates(): Resource<GetWorkoutTemplatesResponse>
}