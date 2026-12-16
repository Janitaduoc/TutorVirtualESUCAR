package com.example.tutorvirtualesucar.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pautas",
    foreignKeys = [
        ForeignKey(
            entity = EtapaEntity::class,
            parentColumns = ["id"],
            childColumns = ["etapaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("etapaId")]
)
data class PautaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val etapaId: Int,
    val texto: String
)
