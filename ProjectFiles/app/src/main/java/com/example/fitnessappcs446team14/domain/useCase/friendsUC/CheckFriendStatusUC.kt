package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.SearchStatusResponse
import javax.inject.Inject

class CheckFriendStatusUC @Inject constructor(
    private val checkFriendStatusRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to check friend status"
        const val TAG = "CheckFriendStatusUC"
    }

    suspend operator fun invoke(
        targetUser: String,
    ): Resource<SearchStatusResponse> {
        // Create list of only one user and check their status
        val userList = listOf(targetUser)
        val result = checkFriendStatusRepository.checkFriendStatus(userList)
        return if (result.data != null) {
            if (result.data.statusList.isEmpty()) Resource.Error(FAILED) else {
                val target = result.data.statusList[targetUser]
                if (target == null) Resource.Error(FAILED) else Resource.Success(target)
            }
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            return Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
