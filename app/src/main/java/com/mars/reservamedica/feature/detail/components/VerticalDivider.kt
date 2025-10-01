package com.mars.reservamedica.feature.detail.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color

@Composable
fun VerticalDivider(color: Color) {
    Box(
        modifier = Modifier.width(1.dp)
            .height(48.dp)
            .background(color)
    )
}