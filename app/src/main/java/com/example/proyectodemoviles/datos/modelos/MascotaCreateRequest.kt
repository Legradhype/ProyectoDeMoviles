package com.example.proyectodemoviles.datos.modelos

data class MascotaCreateRequest(
    val name: String,
    val species: String,
    val notes: String?
)
