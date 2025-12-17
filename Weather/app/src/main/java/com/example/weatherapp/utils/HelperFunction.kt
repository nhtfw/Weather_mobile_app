package com.example.weatherapp.utils

import java.text.SimpleDateFormat
import java.util.Locale

fun getFormattedDate(dt: Number, pattern : String = "dd/MM/yyyy") =
    SimpleDateFormat(pattern, Locale.getDefault())
        .format(dt.toLong()*1000)

fun getIconUrl(icon : String) = "https://openweathermap.org/img/wn/$icon@2x.png"
