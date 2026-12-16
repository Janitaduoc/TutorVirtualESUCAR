package com.example.tutorvirtualesucar.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [EtapaEntity::class, PautaEntity::class, UsuarioEntity::class],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun etapaDao(): EtapaDao
    abstract fun usuarioDao(): UsuarioDao
}