package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.addExercise.AddExerciseResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById.DeleteExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getExerciseById.GetExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getUserExercises.GetUserExercisesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateExerciseById.UpdateExerciseByIdResponse
import com.example.fitnessappcs446team14.types.Exercise

interface ExerciseRepository {
    suspend fun addExercise(
        exercise: Exercise,
    ): Resource<AddExerciseResponse>

    suspend fun getExerciseById(
        id: String,
    ): Resource<GetExerciseByIdResponse>

    suspend fun getUserExercises(): Resource<GetUserExercisesResponse>

    suspend fun updateExerciseById(
        exercise: Exercise,
    ): Resource<UpdateExerciseByIdResponse>

    suspend fun deleteExerciseById(
        id: String,
    ): Resource<DeleteExerciseByIdResponse>
}