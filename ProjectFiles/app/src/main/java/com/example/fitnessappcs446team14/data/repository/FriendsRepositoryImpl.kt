package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.EmptyRequest
import com.example.fitnessappcs446team14.data.remote.api.checkFriendStatus.CheckFriendStatusRequest
import com.example.fitnessappcs446team14.data.remote.api.checkFriendStatus.CheckFriendStatusResponse
import com.example.fitnessappcs446team14.data.remote.api.findUsers.FindUsersRequest
import com.example.fitnessappcs446team14.data.remote.api.findUsers.FindUsersResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendKpis.GetFriendKpisRequest
import com.example.fitnessappcs446team14.data.remote.api.getFriendKpis.GetFriendKpisResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendRequests.GetFriendRequestsResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriendWorkouts.GetFriendWorkoutsRequest
import com.example.fitnessappcs446team14.data.remote.api.getFriendWorkouts.GetFriendWorkoutsResponse
import com.example.fitnessappcs446team14.data.remote.api.getFriends.GetFriendsResponse
import com.example.fitnessappcs446team14.data.remote.api.updateFriendRequest.UpdateFriendRequestRequest
import com.example.fitnessappcs446team14.data.remote.api.updateFriendRequest.UpdateFriendRequestResponse
import com.example.fitnessappcs446team14.data.remote.service.FriendsApi
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.FriendRequestAction
import javax.inject.Inject

class FriendsRepositoryImpl @Inject constructor(
    private val friendsApiService: FriendsApi,
) : FriendsRepository, ApiHandleRepository() {

    override suspend fun getFriends(): Resource<GetFriendsResponse> {
        val getFriendsRequest = EmptyRequest
        val apiPostReqFunc: ApiPostReqFunc<EmptyRequest, GetFriendsResponse> = { req ->
            friendsApiService.getFriends(req)
        }
        return apiPostReq(apiPostReqFunc, getFriendsRequest)
    }

    override suspend fun getFriendRequests(): Resource<GetFriendRequestsResponse> {
        val getFriendRequestsRequest = EmptyRequest
        val apiPostReqFunc: ApiPostReqFunc<EmptyRequest, GetFriendRequestsResponse> = { req ->
            friendsApiService.getFriendRequests(req)
        }
        return apiPostReq(apiPostReqFunc, getFriendRequestsRequest)
    }

    override suspend fun findUsers(
        searchKey: String
    ): Resource<FindUsersResponse> {
        val findUsersRequest = FindUsersRequest(
            searchKey = searchKey
        )
        val apiPostReqFunc: ApiPostReqFunc<FindUsersRequest, FindUsersResponse> = { req ->
            friendsApiService.findUsers(req)
        }
        return apiPostReq(apiPostReqFunc, findUsersRequest)
    }

    override suspend fun checkFriendStatus(
        searchList: List<String>
    ): Resource<CheckFriendStatusResponse> {
        val checkFriendStatusRequest = CheckFriendStatusRequest(
            searchList = searchList
        )
        val apiPostReqFunc: ApiPostReqFunc<CheckFriendStatusRequest, CheckFriendStatusResponse> = { req ->
            friendsApiService.checkFriendStatus(req)
        }
        return apiPostReq(apiPostReqFunc, checkFriendStatusRequest)
    }

    override suspend fun updateFriendRequest(
        targetUser: String,
        action: FriendRequestAction,
    ): Resource<UpdateFriendRequestResponse> {
        val updateFriendRequestRequest = UpdateFriendRequestRequest(
            targetUser = targetUser,
        )
        val apiPostReqFunc: ApiPostReqFunc<UpdateFriendRequestRequest, UpdateFriendRequestResponse> = { req ->
            when (action) {
                FriendRequestAction.SEND -> friendsApiService.sendFriendRequest(req)
                FriendRequestAction.UNSEND -> friendsApiService.unsendFriendRequest(req)
                FriendRequestAction.ACCEPT -> friendsApiService.acceptFriendRequest(req)
                FriendRequestAction.DECLINE -> friendsApiService.declineFriendRequest(req)
                FriendRequestAction.REMOVE -> friendsApiService.removeFriend(req)
            }
        }
        return apiPostReq(apiPostReqFunc, updateFriendRequestRequest)
    }

    override suspend fun getFriendWorkouts(
        targetUser: String
    ): Resource<GetFriendWorkoutsResponse> {
        val getFriendWorkoutsRequest = GetFriendWorkoutsRequest(
            user = targetUser
        )
        val apiPostReqFunc: ApiPostReqFunc<GetFriendWorkoutsRequest, GetFriendWorkoutsResponse> = { req ->
            friendsApiService.getFriendWorkouts(req)
        }
        return apiPostReq(apiPostReqFunc, getFriendWorkoutsRequest)
    }

    override suspend fun getFriendKpis(
        targetUser: String
    ): Resource<GetFriendKpisResponse> {
        val getFriendKpisRequest = GetFriendKpisRequest(
            targetUser = targetUser
        )
        val apiPostReqFunc: ApiPostReqFunc<GetFriendKpisRequest, GetFriendKpisResponse> = { req ->
            friendsApiService.getFriendKpis(req)
        }
        return apiPostReq(apiPostReqFunc, getFriendKpisRequest)
    }
}
