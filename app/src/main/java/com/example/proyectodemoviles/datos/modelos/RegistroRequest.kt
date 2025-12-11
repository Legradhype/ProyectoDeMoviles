package com.example.proyectodemoviles.datos.modelos

data class RegistroRequest(
    val name: String,
    val email: String,
    val password: String,
    val price_hour: String? = null   // null para dueño, obligatorio para paseador
)
