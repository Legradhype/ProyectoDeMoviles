package com.example.proyectodemoviles.presentacion.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.modelos.Usuario
import com.example.proyectodemoviles.datos.repositorios.AuthRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InicioSesionViewModel(
    private val repo: AuthRepositorio
) : ViewModel() {

    // Estado expuesto a la UI
    private val _estado = MutableStateFlow<EstadoLogin>(EstadoLogin.Nada)
    val estado: StateFlow<EstadoLogin> = _estado

    // Clase sellada para representar el estado de la pantalla
    sealed class EstadoLogin {
        object Nada : EstadoLogin()
        object Cargando : EstadoLogin()
        data class Exito(val usuario: Usuario) : EstadoLogin()
        data class Error(val mensaje: String) : EstadoLogin()
    }

    fun loginDueno(email: String, password: String) {
        viewModelScope.launch {
            _estado.value = EstadoLogin.Cargando

            when (val resultadoLogin = repo.loginDueno(email, password)) {

                is Resultado.Exito -> {
                    when (val resultadoUsuario = repo.obtenerUsuario()) {
                        is Resultado.Exito ->
                            _estado.value = EstadoLogin.Exito(resultadoUsuario.data)

                        is Resultado.Error ->
                            _estado.value = EstadoLogin.Error(resultadoUsuario.mensaje)
                    }
                }

                is Resultado.Error ->
                    _estado.value = EstadoLogin.Error(resultadoLogin.mensaje)
            }
        }
    }

    fun loginPaseador(email: String, password: String) {
        viewModelScope.launch {
            _estado.value = EstadoLogin.Cargando

            when (val resultadoLogin = repo.loginPaseador(email, password)) {

                is Resultado.Exito -> {
                    when (val resultadoUsuario = repo.obtenerUsuario()) {
                        is Resultado.Exito ->
                            _estado.value = EstadoLogin.Exito(resultadoUsuario.data)

                        is Resultado.Error ->
                            _estado.value = EstadoLogin.Error(resultadoUsuario.mensaje)
                    }
                }

                is Resultado.Error ->
                    _estado.value = EstadoLogin.Error(resultadoLogin.mensaje)
            }
        }
    }
}
