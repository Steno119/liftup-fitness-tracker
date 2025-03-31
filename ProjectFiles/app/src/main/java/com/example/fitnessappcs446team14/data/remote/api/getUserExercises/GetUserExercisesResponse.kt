package com.example.fitnessappcs446team14.data.remote.api.getUserExercises

import com.example.fitnessappcs446team14.types.ExerciseResponse
import com.google.gson.annotations.SerializedName

data class GetUserExercisesResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("exercises") val exerciseWrappers: List<ExerciseResponse> = emptyList(),
)
