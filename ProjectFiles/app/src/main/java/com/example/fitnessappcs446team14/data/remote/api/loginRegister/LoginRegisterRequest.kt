package com.example.fitnessappcs446team14.data.remote.api.loginRegister

import com.example.fitnessappcs446team14.types.Password
import com.google.gson.annotations.SerializedName

data class LoginRegisterRequest(
    @SerializedName("username") val username: String = "",
    @SerializedName("password") val password: Password = Password()
)
