package com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById

import com.google.gson.annotations.SerializedName

data class DeleteExerciseByIdResponse(
    @SerializedName("success") val success: Boolean = false,
)