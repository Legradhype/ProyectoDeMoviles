package com.example.proyectodemoviles.datos.repositorios

import android.content.Context
import com.example.proyectodemoviles.datos.modelos.CrearPaseoRequest
import com.example.proyectodemoviles.datos.modelos.ReviewCreateRequest
import com.example.proyectodemoviles.datos.modelos.Paseo
import com.example.proyectodemoviles.datos.modelos.FotoPaseo
import com.example.proyectodemoviles.datos.red.ClienteApi
import com.example.proyectodemoviles.utilidades.Resultado

class PaseoRepositorio(private val context: Context) {

    private val api = ClienteApi.crear(context)

    suspend fun obtenerPaseos(): Resultado<List<Paseo>> {
        return try {
            val respuesta = api.obtenerPaseos()
            Resultado.Exito(respuesta)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "Error desconocido al obtener paseos")
        }
    }

    suspend fun obtenerPaseoPorId(id: Int): Resultado<Paseo> {
        return try {
            val respuesta = api.obtenerPaseoPorId(id)
            Resultado.Exito(respuesta)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "No se pudo cargar el paseo")
        }
    }

    suspend fun obtenerFotosPaseo(id: Int): Resultado<List<FotoPaseo>> {
        return try {
            val respuesta = api.obtenerFotosPaseo(id)
            Resultado.Exito(respuesta)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "Error al obtener fotos del paseo")
        }
    }

    suspend fun crearPaseo(body: CrearPaseoRequest): Resultado<Unit> {
        return try {
            api.crearPaseo(body)
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "No se pudo crear el paseo")
        }
    }

    suspend fun dejarReview(id: Int, body: ReviewCreateRequest): Resultado<Unit> {
        return try {
            api.dejarReviewPaseo(id, body)
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error(e.message ?: "No se pudo enviar el review")
        }
    }
}
