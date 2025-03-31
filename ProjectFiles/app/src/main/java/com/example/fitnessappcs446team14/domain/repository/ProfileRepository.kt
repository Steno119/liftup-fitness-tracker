package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileResponse
import com.example.fitnessappcs446team14.data.remote.api.getUserProfile.GetUserProfileResponse
import com.example.fitnessappcs446team14.data.remote.api.setUserPrivacy.SetUserPrivacyResponse

interface ProfileRepository {
    suspend fun saveEdit(
        name: String,
        email: String,
        username: String
    ): Resource<EditProfileResponse>

    suspend fun getUserProfile(): Resource<GetUserProfileResponse>

    suspend fun setUserPrivacy(
        isKpi: Boolean,
        public: Boolean,
    ): Resource<SetUserPrivacyResponse>
}