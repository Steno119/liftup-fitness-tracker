package com.example.fitnessappcs446team14.data.remote.api.getWorkoutById

import com.google.gson.annotations.SerializedName

data class GetWorkoutByIdRequest(
    @SerializedName("_id") val id: String = "",
)