package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.FriendRequestAction
import javax.inject.Inject

class UpdateFriendRequestUC @Inject constructor(
    private val updateFriendRequestRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val FAILED = "We were unable to update your friend request."
        const val TAG = "UpdateFriendRequestUC"
    }

    suspend operator fun invoke(
        targetUser: String,
        action: FriendRequestAction,
    ): Resource<Boolean> {
        val result = updateFriendRequestRepository.updateFriendRequest(targetUser, action)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true) else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
