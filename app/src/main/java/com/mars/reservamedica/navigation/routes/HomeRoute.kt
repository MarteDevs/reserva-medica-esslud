package com.mars.reservamedica.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.mars.reservamedica.core.ViewModel.MainViewModel
import com.mars.reservamedica.core.model.DoctorModel
import com.mars.reservamedica.feature.home.MainScreen
import com.mars.reservamedica.navigation.Screen

fun NavGraphBuilder.homeRoute(
    vm: MainViewModel,
    onOpenDetail: (DoctorModel) -> Unit
){
    composable (Screen.Home.route ){
        val categories by vm.category.observeAsState(  emptyList())
        val doctors by vm.doctors.observeAsState( emptyList())
        LaunchedEffect(key1 = Unit){
            if (categories.isEmpty()) vm.loadCategories()
            if (doctors.isEmpty()) vm.loadDoctors()
        }

        MainScreen(viewModel = vm,
            onOpenDoctorDetail = onOpenDetail
        )
    }
}