package com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById

import com.google.gson.annotations.SerializedName

data class DeleteWorkoutByIdRequest(
    @SerializedName("_id") val id: String = "",
)