package com.example.proyectodemoviles.dueno.mascotas

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.modelos.Mascota
import com.example.proyectodemoviles.datos.repositorios.MascotaRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoMascotas {
    object Cargando : EstadoMascotas()
    data class Exito(val lista: List<Mascota>) : EstadoMascotas()
    data class Error(val mensaje: String) : EstadoMascotas()
}

sealed class ResultadoAccionMascota {
    object Ninguno : ResultadoAccionMascota()
    object Exito : ResultadoAccionMascota()
    data class Error(val mensaje: String) : ResultadoAccionMascota()
}

class MascotasViewModel(
    private val repo: MascotaRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoMascotas>(EstadoMascotas.Cargando)
    val estado: StateFlow<EstadoMascotas> = _estado

    private val _accion = MutableStateFlow<ResultadoAccionMascota>(ResultadoAccionMascota.Ninguno)
    val accion: StateFlow<ResultadoAccionMascota> = _accion

    init {
        cargarMascotas()
    }

    fun cargarMascotas() {
        viewModelScope.launch {
            when (val resp = repo.obtenerMascotas()) {
                is Resultado.Exito ->
                    _estado.value = EstadoMascotas.Exito(resp.data)

                is Resultado.Error ->
                    _estado.value = EstadoMascotas.Error(resp.mensaje)
            }
        }
    }

    fun eliminarMascota(id: Int) {
        viewModelScope.launch {
            when (repo.eliminarMascota(id)) {
                is Resultado.Exito -> {
                    cargarMascotas()
                    _accion.value = ResultadoAccionMascota.Exito
                }
                is Resultado.Error ->
                    _accion.value = ResultadoAccionMascota.Error("No se pudo eliminar la mascota")
            }
        }
    }

    fun agregarMascota(nombre: String, tipo: String, notas: String?) {
        viewModelScope.launch {
            val limpio = tipo.trim()   // Elimina espacios al inicio/fin

            when (repo.agregarMascota(nombre, limpio, notas.orEmpty())) {
                is Resultado.Exito -> {
                    cargarMascotas()
                    _accion.value = ResultadoAccionMascota.Exito
                }
                is Resultado.Error -> {
                    _accion.value = ResultadoAccionMascota.Error("Error al agregar mascota")
                }
            }
        }
    }


    fun editarMascota(id: Int, nombre: String, species: String, notes: String?) {
        viewModelScope.launch {
            when (repo.editarMascota(id, nombre, species, notes.orEmpty())) {
                is Resultado.Exito -> {
                    cargarMascotas()
                    _accion.value = ResultadoAccionMascota.Exito
                }
                is Resultado.Error ->
                    _accion.value = ResultadoAccionMascota.Error("Error al editar mascota")
            }
        }
    }

    fun subirFoto(id: Int, uri: Uri, context: Context) {
        viewModelScope.launch {
            when (repo.subirFotoMascota(id, uri, context)) {
                is Resultado.Exito -> {
                    cargarMascotas()
                    _accion.value = ResultadoAccionMascota.Exito
                }
                is Resultado.Error ->
                    _accion.value = ResultadoAccionMascota.Error("Error al subir la foto")
            }
        }
    }

    fun limpiarAccion() {
        _accion.value = ResultadoAccionMascota.Ninguno
    }
}
