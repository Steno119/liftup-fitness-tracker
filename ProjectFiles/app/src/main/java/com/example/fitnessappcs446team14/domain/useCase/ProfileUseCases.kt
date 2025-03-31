package com.example.fitnessappcs446team14.domain.useCase

import com.example.fitnessappcs446team14.domain.useCase.profileUC.GetUserProfileUC
import com.example.fitnessappcs446team14.domain.useCase.profileUC.SaveProfileEditUC
import com.example.fitnessappcs446team14.domain.useCase.profileUC.SetUserPrivacyUC

data class ProfileUseCases(
    val saveEditProfile: SaveProfileEditUC,
    val getUserProfile: GetUserProfileUC,
    val setUserPrivacy: SetUserPrivacyUC,
)