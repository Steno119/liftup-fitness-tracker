package com.example.fitnessappcs446team14.data.remote.api.getFriendKpis

import com.google.gson.annotations.SerializedName

data class GetFriendKpisRequest(
    @SerializedName("user") val targetUser: String = "",
)