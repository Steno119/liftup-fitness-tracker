package com.example.fitnessappcs446team14.data.remote.interceptors

import com.example.fitnessappcs446team14.common.TokenManager
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class TokenResponseInterceptor @Inject constructor(
    private val tokenManager: TokenManager
): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())

        if (response.code() == 401) {
            tokenManager.clearToken()
        }

        return response
    }
}