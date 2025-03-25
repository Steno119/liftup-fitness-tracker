package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.AuthResponse
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterRequest
import com.example.fitnessappcs446team14.data.remote.service.AuthApi
import com.example.fitnessappcs446team14.domain.repository.AuthRepository
import com.example.fitnessappcs446team14.types.Password
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
) : AuthRepository, ApiHandleRepository() {

    override suspend fun authenticate(): Resource<AuthResponse> {
        val apiGetReqFunc: ApiGetReqFunc<AuthResponse> = { authApi.authenticate() }
        return apiGetReq(apiGetReqFunc)
    }

    override suspend fun loginRegister(
        username: String,
        password: Password,
        newUser: Boolean
    ): Resource<AuthResponse> {
        val loginRegisterRequest = LoginRegisterRequest(username = username, password = password)
        val apiPostReqFunc: ApiPostReqFunc<LoginRegisterRequest, AuthResponse> = { req ->
            if (newUser) {
                authApi.register(req)
            } else {
                authApi.login(req)
            }
        }
        return apiPostReq(apiPostReqFunc, loginRegisterRequest)
    }
}