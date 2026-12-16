package com.example.tutorvirtualesucar.data.repository

import com.example.tutorvirtualesucar.data.local.EtapaDao
import com.example.tutorvirtualesucar.data.local.EtapaEntity
import com.example.tutorvirtualesucar.model.Etapa
import kotlinx.coroutines.flow.Flow

class EtapaRepository(private val etapaDao: EtapaDao) {

    fun obtenerEtapas(): Flow<List<EtapaEntity>> = etapaDao.obtenerEtapas()

    suspend fun cargarEtapasIniciales(etapas: List<Etapa>) {
        if (etapaDao.contarEtapas() == 0) {
            etapaDao.insertarEtapas(etapas.map { it.aEntity() })
        }
    }
}

private fun Etapa.aEntity(): EtapaEntity = EtapaEntity(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    formatoRequerido = formatoRequerido,
    fechaLimite = fechaLimite
)