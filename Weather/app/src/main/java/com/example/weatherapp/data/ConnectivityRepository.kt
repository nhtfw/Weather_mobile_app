package com.example.weatherapp.data

import android.net.ConnectivityManager
import android.net.Network
import com.example.weatherapp.screens.ConnectivityState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

interface ConnectivityRepository {
    val connectivityState : StateFlow<ConnectivityState>
}

class DefaultConnectivityRepository
@Inject constructor(private val connectivityManager: ConnectivityManager) : ConnectivityRepository {
    // mutable state flow - value sẵn là mất kết nối
    //Đây là nơi ghi dữ liệu.
    private val _connectivityState = MutableStateFlow<ConnectivityState>(ConnectivityState.Unvailable)

    //UI chỉ đọc, không sửa được.
    override val connectivityState: StateFlow<ConnectivityState> = _connectivityState.asStateFlow()

    // observer
    private val callback = object : ConnectivityManager.NetworkCallback(){
        override fun onAvailable(network: Network) {
            super.onAvailable(network)
            _connectivityState.value = ConnectivityState.Available
        }

        override fun onLost(network: Network) {
            super.onLost(network)
            _connectivityState.value = ConnectivityState.Unvailable
        }
    }

    // hàm khi class được khởi tạo -> đăng ký hàm call back custom vào connectivityManager
    init {
        connectivityManager.registerDefaultNetworkCallback(callback)
    }
}