package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterResponse
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterRequest
import com.example.fitnessappcs446team14.data.remote.service.ApiService
import com.example.fitnessappcs446team14.domain.repository.LoginRegisterRepository
import com.example.fitnessappcs446team14.types.Password
import javax.inject.Inject

class LoginRegisterRepositoryImpl @Inject constructor(
    private val loginRegisterApi: ApiService,
) : LoginRegisterRepository, ApiHandleRepository() {

    override suspend fun loginRegister(
        username: String,
        password: Password,
        newUser: Boolean
    ): Resource<LoginRegisterResponse> {
        val loginRegisterRequest = LoginRegisterRequest(username = username, password = password)
        val apiPostReqFunc: ApiPostReqFunc<LoginRegisterRequest, LoginRegisterResponse> = { req ->
            if (newUser) {
                loginRegisterApi.register(req)
            } else {
                loginRegisterApi.login(req)
            }
        }
        return apiPostReq(apiPostReqFunc, loginRegisterRequest)
    }
}