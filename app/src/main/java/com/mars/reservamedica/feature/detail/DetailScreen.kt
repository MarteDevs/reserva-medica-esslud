package com.mars.reservamedica.feature.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mars.reservamedica.core.model.DoctorModel


@Composable
fun DetailScreen(
    item: DoctorModel,
    onBack: () -> Unit,
    onOpenWebsiste: (String) -> Unit,
    onSendSms:(mobile: String, body: String)->Unit,
    onDial:(mobile: String)->Unit,
    onDirection:(locationUrl: String)->Unit,
    onShare: (subject: String, text: String) -> Unit
) {
    Column (
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
    ){
        Box(
            modifier = Modifier.fillMaxSize()){

            DetailHeader(
                pictureUrl = item.Picture,
                onback = onBack
            )
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 50.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 400.dp)
            ){
                DetailBody(
                    item = item,
                    onOpenWebsiste = onOpenWebsiste,
                    onSendSms = onSendSms,
                    onDial = onDial,
                    onDirection = onDirection,
                    onShare = onShare
                )

            }

        }

    }
}