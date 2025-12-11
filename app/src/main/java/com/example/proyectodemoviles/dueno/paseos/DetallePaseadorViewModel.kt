package com.example.proyectodemoviles.dueno.paseos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.modelos.CrearPaseoRequest
import com.example.proyectodemoviles.datos.modelos.Paseador
import com.example.proyectodemoviles.utilidades.Resultado

import com.example.proyectodemoviles.datos.repositorios.PaseadorRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoDetallePaseador {
    object Cargando : EstadoDetallePaseador()
    data class Exito(val paseador: Paseador) : EstadoDetallePaseador()
    data class Error(val mensaje: String) : EstadoDetallePaseador()
}

sealed class EstadoCrearPaseo {
    object Idle : EstadoCrearPaseo()
    object Cargando : EstadoCrearPaseo()
    object Exito : EstadoCrearPaseo()
    data class Error(val mensaje: String) : EstadoCrearPaseo()
}

class DetallePaseadorViewModel(
    private val repo: PaseadorRepositorio
) : ViewModel() {

    private val _detalle = MutableStateFlow<EstadoDetallePaseador>(EstadoDetallePaseador.Cargando)
    val detalle: StateFlow<EstadoDetallePaseador> = _detalle

    private val _crearPaseo = MutableStateFlow<EstadoCrearPaseo>(EstadoCrearPaseo.Idle)
    val crearPaseo: StateFlow<EstadoCrearPaseo> = _crearPaseo

    fun cargar(id: Int) {
        viewModelScope.launch {
            when (val res = repo.obtenerPorId(id)) {
                is Resultado.Exito -> _detalle.value = EstadoDetallePaseador.Exito(res.data)
                is Resultado.Error -> _detalle.value = EstadoDetallePaseador.Error(res.mensaje)
            }
        }
    }

    fun crearPaseo(body: CrearPaseoRequest) {
        viewModelScope.launch {
            _crearPaseo.value = EstadoCrearPaseo.Cargando

            when (val res = repo.crearPaseo(body)) {

                is Resultado.Exito -> _crearPaseo.value = EstadoCrearPaseo.Exito

                is Resultado.Error -> _crearPaseo.value =
                    EstadoCrearPaseo.Error(res.mensaje)
            }
        }
    }
}
