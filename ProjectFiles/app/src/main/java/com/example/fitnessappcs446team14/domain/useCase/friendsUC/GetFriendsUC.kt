package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.Friend
import javax.inject.Inject

class GetFriendsUC @Inject constructor(
    private val getFriendsRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve friends list"
        const val TAG = "GetFriendsUC"
    }

    suspend operator fun invoke(): Resource<List<Friend>> {
        val result = getFriendsRepository.getFriends()
        return if (result.data != null) {
            if (result.data.success) {
                val out = result.data.friends.map { username -> Friend(name = username, uid = username) }
                Resource.Success(out)
            } else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
