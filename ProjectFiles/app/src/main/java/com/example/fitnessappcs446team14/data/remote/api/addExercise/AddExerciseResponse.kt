package com.example.fitnessappcs446team14.data.remote.api.addExercise

import com.google.gson.annotations.SerializedName

data class AddExerciseResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("_id") val id: String = ""
)