package com.example.tutorvirtualesucar.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface EtapasApi {
    @GET("api/etapas")
    suspend fun listar(): List<EtapaRemotaDto>

    @POST("api/etapas")
    suspend fun crear(@Body etapa: EtapaRemotaDto): EtapaRemotaDto

    @PUT("api/etapas/{id}")
    suspend fun actualizar(@Path("id") id: Long, @Body etapa: EtapaRemotaDto): Response<EtapaRemotaDto>

    @DELETE("api/etapas/{id}")
    suspend fun borrar(@Path("id") id: Long): Response<Unit>
}