package com.example.proyectodemoviles.datos.modelos

data class RegistroPaseadorRequest(
    val name: String,
    val email: String,
    val password: String,
    val price_hour: String
)
