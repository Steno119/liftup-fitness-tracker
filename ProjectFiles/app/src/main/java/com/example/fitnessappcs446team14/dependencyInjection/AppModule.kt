package com.example.fitnessappcs446team14.dependencyInjection

import com.example.fitnessappcs446team14.data.remote.service.ApiService
import com.example.fitnessappcs446team14.data.repository.LoginRegisterRepositoryImpl
import com.example.fitnessappcs446team14.domain.repository.LoginRegisterRepository
import com.example.fitnessappcs446team14.domain.useCase.LoginRegisterUC
import com.example.fitnessappcs446team14.domain.useCase.LoginRegisterUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun provideLoginRegisterRepository(
        loginRegisterApi: ApiService
    ): LoginRegisterRepository {
        return LoginRegisterRepositoryImpl(loginRegisterApi)
    }

    @Singleton
    @Provides
    fun provideLoginRegisterUseCases(
        loginRegisterRepository: LoginRegisterRepository
    ): LoginRegisterUseCases {
        return LoginRegisterUseCases(
            loginRegister = LoginRegisterUC(loginRegisterRepository),
        )
    }
}