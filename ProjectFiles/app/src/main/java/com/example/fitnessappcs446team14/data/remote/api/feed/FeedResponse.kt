package com.example.fitnessappcs446team14.data.remote.api.feed

import com.example.fitnessappcs446team14.types.WorkoutItemResponse
import com.google.gson.annotations.SerializedName

data class FeedResponse (
    @SerializedName("workouts") val feed: List<WorkoutItemResponse> = emptyList()
)