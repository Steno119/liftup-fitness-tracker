package com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth

import com.google.gson.annotations.SerializedName

data class GetWorkoutByMonthRequest(
    @SerializedName("user") val user: String = "",
    @SerializedName("yearMonth") val yearMonth: String = "",
)