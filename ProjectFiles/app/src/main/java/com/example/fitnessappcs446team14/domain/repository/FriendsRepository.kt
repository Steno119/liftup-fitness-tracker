package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.checkFriendStatus.CheckFriendStatusResponse
import com.example.fitnessappcs446team14.data.remote.api.findUsers.FindUsersResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendKpis.GetFriendKpisResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendRequests.GetFriendRequestsResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendWorkouts.GetFriendWorkoutsResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriends.GetFriendsResponse
import com.example.fitnessappcs446team14.data.remote.api.updateFriendRequest.UpdateFriendRequestResponse
import com.example.fitnessappcs446team14.types.FriendRequestAction

interface FriendsRepository {
    suspend fun getFriends(): Resource<GetFriendsResponse>
    suspend fun getFriendRequests(): Resource<GetFriendRequestsResponse>

    suspend fun findUsers(
        searchKey: String
    ): Resource<FindUsersResponse>

    suspend fun checkFriendStatus(
        searchList: List<String>
    ): Resource<CheckFriendStatusResponse>

    suspend fun updateFriendRequest(
        targetUser: String,
        action: FriendRequestAction,
    ): Resource<UpdateFriendRequestResponse>

    suspend fun getFriendWorkouts(
        targetUser: String,
    ): Resource<GetFriendWorkoutsResponse>

    suspend fun getFriendKpis(
        targetUser: String,
    ): Resource<GetFriendKpisResponse>
}
