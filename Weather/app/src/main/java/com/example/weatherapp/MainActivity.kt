package com.example.weatherapp

import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.screens.ConnectivityState
import com.example.weatherapp.screens.WeatherHomeScreen
import com.example.weatherapp.screens.WeatherHomeUiState
import com.example.weatherapp.screens.WeatherHomeViewModel
import com.example.weatherapp.ui.theme.WeatherAppTheme
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val client : FusedLocationProviderClient = LocationServices
            .getFusedLocationProviderClient(this)

        enableEdgeToEdge()
        setContent {
            WeatherApp(client)
        }
    }
}

@Composable
fun WeatherApp(client : FusedLocationProviderClient ,modifier: Modifier = Modifier) {
    val weatherHomeViewModel : WeatherHomeViewModel = viewModel()

    // lấy context của main activity trong hàm compose
    val context = LocalContext.current

    var permissionGranted by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {granted ->
        // gán kết quả
        permissionGranted = granted
    }

    LaunchedEffect(Unit) {
        val isPermissionGranted = ContextCompat.checkSelfPermission(
            context,android.Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if(isPermissionGranted){
            permissionGranted = true
        }else{
            // gọi dialog xin cấp phép quyền
            launcher.launch(android.Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }

    LaunchedEffect(permissionGranted) {
        if(permissionGranted){
            client.lastLocation.addOnSuccessListener {
                weatherHomeViewModel.setLocation(lon = it.longitude , lat = it.latitude)
                Log.d("TEST", "lon = ${it.longitude} , lat = ${it.latitude}")

                weatherHomeViewModel.getWeatherData()
            }
        }
    }

    // creating observer
    val connectivityState by weatherHomeViewModel.connectivityState.collectAsState()

    WeatherAppTheme {
        WeatherHomeScreen(
            isConnected = connectivityState == ConnectivityState.Available,
            uiState = weatherHomeViewModel.uiState,
            onRefresh = {
                weatherHomeViewModel.uiState = WeatherHomeUiState.Loading
                weatherHomeViewModel.getWeatherData()
            }
        )
    }
}


