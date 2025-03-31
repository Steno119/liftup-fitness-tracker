package com.example.fitnessappcs446team14.domain.useCase

import com.example.fitnessappcs446team14.domain.useCase.friendsUC.CheckFriendStatusUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendKpisUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendRequestsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendWorkoutsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.SearchUsersUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.UpdateFriendRequestUC

data class FriendsUseCases (
    val getFriends: GetFriendsUC,
    val getFriendRequests: GetFriendRequestsUC,
    val searchUsers: SearchUsersUC,
    val updateFriendRequest: UpdateFriendRequestUC,
    val checkFriendStatus: CheckFriendStatusUC,
    val getFriendWorkouts: GetFriendWorkoutsUC,
    val getFriendKpis: GetFriendKpisUC,
)
