package com.example.proyectodemoviles.datos.modelos

data class Review(
    val id: Int,
    val rating: Int,
    val comment: String,
    val walk_id: Int,
    val created_at: String
)
