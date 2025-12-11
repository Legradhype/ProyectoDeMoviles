package com.example.proyectodemoviles.dueno.paseos



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.modelos.Paseador
import com.example.proyectodemoviles.utilidades.Resultado
import com.example.proyectodemoviles.datos.repositorios.PaseadorRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoPaseadores {
    object Cargando : EstadoPaseadores()
    data class Exito(val lista: List<Paseador>) : EstadoPaseadores()
    data class Error(val mensaje: String) : EstadoPaseadores()
}

class PaseadoresViewModel(
    private val repo: PaseadorRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoPaseadores>(EstadoPaseadores.Cargando)
    val estado: StateFlow<EstadoPaseadores> = _estado

    fun cargarCercanos(lat: String, lon: String) {
        viewModelScope.launch {
            when (val res = repo.obtenerCercanos(lat, lon)) {
                is Resultado.Exito -> _estado.value = EstadoPaseadores.Exito(res.data)
                is Resultado.Error -> _estado.value = EstadoPaseadores.Error(res.mensaje)
            }
        }
    }
}
