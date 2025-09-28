package com.mars.reservamedica.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mars.reservamedica.core.ViewModel.MainViewModel
import com.mars.reservamedica.feature.home.MainScreen
import com.mars.reservamedica.navigation.Screen

fun NavGraphBuilder.homeRoute(
    vm: MainViewModel,
){
    composable (Screen.Home.route ){
        val categories by vm.category.observeAsState(initial = emptyList())

        LaunchedEffect(key1 = Unit){
            if (categories.isEmpty()) vm.loadCategories()
        }

        MainScreen(viewModel = vm)
    }
}