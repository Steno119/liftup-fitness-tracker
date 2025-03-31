package com.example.fitnessappcs446team14.domain.useCase.profileUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import javax.inject.Inject

class SetUserPrivacyUC @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to change setting"
        const val TAG = "SetUserPrivacyUC"
    }

    suspend operator fun invoke(
        isKpi: Boolean,
        public: Boolean
    ): Resource<Boolean> {
        val result = profileRepository.setUserPrivacy(isKpi = isKpi, public = public)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true)
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}
