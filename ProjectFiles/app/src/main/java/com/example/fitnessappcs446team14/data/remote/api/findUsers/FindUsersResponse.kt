package com.example.fitnessappcs446team14.data.remote.api.findUsers

import com.google.gson.annotations.SerializedName

data class FindUsersResponse(
    @SerializedName("users") val userList: List<String> = emptyList(),
)
