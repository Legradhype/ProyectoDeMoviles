package com.example.proyectodemoviles.datos.modelos

data class Direccion(
    val id: Int,
    val latitude: String,
    val longitude: String,
    val label: String? = null
)
