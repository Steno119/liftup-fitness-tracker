package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileRequest
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileResponse
import com.example.fitnessappcs446team14.data.remote.service.ProfileApi
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val profileApi: ProfileApi
): ProfileRepository, ApiHandleRepository() {
    override suspend fun saveEdit(
        name: String,
        email: String,
        username: String
    ): Resource<EditProfileResponse> {
        val editProfileRequest = EditProfileRequest(name, email, username)
        val apiPostReqFunc: ApiPostReqFunc<EditProfileRequest, EditProfileResponse> = { req ->
            profileApi.saveProfile(req)
        }
        return apiPostReq(apiPostReqFunc, editProfileRequest)
    }

}