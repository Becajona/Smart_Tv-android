package com.example.xoch.model



data class WeatherResponse(
    val name: String,
    val main: Main,
    val weather: List<WeatherDescription>,
    val wind: Wind,
    val clouds: Clouds
)

data class Main(
    val temp: Float,
    val feels_like: Float,
    val humidity: Int
)

data class WeatherDescription(
    val description: String
)

data class Wind(
    val speed: Float
)

data class Clouds(
    val all: Int
)
