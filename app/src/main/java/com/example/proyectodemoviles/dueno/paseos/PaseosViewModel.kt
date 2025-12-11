package com.example.proyectodemoviles.dueno.paseos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.repositorios.PaseoRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PaseosViewModel(private val repo: PaseoRepositorio) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoPaseos>(EstadoPaseos.Cargando)
    val estado: StateFlow<EstadoPaseos> = _estado

    init {
        cargarPaseos()
    }

    fun cargarPaseos() {
        viewModelScope.launch {
            _estado.value = EstadoPaseos.Cargando

            when (val respuesta = repo.obtenerPaseos()) {
                is Resultado.Exito -> {
                    _estado.value = EstadoPaseos.Exito(respuesta.data)
                }
                is Resultado.Error -> {
                    _estado.value = EstadoPaseos.Error(respuesta.mensaje)
                }
            }
        }
    }
}
