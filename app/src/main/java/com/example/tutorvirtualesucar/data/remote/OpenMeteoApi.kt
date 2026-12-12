package com.example.tutorvirtualesucar.data.remote

import retrofit2.http.GET

interface OpenMeteoApi {

    @GET("v1/forecast?latitude=-33.4489&longitude=-70.6693&current_weather=true")
    suspend fun obtenerClima(): ClimaDto
}