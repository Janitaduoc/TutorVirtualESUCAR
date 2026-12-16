package com.example.tutorbackend

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "etapas")
data class EtapaEntidad(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val titulo: String = "",
    val descripcion: String = "",
    val formatoRequerido: String = "",
    val fechaLimite: String = ""
)