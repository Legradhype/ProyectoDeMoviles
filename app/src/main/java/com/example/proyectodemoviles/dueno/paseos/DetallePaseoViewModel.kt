package com.example.proyectodemoviles.dueno.paseos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.repositorios.PaseoRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import com.example.proyectodemoviles.dueno.paseos.EstadoDetallePaseo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetallePaseoViewModel(
    private val repo: PaseoRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoDetallePaseo>(EstadoDetallePaseo.Cargando)
    val estado: StateFlow<EstadoDetallePaseo> = _estado

    fun cargarDetalle(id: Int) {
        viewModelScope.launch {
            _estado.value = EstadoDetallePaseo.Cargando

            when (val r = repo.obtenerPaseoPorId(id)) {
                is Resultado.Exito ->
                    _estado.value = EstadoDetallePaseo.Exito(r.data)

                is Resultado.Error ->
                    _estado.value = EstadoDetallePaseo.Error(r.mensaje)
            }
        }
    }
}
