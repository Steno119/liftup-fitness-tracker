package com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById

import com.google.gson.annotations.SerializedName

data class DeleteExerciseByIdRequest(
    @SerializedName("_id") val id: String = "",
)