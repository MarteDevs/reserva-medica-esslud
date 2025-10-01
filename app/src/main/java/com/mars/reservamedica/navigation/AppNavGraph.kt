package com.mars.reservamedica.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.mars.reservamedica.core.ViewModel.MainViewModel
import com.mars.reservamedica.navigation.Screen
import com.mars.reservamedica.navigation.routes.detailRoute
import com.mars.reservamedica.navigation.routes.homeRoute
import com.mars.reservamedica.navigation.routes.introRoute

@Composable
fun AppNavGraph(
    nav: NavHostController,
    vm : MainViewModel
){
    NavHost(
        navController = nav,
        startDestination = Screen.Intro.route){
        introRoute(
            onStart = {
                nav.navigate(Screen.Home.route){
                    popUpTo(Screen.Intro.route){
                        inclusive = true
                    }
                }
            }
        )
        homeRoute(vm = vm)


        detailRoute(
            nav = nav,
            onBack = { nav.popBackStack() }
        )
    }
}