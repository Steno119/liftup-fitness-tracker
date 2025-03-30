package com.example.fitnessappcs446team14.data.remote.api.checkFriendStatus

import com.example.fitnessappcs446team14.types.SearchStatusResponse
import com.google.gson.annotations.SerializedName

data class CheckFriendStatusResponse(
    @SerializedName("status") val statusList: Map<String, SearchStatusResponse> = emptyMap(),
)
