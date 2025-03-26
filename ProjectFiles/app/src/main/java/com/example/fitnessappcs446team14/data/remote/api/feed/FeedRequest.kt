package com.example.fitnessappcs446team14.data.remote.api.feed

import com.google.gson.annotations.SerializedName

data class FeedRequest (
    @SerializedName("startIdx") val startIndex: Int = 0,
    @SerializedName("startIdx") val endIndex: Int = 0
)