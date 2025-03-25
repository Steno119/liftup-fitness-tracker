package com.example.fitnessappcs446team14.domain.useCase

import com.example.fitnessappcs446team14.domain.useCase.AuthUC.AuthUC
import com.example.fitnessappcs446team14.domain.useCase.AuthUC.LoginRegisterUC

data class AuthUseCases(
    val authUC: AuthUC,
    val loginRegister: LoginRegisterUC
)
