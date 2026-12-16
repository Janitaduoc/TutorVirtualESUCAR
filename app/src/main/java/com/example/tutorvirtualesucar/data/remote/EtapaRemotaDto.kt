package com.example.tutorvirtualesucar.data.remote

data class EtapaRemotaDto(
    val id: Long = 0,
    val titulo: String = "",
    val descripcion: String = "",
    val formatoRequerido: String = "",
    val fechaLimite: String = ""
)