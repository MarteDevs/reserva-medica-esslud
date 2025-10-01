package com.mars.reservamedica.feature.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mars.reservamedica.R
// Asegúrate de que esta sea la ruta correcta a tu modelo de datos para el detalle
import com.mars.reservamedica.core.model.DoctorModel
import com.mars.reservamedica.feature.detail.components.RatingStat
import com.mars.reservamedica.feature.detail.components.StateColumn
import com.mars.reservamedica.feature.detail.components.VerticalDivider

@Composable
fun DetailBody(
    item: DoctorModel, // Cambiado de ProfessionalModel a DoctorModel
    onOpenWebsiste: (String) -> Unit,
    onSendSms:(mobile: String, body: String)->Unit,
    onDial:(mobile: String)->Unit,
    onDirection:(locationUrl: String)->Unit,
    onShare: (subject: String, text: String) -> Unit
) {
    val darkPurle = colorResource(R.color.darkPurple)
    val gray = colorResource(R.color.gray)
    // val lightPurle = colorResource(R.color.lightPurple) // No se usa, se podría eliminar

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = item.Name ?: "title",
            color = Color.Black,
            fontSize = 22.sp, // Corregido de 220.sp a 22.sp (sugerencia)
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
        )

        Text(
            text = item.Special ?: "Specialty",
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.location),
                contentDescription = null,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = item.Address ?: "Address",
                color = darkPurle,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            StateColumn("Patiens", value = item.Patiens ?: "-")
            VerticalDivider(color = gray)
            StateColumn( "Experience", value = "${item.Expriense ?: 0} Years")
            VerticalDivider(color = gray)
            RatingStat("Rating", rating = item.Rating ?: 0.0)
        }
    
        // Código comentado de "About" y "Contact" se mantiene igual
        // Si descomentas ese código, asegúrate de que las propiedades
        // item.Description, item.Website, item.Mobile también existan en tu ProfessionalModel
    }
}

// La función Column de abajo parece ser un error o código incompleto y no relacionado
// con DetailBody. Deberías revisarla o eliminarla si no es necesaria.
// @Composable
// fun Column(modifier: padding, content: @Composable () -> ContactRow) {
//    TODO("Not yet implemented")
// }
