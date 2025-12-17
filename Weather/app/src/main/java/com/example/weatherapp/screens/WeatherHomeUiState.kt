package com.example.weatherapp.screens

import com.example.weatherapp.data.CurrentWeather
import com.example.weatherapp.data.ForecastWeather

data class Weather(
    val currentWeather: CurrentWeather,
    val forecastWeather: ForecastWeather
)

//sealed class trong Kotlin là một class đóng (sealed) chỉ cho phép các lớp con nằm trong cùng file.
//Nó giúp bạn tạo ra một tập giá trị cố định giống như enum nhưng mạnh hơn vì có thể chứa dữ liệu.
//giới hạn số class impl của class/interface
//chỉ những lớp con ở bên trong mới extend/impl được
sealed interface WeatherHomeUiState{
    data class Success(val weather : Weather) : WeatherHomeUiState
    data object Error : WeatherHomeUiState
    data object Loading : WeatherHomeUiState
}

sealed interface ConnectivityState {
    data object Available : ConnectivityState
    data object Unvailable : ConnectivityState
}