package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.feed.FeedResponse

interface FeedRepository {
    suspend fun getFeed(startIndex: Int = 0, endIndex: Int = 0): Resource<FeedResponse>
}