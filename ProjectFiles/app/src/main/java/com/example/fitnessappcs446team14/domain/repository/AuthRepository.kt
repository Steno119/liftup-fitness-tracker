package com.example.fitnessappcs446team14.domain.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.AuthResponse
import com.example.fitnessappcs446team14.types.Password


interface AuthRepository {
    suspend fun authenticate(): Resource<AuthResponse>
    suspend fun loginRegister(
        username: String = "",
        password: Password = Password(),
        newUser: Boolean = false
    ): Resource<AuthResponse>
}