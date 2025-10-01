package com.mars.reservamedica.feature.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.rememberAsyncImagePainter
import com.mars.reservamedica.core.model.CategoryModel
import com.mars.reservamedica.R
import com.mars.reservamedica.core.model.DoctorModel

private const val TAG = "CategoryItem"

@Composable
private fun CategoryItem(item: CategoryModel){
    Column(modifier = Modifier
        .wrapContentSize()
        .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier
            .size(78.dp)
            .clip(CircleShape)
            .background(colorResource(id = R.color.lightPurple)),
            contentAlignment = Alignment.Center
        ){
            if (item.imageUrl.isNotEmpty()) {
                Log.d("CategoryItem", "Attempting to load image for ${item.name} with URL: ${item.imageUrl}")
                SubcomposeAsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.name,
                    modifier = Modifier
                        .size(48.dp)
                        .padding(8.dp),
                    contentScale = ContentScale.Fit,
                    loading = {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = colorResource(id = R.color.darkPurple),
                            strokeWidth = 2.dp
                        )
                    },
                    error = {
                        Log.e("CategoryItem", "Error loading image for ${item.name}: ${item.imageUrl}")
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_dialog_alert),
                            contentDescription = "Error loading image",
                            tint = Color.Red,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                )
            } else {
                Log.w("CategoryItem", "Empty image URL for category: ${item.name}")
                // Placeholder para URLs vacías
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = "No image",
                    tint = colorResource(id = R.color.darkPurple),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(height = 8.dp))
        Text(
            text = item.name,
            color = colorResource(id = R.color.darkPurple),
        )
    }

}

@Preview
@Composable
private fun CategoryItemPreview(){
    // Changed Picture to imageUrl
    val item = CategoryModel(id =1, name = "Medicina General", imageUrl = "") 
    CategoryItem(item = item)
}

@Composable
fun CategoryRow(items: List<CategoryModel>, onClick: (DoctorModel) -> Unit){
   Box(
       Modifier.fillMaxWidth().heightIn(min = 100.dp)
   ){
       if(items.isEmpty()){
           CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
       }else{
           LazyRow (contentPadding = PaddingValues(horizontal = 16.dp),
               modifier = Modifier.padding(top = 16.dp)
           ){
               items(items.size){index ->
                   CategoryItem(item = items[index])
               }
           }

       }
   }

}