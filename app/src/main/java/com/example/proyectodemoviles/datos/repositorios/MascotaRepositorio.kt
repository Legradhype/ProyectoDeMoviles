package com.example.proyectodemoviles.datos.repositorios

import android.content.Context
import android.net.Uri
import com.example.proyectodemoviles.datos.modelos.Mascota
import com.example.proyectodemoviles.datos.modelos.MascotaCreateRequest
import com.example.proyectodemoviles.datos.red.ClienteApi
import com.example.proyectodemoviles.utilidades.Resultado
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class MascotaRepositorio(private val context: Context) {

    private val api = ClienteApi.crear(context)

    suspend fun obtenerMascotas(): Resultado<List<Mascota>> {
        return try {
            Resultado.Exito(api.obtenerMascotas())
        } catch (e: Exception) {
            Resultado.Error("Error al obtener mascotas: ${e.message}")
        }
    }

    suspend fun agregarMascota(nombre: String, species: String, notas: String): Resultado<Unit> {
        return try {
            val body = MascotaCreateRequest(nombre, species, notas)
            api.agregarMascota(body) // devuelve HTML
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error("Error al agregar mascota: ${e.message}")
        }
    }

    suspend fun editarMascota(id: Int, nombre: String, species: String, notas: String): Resultado<Unit> {
        return try {
            val body = MascotaCreateRequest(nombre, species, notas)
            api.editarMascota(id, body)
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error("Error al editar mascota: ${e.message}")
        }
    }

    suspend fun eliminarMascota(id: Int): Resultado<Unit> {
        return try {
            api.eliminarMascota(id)
            Resultado.Exito(Unit)
        } catch (e: Exception) {
            Resultado.Error("Error al eliminar mascota: ${e.message}")
        }
    }

    suspend fun subirFotoMascota(id: Int, uri: Uri, context: Context): Resultado<Mascota> {
        return try {
            val bytes = context.contentResolver.openInputStream(uri)!!.readBytes()
            val fileBody = bytes.toRequestBody("image/*".toMediaType())

            val multipart = MultipartBody.Part.createFormData(
                "photo",
                "foto.jpg",
                fileBody
            )

            Resultado.Exito(api.subirFotoMascota(id, multipart))

        } catch (e: Exception) {
            Resultado.Error("Error al subir foto: ${e.message}")
        }
    }
}
