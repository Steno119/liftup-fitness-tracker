package com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth

import com.example.fitnessappcs446team14.types.WorkoutItemResponse
import com.google.gson.annotations.SerializedName

data class GetWorkoutByMonthResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("workouts") val workoutWrappers: List<WorkoutItemResponse> = emptyList()
)