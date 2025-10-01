package com.mars.reservamedica.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mars.reservamedica.R
import com.mars.reservamedica.core.model.DoctorModel


@Composable
private fun DoctorCard(item: DoctorModel, onClick: () -> Unit) {
    android.util.Log.d("DoctorCard", "Loading doctor card for ${item.Name} with picture URL: ${item.Picture}")

    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(width = 190.dp, height = 260.dp),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(165.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(color = colorResource(R.color.lightPurple)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = item.Picture,
                    contentDescription = "${item.Name} photo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit,
                    onLoading = {
                        android.util.Log.d("DoctorCard", "Loading image for ${item.Name}...")
                    },
                    onSuccess = {
                        android.util.Log.d("DoctorCard", "Successfully loaded image for ${item.Name}")
                    },
                    onError = {
                        android.util.Log.e("DoctorCard", "Error loading image for ${item.Name}: ${it.result.throwable.message}")
                    }
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = item.Name,
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))
            Text(
                text = item.Special,
                color = colorResource(R.color.gray),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )

            Spacer(Modifier.weight(1f))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.star),
                    contentDescription = null,
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = item.Rating.toString(),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.weight(1f))

                Image(
                    painter = painterResource(id = R.drawable.experience),
                    contentDescription = null,
                )

                Spacer(Modifier.width(4.dp))

                Text(
                    text = "${item.Expriense} yrs",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }
        }

    }

}

@Composable
fun DoctorRow(
    items: List<DoctorModel>,
    oncClick: (DoctorModel) -> Unit
) {
    Box(
        Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .heightIn(min = 260.dp)
    ) {
        if (items.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
            ) {
                items(items.size) { index ->
                    DoctorCard(
                        item = items[index],
                        onClick = { oncClick(items[index]) }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun DoctorCardPreview() {
    val item = DoctorModel(
        Id = 0,
        Name = "Dr. Michael Roberts",
        Special = "Orthopedics",
        Picture = "https://firebasestorage.googleapis.com/v0/b/project198-ee047.appspot.com/o/Dr.%20Michael%20Roberts.png",
        Rating = 4.2,
        Expriense = 20,
        Address = "8502 Preston Rd, Inglewood, Maine 98380",
        Biography = "A board-certified with over 25 years of experience...",
        Location = "http://maps.google.com/maps?q=loc:31.995801008207952,44.31452133516133",
        Mobile = "00123456789",
        Patiens = "1200+",
        Site = "http://www.test.com"
    )
    DoctorCard(item = item, onClick = {})

}