package com.example.fitnessappcs446team14.data.remote.api.getFriends

import com.google.gson.annotations.SerializedName

data class GetFriendsResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("friends") val friends: List<String> = emptyList(),
)
