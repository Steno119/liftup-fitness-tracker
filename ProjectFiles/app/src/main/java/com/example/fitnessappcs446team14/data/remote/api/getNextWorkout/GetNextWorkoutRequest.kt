package com.example.fitnessappcs446team14.data.remote.api.getNextWorkout

import com.example.fitnessappcs446team14.common.CurrentTime
import com.google.gson.annotations.SerializedName

data class GetNextWorkoutRequest(
    @SerializedName("yearMonth") val yearMonth: String = CurrentTime().yearMonth,
    @SerializedName("day") val day: Int = CurrentTime().day,
    @SerializedName("startTime") val time: String = CurrentTime().time,
)