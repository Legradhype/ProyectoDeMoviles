package com.example.proyectodemoviles.datos.repositorios

import android.content.Context
import com.example.proyectodemoviles.datos.modelos.CrearPaseoRequest
import com.example.proyectodemoviles.datos.modelos.Paseador
import com.example.proyectodemoviles.datos.modelos.UbicacionRequest
import com.example.proyectodemoviles.datos.red.ClienteApi
import com.example.proyectodemoviles.utilidades.Resultado

class PaseadorRepositorio(context: Context) {

    private val api = ClienteApi.crear(context)

    suspend fun obtenerCercanos(lat: String, lon: String): Resultado<List<Paseador>> {
        return try {
            val req = UbicacionRequest(latitude = lat, longitude = lon)
            val respuesta = api.obtenerPaseadoresCercanos(req)

            Resultado.Exito(respuesta) // respuesta es una lista directa (List<Paseador>)
        } catch (e: Exception) {
            Resultado.Error("Error obteniendo paseadores cercanos: ${e.message}")
        }
    }

    suspend fun obtenerPorId(id: Int): Resultado<Paseador> {
        return try {
            val respuesta = api.obtenerPaseadorPorId(id)
            Resultado.Exito(respuesta)
        } catch (e: Exception) {
            Resultado.Error("Error obteniendo paseador: ${e.message}")
        }
    }


    suspend fun crearPaseo(body: CrearPaseoRequest): Resultado<Unit> {
        return try {
            api.crearPaseo(body)
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error("Error al crear el paseo: ${e.message}")
        }
    }
}
