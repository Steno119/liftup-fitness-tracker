package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.EmptyRequest
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutRequest
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.feed.FeedRequest
import com.example.fitnessappcs446team14.data.remote.api.feed.FeedResponse
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutRequest
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthRequest
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutTemplates.GetWorkoutTemplatesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface WorkoutApi {
    // Add API key later on for authentication
    @Headers("Content-Type: application/json")
    @POST("add_workout")
    suspend fun addWorkout(@Body userData: AddWorkoutRequest): Response<AddWorkoutResponse>

    @Headers("Content-Type: application/json")
    @POST("add_workout_template")
    suspend fun addWorkoutTemplate(@Body userData: AddWorkoutRequest): Response<AddWorkoutResponse>

    @Headers("Content-Type: application/json")
    @POST("get_workout_by_id")
    suspend fun getWorkoutById(@Body userData: GetWorkoutByIdRequest): Response<GetWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("get_workout_template_by_id")
    suspend fun getWorkoutTemplateById(@Body userData: GetWorkoutByIdRequest): Response<GetWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("update_workout_by_id")
    suspend fun updateWorkoutById(@Body userData: UpdateWorkoutByIdRequest): Response<UpdateWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("update_workout_template_by_id")
    suspend fun updateWorkoutTemplateById(@Body userData: UpdateWorkoutByIdRequest): Response<UpdateWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("get_workout_by_month")
    suspend fun getWorkoutByMonth(@Body userData: GetWorkoutByMonthRequest): Response<GetWorkoutByMonthResponse>

    @Headers("Content-Type: application/json")
    @POST("get_user_workout_templates")
    suspend fun getWorkoutTemplates(@Body userData: EmptyRequest): Response<GetWorkoutTemplatesResponse>

    @Headers("Content-Type: application/json")
    @POST("delete_workout_by_id")
    suspend fun deleteWorkoutById(@Body userData: DeleteWorkoutByIdRequest): Response<DeleteWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("delete_workout_template_by_id")
    suspend fun deleteWorkoutTemplateById(@Body userData: DeleteWorkoutByIdRequest): Response<DeleteWorkoutByIdResponse>

    @Headers("Content-Type: application/json")
    @POST("get_feed")
    suspend fun getFeed(@Body userData: FeedRequest): Response<FeedResponse>

    @Headers("Content-Type: application/json")
    @POST("get_next_user_workout")
    suspend fun getNextWorkout(@Body userData: GetNextWorkoutRequest): Response<GetNextWorkoutResponse>
}