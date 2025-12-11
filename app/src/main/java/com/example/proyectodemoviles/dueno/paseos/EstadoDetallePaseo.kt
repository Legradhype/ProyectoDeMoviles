package com.example.proyectodemoviles.dueno.paseos

import com.example.proyectodemoviles.datos.modelos.Paseo

sealed class EstadoDetallePaseo {
    object Cargando : EstadoDetallePaseo()
    data class Exito(val paseo: Paseo) : EstadoDetallePaseo()
    data class Error(val mensaje: String) : EstadoDetallePaseo()
}
