package com.example.fitnessappcs446team14.domain.useCase.friendsUC

import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.toKpiItemList
import javax.inject.Inject

class GetFriendKpisUC @Inject constructor(
    private val friendsRepository: FriendsRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve friend's KPIs"
        const val TAG = "GetFriendKpisUC"
    }

    suspend operator fun invoke(
        targetUser: String
    ): Resource<List<KpiItem>> {
        val result = friendsRepository.getFriendKpis(
            targetUser = targetUser
        )
        return if (result.data != null) {
            val out = result.data.kpisWrapper.toKpiItemList()
            Resource.Success(out)
        } else {
            Resource.Error("KPIs are private.")
        }
    }
}
