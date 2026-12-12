package com.example.tutorvirtualesucar.data.remote

data class NombreDto(val common: String)

data class PaisDto(
    val name: NombreDto,
    val capital: List<String>? = null,
    val region: String,
    val flag: String? = null
)