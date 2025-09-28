package com.mars.reservamedica.feature.intro

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import com.mars.reservamedica.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.layout.ContentScale


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IntroScreen(onStartClick: () -> Unit) {
    Box (
        modifier = Modifier.fillMaxSize().background(color = colorResource(id = R.color.purple))
    ){
        Image(
            painterResource(id=R.drawable.white_halo),
            contentDescription = null,
            modifier = Modifier.align(Alignment.TopCenter).fillMaxSize(),
            contentScale = ContentScale.FillWidth
        )

        Image(
            painterResource(id=R.drawable.intro_women),
            contentDescription = null,
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxSize(),
            contentScale = ContentScale.FillWidth
        )
        Spacer(Modifier.height(height = 24.dp))

        Column(modifier = Modifier
            .align(Alignment.TopStart)
            .statusBarsPadding()
            .padding(start = 16.dp, top = 16.dp,end = 16.dp)
        ){
            Text(text = stringResource(id = R.string.sub_intro),
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(height = 24.dp))
            Button(onClick = onStartClick,
                modifier = Modifier.size(width = 170.dp, height = 60.dp),
                shape = RoundedCornerShape(size = 100.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.darkPurple),
                    contentColor = colorResource(id = R.color.white)
                ),
                contentPadding = PaddingValues(start = 8.dp, end = 16.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically){
                    Text(text = stringResource(id = R.string.get_started), fontSize = 20.sp)
                    Icon(painter = painterResource(id = R.drawable.white_arrow), contentDescription = null, tint = colorResource(id = R.color.white))

                }
            }
        }
    }

}

@Preview
@Composable
fun IntroScreenPreview() {
    IntroScreen(onStartClick = {})
}