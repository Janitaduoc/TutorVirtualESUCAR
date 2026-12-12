package com.example.tutorvirtualesucar.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://restcountries.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val restCountriesApi: RestCountriesApi =
        retrofit.create(RestCountriesApi::class.java)
}