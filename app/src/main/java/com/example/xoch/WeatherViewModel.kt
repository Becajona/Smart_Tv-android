package com.example.xoch


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.xoch.model.WeatherResponse
import com.example.xoch.network.WeatherService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WeatherViewModel : ViewModel() {

    private val weatherService: WeatherService

    private val _weather = MutableStateFlow<WeatherResponse?>(null)
    val weather: StateFlow<WeatherResponse?> get() = _weather

    init {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        weatherService = retrofit.create(WeatherService::class.java)
    }

    fun getWeather(city: String, apiKey: String) {
        viewModelScope.launch {
            try {
                val response = weatherService.getWeather(city, apiKey)
                println("API Response: $response")
                _weather.value = response
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
