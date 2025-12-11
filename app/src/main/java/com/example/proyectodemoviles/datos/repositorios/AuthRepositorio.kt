package com.example.proyectodemoviles.datos.repositorios

import android.content.Context
import com.example.proyectodemoviles.datos.almacenamiento.GestorToken
import com.example.proyectodemoviles.datos.modelos.*
import com.example.proyectodemoviles.datos.red.ClienteApi
import com.example.proyectodemoviles.utilidades.Resultado

class AuthRepositorio(private val context: Context) {

    private val api = ClienteApi.crear(context)
    private val gestorToken = GestorToken(context)

    // ------------------------
    // LOGIN DUEÑO
    // ------------------------
    suspend fun loginDueno(email: String, password: String): Resultado<LoginResponse> {
        return try {
            val body = LoginRequest(email, password)
            val respuesta = api.loginDueno(body)

            val token = respuesta.access_token

            if (token.isNullOrEmpty()) {
                return Resultado.Error("El servidor no devolvió token (dueño)")
            }

            gestorToken.guardarToken(token)
            Resultado.Exito(respuesta)

        } catch (e: Exception) {
            Resultado.Error(e.localizedMessage ?: "Error al iniciar sesión")
        }
    }

    // ------------------------
    // LOGIN PASEADOR
    // ------------------------
    suspend fun loginPaseador(email: String, password: String): Resultado<LoginResponse> {
        return try {
            val body = LoginRequest(email, password)
            val respuesta = api.loginPaseador(body)

            val token = respuesta.access_token
                ?: respuesta.token
                ?: respuesta.accessToken
                ?: ""

            if (token.isEmpty()) {
                return Resultado.Error("El servidor no devolvió token (paseador)")
            }

            gestorToken.guardarToken(token)
            Resultado.Exito(respuesta)

        } catch (e: Exception) {
            Resultado.Error(e.localizedMessage ?: "Error al iniciar sesión (paseador)")
        }
    }

    // ------------------------
    // REGISTRO DE DUEÑO
    // ------------------------
    suspend fun registroDueno(nombre: String, email: String, password: String): Resultado<Unit> {
        return try {
            val body = RegistroRequest(nombre, email, password)
            val response = api.registroDueno(body)

            if (response.isSuccessful) {
                Resultado.Exito(Unit)
            } else {
                Resultado.Error("Error al registrar: ${response.code()}")
            }

        } catch (e: Exception) {
            Resultado.Error(e.localizedMessage ?: "Error inesperado durante el registro")
        }
    }

    // ------------------------
    // OBTENER USUARIO
    // ------------------------
    suspend fun obtenerUsuario(): Resultado<Usuario> {
        return try {
            Resultado.Exito(api.obtenerUsuarioActual())
        } catch (e: Exception) {
            Resultado.Error("No se pudo obtener el usuario actual")
        }
    }

    // ------------------------
    // CERRAR SESIÓN
    // ------------------------
    suspend fun cerrarSesion() {
        gestorToken.borrarToken()
    }
}
