package com.example.fitnessappcs446team14.data.remote.service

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
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface FriendsApi {
    @Headers("Content-Type: application/json")
    @POST("get_friends")
    suspend fun getFriends(@Body userData: EmptyRequest): Response<GetFriendsResponse>

    @Headers("Content-Type: application/json")
    @POST("get_friend_requests")
    suspend fun getFriendRequests(@Body userData: EmptyRequest): Response<GetFriendRequestsResponse>

    @Headers("Content-Type: application/json")
    @POST("find_users")
    suspend fun findUsers(@Body userData: FindUsersRequest): Response<FindUsersResponse>

    @Headers("Content-Type: application/json")
    @POST("check_friend_status_list")
    suspend fun checkFriendStatus(@Body userData: CheckFriendStatusRequest): Response<CheckFriendStatusResponse>

    @Headers("Content-Type: application/json")
    @POST("send_request")
    suspend fun sendFriendRequest(@Body userData: UpdateFriendRequestRequest): Response<UpdateFriendRequestResponse>

    @Headers("Content-Type: application/json")
    @POST("remove_request")
    suspend fun unsendFriendRequest(@Body userData: UpdateFriendRequestRequest): Response<UpdateFriendRequestResponse>

    @Headers("Content-Type: application/json")
    @POST("accept_request")
    suspend fun acceptFriendRequest(@Body userData: UpdateFriendRequestRequest): Response<UpdateFriendRequestResponse>

    @Headers("Content-Type: application/json")
    @POST("decline_request")
    suspend fun declineFriendRequest(@Body userData: UpdateFriendRequestRequest): Response<UpdateFriendRequestResponse>

    @Headers("Content-Type: application/json")
    @POST("remove_friend")
    suspend fun removeFriend(@Body userData: UpdateFriendRequestRequest): Response<UpdateFriendRequestResponse>

    @Headers("Content-Type: application/json")
    @POST("get_friend_workouts")
    suspend fun getFriendWorkouts(@Body userData: GetFriendWorkoutsRequest): Response<GetFriendWorkoutsResponse>

    @Headers("Content-Type: application/json")
    @POST("get_friend_kpis")
    suspend fun getFriendKpis(@Body userData: GetFriendKpisRequest): Response<GetFriendKpisResponse>
}
