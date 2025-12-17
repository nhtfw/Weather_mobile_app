package com.example.weatherapp.utils

import android.content.Context
import androidx.compose.ui.platform.LocalContext
import coil.ImageLoader

fun createDefaultImageLoader(context: Context) =
    ImageLoader.Builder(context)
    .crossfade(true)
    .build()

