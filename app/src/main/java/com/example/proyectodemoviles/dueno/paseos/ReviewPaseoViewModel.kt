package com.example.proyectodemoviles.dueno.paseos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.proyectodemoviles.datos.modelos.ReviewCreateRequest
import com.example.proyectodemoviles.datos.repositorios.PaseoRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoReview {
    object Idle : EstadoReview()
    object Enviando : EstadoReview()
    object Exito : EstadoReview()
    data class Error(val mensaje: String) : EstadoReview()
}

class ReviewPaseoViewModel(
    private val repo: PaseoRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoReview>(EstadoReview.Idle)
    val estado: StateFlow<EstadoReview> = _estado

    fun enviarReview(id: Int, rating: Int, comentario: String) {

        _estado.value = EstadoReview.Enviando

        viewModelScope.launch {

            val body = ReviewCreateRequest(
                rating = rating,
                comment = comentario
            )

            when (val resultado = repo.dejarReview(id, body)) {

                is Resultado.Exito -> _estado.value = EstadoReview.Exito

                is Resultado.Error -> _estado.value =
                    EstadoReview.Error(resultado.mensaje)
            }
        }
    }
}
