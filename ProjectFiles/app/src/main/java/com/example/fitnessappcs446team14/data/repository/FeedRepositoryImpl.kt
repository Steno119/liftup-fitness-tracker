package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.feed.FeedRequest
import com.example.fitnessappcs446team14.data.remote.api.feed.FeedResponse
import com.example.fitnessappcs446team14.data.remote.service.ApiService
import com.example.fitnessappcs446team14.domain.repository.FeedRepository
import javax.inject.Inject

class FeedRepositoryImpl @Inject constructor(
    private val feedApi: ApiService
): FeedRepository, ApiHandleRepository() {
    override suspend fun getFeed(startIndex: Int, endIndex: Int): Resource<FeedResponse> {
        val feedRequest = FeedRequest(startIndex, endIndex)
        val apiPostReqFunc: ApiPostReqFunc<FeedRequest, FeedResponse> = { req ->
            feedApi.getFeed(req)
        }
        return apiPostReq(apiPostReqFunc, feedRequest)
    }
}