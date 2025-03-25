package com.example.fitnessappcs446team14

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.fitnessappcs446team14.domain.viewModel.TokenViewModel
import com.example.fitnessappcs446team14.navigation.AppNavigation
import com.example.fitnessappcs446team14.ui.theme.FitnessAppCS446Team14Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val tokenViewModel: TokenViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FitnessAppCS446Team14Theme(darkTheme = false) {
                AppNavigation(
                    tokenViewModel = tokenViewModel
                )
            }
        }
    }
}