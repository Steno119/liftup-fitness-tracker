package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterResponse
import com.example.fitnessappcs446team14.types.Password


interface LoginRegisterRepository {
    suspend fun loginRegister(
        username: String = "",
        password: Password = Password(),
        newUser: Boolean = false
    ): Resource<LoginRegisterResponse>
}