package com.example.tutorvirtualesucar.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object TutorBackendClient {
    private const val BASE_URL = "http://192.168.1.13:8080/"

    val api: EtapasApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(EtapasApi::class.java)
    }
}