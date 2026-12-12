package com.example.tutorvirtualesucar.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val openMeteoApi: OpenMeteoApi = retrofit.create(OpenMeteoApi::class.java)
}