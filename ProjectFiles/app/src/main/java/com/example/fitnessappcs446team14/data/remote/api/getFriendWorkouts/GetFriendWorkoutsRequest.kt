package com.example.fitnessappcs446team14.data.remote.api.getFriendWorkouts

import com.google.gson.annotations.SerializedName

data class GetFriendWorkoutsRequest(
    @SerializedName("user") val user: String = "",
)
