package com.example.weatherapp.customuis

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun AppBackground(
    modifier: Modifier = Modifier,
    //tham số này phải là ID của drawable resource
    @DrawableRes photoId : Int
) {

    Image(
        painter = painterResource(photoId),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            //điều chỉnh độ trong suốt (opacity)
            .alpha(0.7f)
            //dùng để làm mờ (blur)
            .blur(
                radius = 8.dp,
                //xác định cách xử lý vùng rìa (edge) khi làm mờ.
                edgeTreatment = BlurredEdgeTreatment.Unbounded
            )
    )
}