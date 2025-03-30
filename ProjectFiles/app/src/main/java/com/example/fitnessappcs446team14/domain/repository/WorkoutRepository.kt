package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthResponse
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdResponse
import com.example.fitnessappcs446team14.types.WorkoutItem


interface WorkoutRepository {
    suspend fun updateWorkoutById(
        workout: WorkoutItem
    ): Resource<UpdateWorkoutByIdResponse>

    suspend fun addWorkout(
        workout: WorkoutItem
    ): Resource<AddWorkoutResponse>

    suspend fun getWorkoutById(
        id: String = "",
    ): Resource<GetWorkoutByIdResponse>

    suspend fun getWorkoutByMonth(
        yearMonth: String = "",
    ): Resource<GetWorkoutByMonthResponse>

    suspend fun deleteWorkoutById(
        id: String = "",
    ): Resource<DeleteWorkoutByIdResponse>

    suspend fun getNextWorkout(): Resource<GetNextWorkoutResponse>
}