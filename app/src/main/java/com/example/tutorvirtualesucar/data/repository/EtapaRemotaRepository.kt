package com.example.tutorvirtualesucar.data.repository

import com.example.tutorvirtualesucar.data.remote.EtapaRemotaDto
import com.example.tutorvirtualesucar.data.remote.EtapasApi
import com.example.tutorvirtualesucar.data.remote.TutorBackendClient

class EtapaRemotaRepository(
    private val api: EtapasApi = TutorBackendClient.api
) {
    suspend fun listar(): List<EtapaRemotaDto> = api.listar()

    suspend fun crear(etapa: EtapaRemotaDto): EtapaRemotaDto = api.crear(etapa)
}