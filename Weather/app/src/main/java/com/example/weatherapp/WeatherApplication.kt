package com.example.weatherapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// every app contain hilt must have Application class with @HiltAndroidApp
@HiltAndroidApp // -> trigger the code generation
class WeatherApplication : Application()