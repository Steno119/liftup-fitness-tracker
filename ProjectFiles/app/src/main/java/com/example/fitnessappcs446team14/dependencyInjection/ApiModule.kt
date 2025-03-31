package com.example.fitnessappcs446team14.dependencyInjection

import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.data.remote.interceptors.AuthInterceptor
import com.example.fitnessappcs446team14.data.remote.interceptors.TokenResponseInterceptor
import com.example.fitnessappcs446team14.data.remote.service.AuthApi
import com.example.fitnessappcs446team14.data.remote.service.ProfileApi
import com.example.fitnessappcs446team14.data.remote.service.ExerciseApi
import com.example.fitnessappcs446team14.data.remote.service.FriendsApi
import com.example.fitnessappcs446team14.data.remote.service.WorkoutApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {
    private const val baseURL = "http://3.148.17.190:5000/"
    private const val connectionTimeout = 120L

    @Singleton
    @Provides
    fun provideAuthInterceptor(tokenManager: TokenManager): AuthInterceptor {
        return AuthInterceptor(tokenManager)
    }

    @Singleton
    @Provides
    fun provideTokenResponseInterceptor(tokenManager: TokenManager): TokenResponseInterceptor {
        return TokenResponseInterceptor(tokenManager)
    }

    @Singleton
    @Provides
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor,
        tokenResponseInterceptor: TokenResponseInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(tokenResponseInterceptor)
            .connectTimeout(connectionTimeout, TimeUnit.SECONDS)
            .readTimeout(connectionTimeout, TimeUnit.SECONDS)
            .writeTimeout(connectionTimeout, TimeUnit.SECONDS)
            .build()
    }

    @Singleton
    @Provides
    fun provideWorkoutApi(okHttpClient: OkHttpClient): WorkoutApi {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(WorkoutApi::class.java)
    }

    @Singleton
    @Provides
    fun provideExerciseApi(okHttpClient: OkHttpClient): ExerciseApi {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(ExerciseApi::class.java)
    }

    @Singleton
    @Provides
    fun provideFriendsApi(okHttpClient: OkHttpClient): FriendsApi {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(FriendsApi::class.java)
    }

    @Singleton
    @Provides
    fun provideAuthApi(okHttpClient: OkHttpClient): AuthApi {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(AuthApi::class.java)
    }

    @Singleton
    @Provides
    fun provideProfileApi(okHttpClient: OkHttpClient): ProfileApi {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(ProfileApi::class.java)
    }
}