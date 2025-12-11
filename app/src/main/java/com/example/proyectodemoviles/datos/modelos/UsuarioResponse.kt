package com.example.proyectodemoviles.datos.modelos

data class UsuarioResponse(
    val id: Int,
    val name: String,
    val email: String,
    val photo: String?,
    val role: String
)

