package com.example.fitnessappcs446team14.data.remote.api.editProfile

import com.google.gson.annotations.SerializedName

data class EditProfileRequest(
    @SerializedName("name") val name: String = "",
    @SerializedName("email") val email: String = "",
    @SerializedName("username") val username: String = "",
)
