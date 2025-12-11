package com.example.proyectodemoviles.dueno.paseos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.modelos.FotoPaseo
import com.example.proyectodemoviles.datos.repositorios.PaseoRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoFotosPaseo {
    object Cargando : EstadoFotosPaseo()
    data class Exito(val fotos: List<FotoPaseo>) : EstadoFotosPaseo()
    data class Error(val mensaje: String) : EstadoFotosPaseo()
}

class FotosPaseoViewModel(
    private val repo: PaseoRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoFotosPaseo>(EstadoFotosPaseo.Cargando)
    val estado: StateFlow<EstadoFotosPaseo> = _estado

    fun cargarFotos(id: Int) {
        _estado.value = EstadoFotosPaseo.Cargando

        viewModelScope.launch {
            when (val resultado = repo.obtenerFotosPaseo(id)) {

                is Resultado.Exito -> {
                    val fotos = resultado.data as List<FotoPaseo>
                    _estado.value = EstadoFotosPaseo.Exito(fotos)
                }

                is Resultado.Error -> {
                    _estado.value = EstadoFotosPaseo.Error(resultado.mensaje)
                }
            }
        }
    }
}