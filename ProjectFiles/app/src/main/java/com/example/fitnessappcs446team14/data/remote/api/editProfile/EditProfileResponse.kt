package com.example.fitnessappcs446team14.data.remote.api.editProfile

import com.google.gson.annotations.SerializedName

data class EditProfileResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("token") val token: String?,
    @SerializedName("error") val error: String?
)