package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.RequestedFriend
import javax.inject.Inject

class GetFriendRequestsUC @Inject constructor(
    private val getFriendRequestsRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve friend requests"
        const val TAG = "GetFriendRequestsUC"
    }

    suspend operator fun invoke(): Resource<List<RequestedFriend>> {
        val result = getFriendRequestsRepository.getFriendRequests()
        return if (result.data != null) {
            if (result.data.success) {
                val out = result.data.requests.map { username -> RequestedFriend(name = username, uid = username) }
                Resource.Success(out)
            } else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
