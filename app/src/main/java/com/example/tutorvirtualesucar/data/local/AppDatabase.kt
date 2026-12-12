package com.example.tutorvirtualesucar.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [EtapaEntity::class, PautaEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun etapaDao(): EtapaDao
}