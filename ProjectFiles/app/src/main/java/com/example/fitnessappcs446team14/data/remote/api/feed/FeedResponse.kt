package com.example.fitnessappcs446team14.data.remote.api.feed

import com.example.fitnessappcs446team14.types.WorkoutItem
import com.google.gson.annotations.SerializedName

data class FeedResponse (
    @SerializedName("feed") val feed: List<WorkoutItem> = emptyList()
)