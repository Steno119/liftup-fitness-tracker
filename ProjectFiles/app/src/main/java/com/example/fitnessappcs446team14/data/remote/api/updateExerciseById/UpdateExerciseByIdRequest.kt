package com.example.fitnessappcs446team14.data.remote.api.updateExerciseById

import com.example.fitnessappcs446team14.types.Exercise
import com.google.gson.annotations.SerializedName

data class UpdateExerciseByIdRequest(
    @SerializedName("_id") val id: String = "",
    @SerializedName("exercise") val exercise: Exercise = Exercise()
)