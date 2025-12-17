package com.example.weatherapp.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.weatherapp.R
import com.example.weatherapp.customuis.AppBackground
import com.example.weatherapp.data.CurrentWeather
import com.example.weatherapp.data.ForecastWeather
import com.example.weatherapp.utils.createDefaultImageLoader
import com.example.weatherapp.utils.degree
import com.example.weatherapp.utils.getFormattedDate
import com.example.weatherapp.utils.getIconUrl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherHomeScreen(
    modifier: Modifier = Modifier,
    isConnected : Boolean,
    uiState: WeatherHomeUiState,
    onRefresh: () -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize()
    ){
        AppBackground(photoId = R.drawable.wta2)
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Weather App", style = MaterialTheme.typography.titleLarge) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        actionIconContentColor = Color.White
                    )
                )
            },
            containerColor = Color.Transparent
        ) {
            Surface(
                color = Color.Transparent,
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .wrapContentSize()
            ) {
                if(!isConnected){
                    Text("No internet connection" , style = MaterialTheme.typography.titleMedium)
                }else{
                    when(uiState){
                        is WeatherHomeUiState.Loading -> Text("Loading...")
                        is WeatherHomeUiState.Error -> ErrorSection(
                            message = "Failed to fetch data",
                            onRefresh = onRefresh
                        )
                        is WeatherHomeUiState.Success -> WeatherSection(weather = uiState.weather)
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorSection(
    modifier: Modifier = Modifier,
    onRefresh : () -> Unit,
    message : String
    ) {
    Column {
        Text(message)
        Spacer(modifier.height(8.dp))
        IconButton(
            onClick = onRefresh,
            modifier = modifier.align(Alignment.CenterHorizontally)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White)
        }
    }
}

@Composable
fun WeatherSection(
    modifier: Modifier = Modifier,
    weather: Weather
) {
    Column(
        modifier = modifier.padding(8.dp)
    ) {
        CurrentWeatherSection(modifier = Modifier.weight(1f), weather.currentWeather)
        ForecastWeatherSection(forecastItems = weather.forecastWeather.list!!)
    }
}

@Composable
fun CurrentWeatherSection(
    modifier: Modifier = Modifier,
    currentWeather: CurrentWeather
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("${currentWeather.name}, ${currentWeather.sys?.country}" , style = MaterialTheme.typography.titleMedium)
        Text(getFormattedDate(currentWeather.dt!!) , style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(20.dp))
        Text("${currentWeather.main?.temp?.toInt()}$degree" , style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(20.dp))
        Text("feels like ${currentWeather.main?.feelsLike?.toInt()}$degree" , style = MaterialTheme.typography.titleMedium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Log.d("ICON", getIconUrl(currentWeather.weather?.get(0)!!.icon!!))
            AsyncImage(
                model = getIconUrl(currentWeather.weather!!.first()!!.icon!!),
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                imageLoader = createDefaultImageLoader(LocalContext.current)
            )
            Text(currentWeather.weather?.get(0)!!.description!! , style = MaterialTheme.typography.titleMedium )
        }
        Spacer(Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text("Humidity ${currentWeather.main?.humidity!!}%" , style = MaterialTheme.typography.titleMedium)
                Text("Pressure ${currentWeather.main?.pressure!!}hPa" , style = MaterialTheme.typography.titleMedium)
                Text("Visibility ${currentWeather.visibility!!}Km" , style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.width(10.dp))
            Surface(Modifier
                .width(2.dp)
                .height(100.dp)) {  }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Sunrise ${getFormattedDate(currentWeather.sys?.sunrise!!, "HH:mm")}" , style = MaterialTheme.typography.titleMedium)
                Text("Sunset ${getFormattedDate(currentWeather.sys?.sunset!!, "HH:mm")}" , style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun ForecastWeatherSection(
    modifier: Modifier = Modifier ,
    forecastItems : List<ForecastWeather.ForecastItem?>
) {
    // mỗi item sẽ cách nhau 6 dp
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(forecastItems.size){
            index ->
            ForecastWeatherItem(item = forecastItems[index]!!)
        }
    }
}

@Composable
fun ForecastWeatherItem(modifier: Modifier = Modifier , item : ForecastWeather.ForecastItem) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.5f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(getFormattedDate(item.dt!! , "EEE") , style = MaterialTheme.typography.titleMedium)
            Text(getFormattedDate(item.dt!! , "HH:mm") , style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            AsyncImage(
                model = getIconUrl(item.weather!!.first()!!.icon!!),
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .padding(top = 4.dp, bottom = 4.dp),
                imageLoader = createDefaultImageLoader(LocalContext.current)
            )
            Spacer(Modifier.height(10.dp))
            Text("${item.main?.temp?.toInt()}$degree" , style = MaterialTheme.typography.titleMedium)
        }
    }
}