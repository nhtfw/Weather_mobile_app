package com.example.weatherapp.screens

import android.app.Application
import android.net.ConnectivityManager
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.weatherapp.data.ConnectivityRepository
import com.example.weatherapp.data.CurrentWeather
import com.example.weatherapp.data.DefaultConnectivityRepository
import com.example.weatherapp.data.ForecastWeather
import com.example.weatherapp.data.WeatherRepository
import com.example.weatherapp.data.WeatherRepositoryImpl
import com.example.weatherapp.utils.WEATHER_API_KEY
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherHomeViewModel @Inject constructor (
    private val connectivityRepository: ConnectivityRepository,
    private val weatherRepository : WeatherRepository
) : ViewModel() {
    var uiState : WeatherHomeUiState by mutableStateOf(WeatherHomeUiState.Loading)

    private var latitude = 0.0
    private var longtitude = 0.0

    val connectivityState : StateFlow<ConnectivityState> = connectivityRepository.connectivityState

    private val exceptionHandler = CoroutineExceptionHandler{
        _,_ -> uiState = WeatherHomeUiState.Error
    }

    fun setLocation(lat : Double, lon : Double){
        latitude = lat
        longtitude = lon
    }

    fun getWeatherData(){
        //exceptionHandler trong viewModelScope.launch(exceptionHandler) dùng để bắt các exception xảy ra bên ngoài khối try–catch, tức là những exception mà try–catch của bạn không bắt được.
        // exception handler sẽ xử lý tất cả những lỗi xảy ra ở trong coroutine con
        viewModelScope.launch(exceptionHandler) {
            // trong kotlin khối try-catch có thể trả về biến/value cuối dòng
            uiState = try {
                val currentWeather = async { getCurrentData() }.await()
                val forecastWeather = async { getForecastData() }.await()
                WeatherHomeUiState.Success(Weather(currentWeather,forecastWeather))
            }catch (e: Exception){
                WeatherHomeUiState.Error
            }
        }

    }

    private suspend fun getCurrentData() : CurrentWeather {
        val endUrl = "weather?lat=$latitude&lon=$longtitude&units=metric&appid=$WEATHER_API_KEY"
        return weatherRepository.getCurrentWeather(endUrl)
    }

    private suspend fun getForecastData() : ForecastWeather {
        val endUrl = "forecast?lat=$latitude&lon=$longtitude&units=metric&appid=$WEATHER_API_KEY"
        return weatherRepository.getForecastWeather(endUrl)
    }

//    companion object {
////        Trong Android, ViewModelProvider.Factory là “nhà máy tạo ViewModel”.
////
////        ➡️ Bình thường, ViewModel chỉ có constructor rỗng → Android có thể tự tạo.
////        ➡️ Nhưng nếu ViewModel có tham số trong constructor (ví dụ: repository, manager, use case…), Android không biết tự tạo.
////
////        👉 Lúc này ta phải tự cung cấp Factory để nói cho Android cách tạo ViewModel.
//        val Factory : ViewModelProvider.Factory = viewModelFactory {
//            //initializer {} là hàm tạo ViewModel tùy chỉnh. Bên trong khối này, bạn return ViewModel. Android gọi nó khi cần tạo ViewModel.
////            CreationExtras = một cái “túi dữ liệu” mà Android dùng để truyền thêm thông tin vào khi tạo ViewModel.
////
////            Nó giống như:
////
////            “Khi ViewModel được tạo, nếu bạn cần truyền thêm thứ gì đó
////            (application, SavedStateHandle, nav arguments…),
////            thì nó sẽ nằm trong CreationExtras.”
//            initializer {
//                // application = subclass of context
//                val application = (this[APPLICATION_KEY] as Application)
//                //  connectivityManager cần context để lấy.
//                val connectivityManager = application.getSystemService(ConnectivityManager::class.java)
//                // return
//                WeatherHomeViewModel(
//                    connectivityRepository = DefaultConnectivityRepository(connectivityManager)
//                )
//            }
//        }
    }
