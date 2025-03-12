package com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById

import com.example.fitnessappcs446team14.types.WorkoutItem
import com.google.gson.annotations.SerializedName

data class UpdateWorkoutByIdRequest(
    @SerializedName("_id") val id: String = "",
    @SerializedName("yearMonth") val yearMonth: String = "",
    @SerializedName("workout") val workout: WorkoutItem = WorkoutItem()
)