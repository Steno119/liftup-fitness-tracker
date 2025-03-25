package com.example.fitnessappcs446team14.common

import android.content.SharedPreferences
import com.example.fitnessappcs446team14.common.Constants.JWT_TOKEN
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class TokenManager @Inject constructor(
    private val sharedPreferences: SharedPreferences
) {
    fun getToken(): String? {
        return sharedPreferences.getString(JWT_TOKEN, null)
    }

    // Doesn't work yet
    fun getTokenFlow(): Flow<String?> {
        return flow {
            emit(sharedPreferences.getString(JWT_TOKEN, null))
        }
    }

    fun saveToken(token: String?) {
        if (token != null) {
            sharedPreferences.edit().putString(JWT_TOKEN, token).apply()
        }
    }

    fun clearToken() {
        sharedPreferences.edit().remove(JWT_TOKEN).apply()
    }
}