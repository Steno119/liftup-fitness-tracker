package com.example.fitnessappcs446team14.data.remote.api.checkFriendStatus

import com.google.gson.annotations.SerializedName

data class CheckFriendStatusRequest(
    @SerializedName("to_users") val searchList: List<String> = emptyList(),
)
