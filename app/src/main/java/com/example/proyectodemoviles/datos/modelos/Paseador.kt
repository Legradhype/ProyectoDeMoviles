package com.example.proyectodemoviles.datos.modelos

data class Paseador(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val photoUrl: String?,
    val extras: PaseadorExtras
)

data class PaseadorExtras(
    val price_hour: String,
    val rating_summary: Double?
)
