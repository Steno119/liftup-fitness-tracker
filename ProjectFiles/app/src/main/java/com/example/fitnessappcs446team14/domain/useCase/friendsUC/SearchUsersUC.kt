package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.SearchedUser
import com.example.fitnessappcs446team14.types.searchResponseToSearchedUser
import javax.inject.Inject

class SearchUsersUC @Inject constructor(
    private val searchFriendsRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve user list"
        const val TAG = "SearchFriendsUC"
    }

    suspend operator fun invoke(
        searchKey: String,
    ): Resource<List<SearchedUser>> {
        // Start by getting list of users
        val response = searchFriendsRepository.findUsers(searchKey)
        if (response.data == null) {
            Log.e(TAG, UNEXPECTED_ERROR)
            return Resource.Error(UNEXPECTED_ERROR)
        }

        // Using returned list of users, check statuses of each user
        val userList = response.data.userList
        if (userList.isEmpty()) return Resource.Success(emptyList())

        val result = searchFriendsRepository.checkFriendStatus(userList)
        return if (result.data != null) {
            Resource.Success(searchResponseToSearchedUser(result.data.statusList))
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            return Resource.Error(UNEXPECTED_ERROR)

        }
    }
}
