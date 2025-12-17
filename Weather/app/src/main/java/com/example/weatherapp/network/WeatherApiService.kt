package com.example.weatherapp.network

import com.example.weatherapp.data.CurrentWeather
import com.example.weatherapp.data.ForecastWeather
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Url


//
//private val retrofit = Retrofit.Builder()
//    .baseUrl(BASE_URL)
//    //dùng Gson để tự động chuyển JSON thành object Kotlin.
//    .addConverterFactory(GsonConverterFactory.create())
//    .build()

//Retrofit sẽ tự tạo ra class thật để thực thi các hàm này.
interface WeatherApiService {
    @GET()
    suspend fun getCurrentWeather(@Url endUrl: String) : CurrentWeather

    @GET()
    suspend fun getForecastWeather(@Url endUrl: String) : ForecastWeather
}

//object WeatherApi {
//    //by lazy → chỉ tạo khi dùng lần đầu → tiết kiệm tài nguyên.
//    val retrofitService : WeatherApiService by lazy {
//        //nhờ retrofit.create(WeatherApiService::class.java) mà retrofit mới tự động tạo class implement các hàm get ở trên
//        retrofit.create(WeatherApiService::class.java)
//    }
//}