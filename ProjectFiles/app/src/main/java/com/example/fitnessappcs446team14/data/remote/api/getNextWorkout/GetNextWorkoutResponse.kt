package com.example.fitnessappcs446team14.data.remote.api.getNextWorkout

import com.example.fitnessappcs446team14.types.WorkoutItemResponse
import com.google.gson.annotations.SerializedName

data class GetNextWorkoutResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("workout") val workoutWrapper: WorkoutItemResponse = WorkoutItemResponse()
)