package com.example.tutorvirtualesucar.data.remote

import retrofit2.http.GET

interface RestCountriesApi {

    @GET("v3.1/region/americas?fields=name,capital,region,flag")
    suspend fun obtenerPaises(): List<PaisDto>
}