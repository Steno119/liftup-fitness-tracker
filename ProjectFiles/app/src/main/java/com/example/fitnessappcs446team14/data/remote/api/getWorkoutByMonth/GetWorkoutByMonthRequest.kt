package com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth

import com.google.gson.annotations.SerializedName

data class GetWorkoutByMonthRequest(
    @SerializedName("yearMonth") val yearMonth: String = "",
)