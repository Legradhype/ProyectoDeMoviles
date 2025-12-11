package com.example.proyectodemoviles.datos.modelos


data class Usuario(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val photoUrl: String?
)
