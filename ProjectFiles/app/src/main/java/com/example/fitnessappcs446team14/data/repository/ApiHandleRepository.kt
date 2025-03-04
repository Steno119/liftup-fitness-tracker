package com.example.fitnessappcs446team14.data.repository

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterRequest
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

abstract class ApiHandleRepository {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val SERVER_ERROR =
            "Unable to access server. Please ensure you are connected to the network."
        const val UNKNOWN_ERROR = "Something went wrong."
        const val TAG = "ApiHandleRepository"
    }

    suspend fun <T> apiPostReq(
        apiPostReq: ApiPostReqFunc<T>,
        userData: LoginRegisterRequest
    ): Resource<T> {
        return try { /* Automatically run on IoDispatcher since Retrofit switches automatically  */
            val response = apiPostReq(userData)
            if (response.isSuccessful) {
                response.body()?.let {
                    return Resource.Success(it)
                }
            }
            Resource.Error(response.message())
        } catch (e: HttpException) {
            Log.e(TAG, e.localizedMessage ?: UNEXPECTED_ERROR)
            Resource.Error(e.localizedMessage ?: UNEXPECTED_ERROR)
        } catch (e: IOException) {
            Log.e(TAG, SERVER_ERROR + " " + e.localizedMessage)
            Resource.Error(SERVER_ERROR)
        } catch (e: Exception) {
            Log.e(TAG, UNKNOWN_ERROR + " " + e.localizedMessage)
            Resource.Error(UNKNOWN_ERROR)
        }
    }
}


typealias ApiPostReqFunc<T> = suspend (userData: LoginRegisterRequest) -> Response<T>