package com.example.fitnessappcs446team14.data.remote.api.getExerciseById

import com.google.gson.annotations.SerializedName

data class GetExerciseByIdRequest(
    @SerializedName("_id") val id: String = "",
)