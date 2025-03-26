package com.example.fitnessappcs446team14.domain.useCase

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FeedRepository
import com.example.fitnessappcs446team14.types.WorkoutItem
import javax.inject.Inject

class GetFeedUC @Inject constructor(
    private val feedRepository: FeedRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val TAG = "GetFeedUC"
    }

    suspend operator fun invoke(
        startIndex: Int,
        endIndex: Int
    ): Resource<List<WorkoutItem>> {
        val result = feedRepository.getFeed(startIndex, endIndex)
        return if (result.data != null) {
            Resource.Success(result.data.feed)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}