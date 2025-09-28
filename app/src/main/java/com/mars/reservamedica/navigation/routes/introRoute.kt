package com.mars.reservamedica.navigation.routes

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mars.reservamedica.feature.intro.IntroScreen
import com.mars.reservamedica.navigation.Screen
import kotlinx.coroutines.CoroutineStart

fun NavGraphBuilder.introRoute(onStart:()->Unit){
    composable(Screen.Intro.route){
        IntroScreen(onStartClick = onStart)
    }
}