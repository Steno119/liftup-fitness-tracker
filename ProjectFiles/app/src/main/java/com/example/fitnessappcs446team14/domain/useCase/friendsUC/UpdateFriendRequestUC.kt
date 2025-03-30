package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.FriendRequestAction
import javax.inject.Inject

class UpdateFriendRequestUC @Inject constructor(
    private val updateFriendRequestRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val TAG = "UpdateFriendRequestUC"
    }

    fun getErrorMessage(action: FriendRequestAction): String {
        return when (action) {
            FriendRequestAction.SEND -> {
                "Failed to send friend request"
            }
            FriendRequestAction.UNSEND -> {
                "Failed to remove friend request"
            }
            FriendRequestAction.ACCEPT -> {
                "Failed to accept friend request"
            }
            FriendRequestAction.DECLINE -> {
                "Failed to reject friend request"
            }
            FriendRequestAction.REMOVE -> {
                "Failed to remove friend"
            }
        }
    }

    suspend operator fun invoke(
        targetUser: String,
        action: FriendRequestAction,
    ): Resource<Boolean> {
        val result = updateFriendRequestRepository.updateFriendRequest(targetUser, action)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true)
            else Resource.Error(getErrorMessage(action))
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
