package com.example.fitnessappcs446team14.data.remote.api.getExerciseById

import com.example.fitnessappcs446team14.types.ExerciseResponse
import com.google.gson.annotations.SerializedName

data class GetExerciseByIdResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("exercise") val exerciseWrapper: ExerciseResponse = ExerciseResponse()
)