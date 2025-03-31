package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileResponse

interface ProfileRepository {
    suspend fun saveEdit(
        name: String,
        email: String,
        username: String
    ): Resource<EditProfileResponse>
}