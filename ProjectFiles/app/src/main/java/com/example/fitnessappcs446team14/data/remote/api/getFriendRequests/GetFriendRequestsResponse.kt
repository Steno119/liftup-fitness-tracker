package com.example.fitnessappcs446team14.data.remote.api.getFriendRequests

import com.google.gson.annotations.SerializedName

data class GetFriendRequestsResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("requests") val requests: List<String> = emptyList(),
)
