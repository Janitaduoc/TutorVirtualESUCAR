package com.example.tutorvirtualesucar.data.repository

import com.example.tutorvirtualesucar.data.local.EtapaDao
import com.example.tutorvirtualesucar.data.local.EtapaEntity
import com.example.tutorvirtualesucar.model.Etapa
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class EtapaRepositoryTest {

    @Test
    fun cargarEtapasIniciales_insertaCuandoLaTablaEstaVacia() = runTest {
        val dao = mockk<EtapaDao>()
        coEvery { dao.contarEtapas() } returns 0
        coEvery { dao.insertarEtapas(any()) } just Runs

        val repositorio = EtapaRepository(dao)
        val etapas = listOf(
            Etapa(id = 1, titulo = "T", descripcion = "D", formatoRequerido = "F", fechaLimite = "L")
        )

        repositorio.cargarEtapasIniciales(etapas)

        coVerify(exactly = 1) {
            dao.insertarEtapas(listOf(EtapaEntity(1, "T", "D", "F", "L")))
        }
    }

    @Test
    fun cargarEtapasIniciales_noInsertaCuandoYaHayDatos() = runTest {
        val dao = mockk<EtapaDao>()
        coEvery { dao.contarEtapas() } returns 5

        val repositorio = EtapaRepository(dao)
        repositorio.cargarEtapasIniciales(emptyList())

        coVerify(exactly = 0) { dao.insertarEtapas(any()) }
    }
}