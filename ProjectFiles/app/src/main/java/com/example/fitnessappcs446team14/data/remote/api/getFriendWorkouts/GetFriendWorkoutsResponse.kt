package com.example.fitnessappcs446team14.data.remote.api.getFriendWorkouts

import com.example.fitnessappcs446team14.types.WorkoutItemResponse
import com.google.gson.annotations.SerializedName

data class GetFriendWorkoutsResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("workouts") val workoutWrappers: List<WorkoutItemResponse> = emptyList()
)