package com.example.fitnessappcs446team14.data.remote.api.addWorkout

import com.google.gson.annotations.SerializedName

data class AddWorkoutResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("_id") val id: String = ""
)