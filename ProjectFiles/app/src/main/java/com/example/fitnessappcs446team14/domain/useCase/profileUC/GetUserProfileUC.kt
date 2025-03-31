package com.example.fitnessappcs446team14.domain.useCase.profileUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.SettingsModel
import com.example.fitnessappcs446team14.types.toKpiItemList
import javax.inject.Inject

class GetUserProfileUC @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve profile"
        const val TAG = "GetUserProfileUC"
    }

    suspend operator fun invoke(): Resource<Pair<List<KpiItem>, SettingsModel>> {
        val result = profileRepository.getUserProfile()
        return if (result.data != null) {
            Resource.Success(Pair(result.data.kpisWrapper.toKpiItemList(), result.data.settings))
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}