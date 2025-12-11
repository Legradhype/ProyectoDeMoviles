package com.example.proyectodemoviles.datos.modelos

data class Paseo(
    val id: Int,
    val pet: Mascota,
    val walker_id: Int?,
    val scheduled_at: String,
    val duration_minutes: Int,
    val user_address_id: Int?,
    val notes: String?, // <- ESTE CAMPO FALTABA
    val status: String
)
