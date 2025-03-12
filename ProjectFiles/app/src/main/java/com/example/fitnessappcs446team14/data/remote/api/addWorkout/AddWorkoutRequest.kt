package com.example.fitnessappcs446team14.data.remote.api.addWorkout

import com.example.fitnessappcs446team14.types.WorkoutItem
import com.google.gson.annotations.SerializedName

data class AddWorkoutRequest(
    @SerializedName("user") val user: String = "",
    @SerializedName("yearMonth") val yearMonth: String = "",
    @SerializedName("workout") val workout: WorkoutItem = WorkoutItem()
)