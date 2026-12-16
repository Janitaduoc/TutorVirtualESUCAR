package com.example.tutorvirtualesucar.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EtapaDao {

    @Query("SELECT * FROM etapas ORDER BY id")
    fun obtenerEtapas(): Flow<List<EtapaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarEtapas(etapas: List<EtapaEntity>)

    @Query("SELECT COUNT(*) FROM etapas")
    suspend fun contarEtapas(): Int
}