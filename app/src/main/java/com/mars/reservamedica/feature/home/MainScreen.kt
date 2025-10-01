package com.mars.reservamedica.feature.home

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mars.reservamedica.core.ViewModel.MainViewModel
import com.mars.reservamedica.core.model.DoctorModel


@Composable

fun MainScreen(
    viewModel: MainViewModel,
    onOpenDoctorDetail: (DoctorModel) -> Unit

){
    val categories by viewModel.category.observeAsState(initial = emptyList())
    val doctors  by viewModel.doctors.observeAsState(initial = emptyList())

    LaunchedEffect(key1 = Unit){
        if(categories.isEmpty()){
            viewModel.loadCategories()
        }
        if (doctors.isEmpty()){
            viewModel.loadDoctors()
        }
    }
    var selectedBottom by remember { mutableStateOf(value = 0) }

    Scaffold (containerColor = Color.White,
        bottomBar = {
            HomeBottomBar(
                selected = selectedBottom,
                onSelect = {selectedBottom = it}
            )
        }
        ){ inner ->
        LazyColumn(contentPadding = inner){
            item { HomeHeader()}
            item { Banner()}
            item { SectionHeader(title = "Especialidades Medicas", onSeeAll = null)}
            item { CategoryRow( items = categories, onClick = onOpenDoctorDetail) }
            item { SectionHeader(title = "Medicos Disponibles", onSeeAll = {})}
            item {
                DoctorRow(
                    items = doctors,
                    oncClick = { doctor ->
                        // TODO: Implementar navegación al detalle del doctor
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun MainScreenPreview(){
    val viewModel: MainViewModel = viewModel()
    MainScreen(viewModel = viewModel)
}
