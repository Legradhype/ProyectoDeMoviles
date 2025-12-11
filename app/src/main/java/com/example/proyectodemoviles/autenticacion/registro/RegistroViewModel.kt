package com.example.proyectodemoviles.autenticacion.registro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.repositorios.AuthRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegistroViewModel(
    private val repo: AuthRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoRegistro>(EstadoRegistro.Idle)
    val estado: StateFlow<EstadoRegistro> = _estado

    fun registrar(nombre: String, email: String, pass: String) {

        if (nombre.isBlank() || email.isBlank() || pass.isBlank()) {
            _estado.value = EstadoRegistro.Error("Complete todos los campos")
            return
        }

        _estado.value = EstadoRegistro.Cargando

        viewModelScope.launch {
            when (val r = repo.registroDueno(nombre, email, pass)) {
                is Resultado.Exito -> _estado.value = EstadoRegistro.Exito
                is Resultado.Error -> _estado.value = EstadoRegistro.Error(r.mensaje)
            }
        }
    }
}
