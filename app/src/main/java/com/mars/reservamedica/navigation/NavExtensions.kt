package com.mars.reservamedica.navigation

import androidx.navigation.NavController
import com.mars.reservamedica.core.model.DoctorModel

fun NavController.navigateToDetail(doctor: DoctorModel) {
    currentBackStackEntry?.savedStateHandle?.set("doctor", doctor)
    navigate(Screen.Detail.route)


}