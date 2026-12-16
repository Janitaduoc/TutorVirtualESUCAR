package com.example.tutorvirtualesucar.data.remote

data class ClimaActualDto(
    val temperature: Double,
    val windspeed: Double,
    val time: String
)

data class ClimaDto(
    val current_weather: ClimaActualDto
)

