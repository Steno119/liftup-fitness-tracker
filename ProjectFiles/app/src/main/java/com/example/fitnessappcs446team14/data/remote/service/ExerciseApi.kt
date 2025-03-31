package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.addExercise.AddExerciseRequest
import com.example.fitnessappcs446team14.data.remote.api.addExercise.AddExerciseResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById.DeleteExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById.DeleteExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getExerciseById.GetExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.getExerciseById.GetExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getUserExercises.GetUserExercisesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateExerciseById.UpdateExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.updateExerciseById.UpdateExerciseByIdResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface ExerciseApi {
    @Headers("Content-Type: application/json")
    @POST("add_exercise")
    suspend fun addExercise(@Body userData: AddExerciseRequest): Response<AddExerciseResponse>

    @Headers("Content-Type: application/json")
    @POST("get_exercise_by_id")
    suspend fun getExerciseById(@Body userData: GetExerciseByIdRequest): Response<GetExerciseByIdResponse>

    @Headers("Content-Type: application/json")
    @GET("get_user_exercises")
    suspend fun getUserExercises(): Response<GetUserExercisesResponse>

    @Headers("Content-Type: application/json")
    @POST("update_exercise_by_id")
    suspend fun updateExerciseById(@Body userData: UpdateExerciseByIdRequest): Response<UpdateExerciseByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("delete_exercise_by_id")
    suspend fun deleteExerciseById(@Body userData: DeleteExerciseByIdRequest): Response<DeleteExerciseByIdResponse>
}