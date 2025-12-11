package com.example.proyectodemoviles.datos.red

import com.example.proyectodemoviles.datos.modelos.*
import com.example.proyectodemoviles.datos.modelos.LoginRequest
import okhttp3.MultipartBody
import retrofit2.http.*
import retrofit2.Response

interface ServicioApi {

    @POST("auth/clientregister")
    suspend fun registroDueno(
        @Body body: RegistroRequest
    ): Response<String>

    @POST("auth/clientlogin")
    suspend fun loginDueno(
        @Body body: LoginRequest
    ): LoginResponse



    // LOGIN PASEADOR
    @POST("auth/walkerlogin")
    suspend fun loginPaseador(
        @Body body: LoginRequest
    ): LoginResponse

    // REGISTRO PASEADOR
    @POST("auth/walkerregister")
    suspend fun registroPaseador(
        @Body body: RegistroPaseadorRequest
    ): RegistroResponse


    @GET("me")
    suspend fun obtenerUsuarioActual(): Usuario


    @GET("pets")
    suspend fun obtenerMascotas(): List<Mascota>

    @POST("pets")
    suspend fun agregarMascota(
        @Body body: MascotaCreateRequest
    ): okhttp3.ResponseBody


    @PUT("pets/{id}")
    suspend fun editarMascota(
        @Path("id") id: Int,
        @Body body: MascotaCreateRequest
    ): okhttp3.ResponseBody


    @DELETE("pets/{id}")
    suspend fun eliminarMascota(
        @Path("id") id: Int
    ): Response<Unit>



    @Multipart
    @POST("pets/{id}/photo")
    suspend fun subirFotoMascota(
        @Path("id") id: Int,
        @Part photo: MultipartBody.Part
    ): Mascota

    @GET("walks")
    suspend fun obtenerPaseos(): List<Paseo>

    @GET("walks/{id}")
    suspend fun obtenerPaseoPorId(@Path("id") id: Int): Paseo

    @GET("walks/{id}/photos")
    suspend fun obtenerFotosPaseo(@Path("id") id: Int): List<FotoPaseo>


    @POST("walks/{id}/review")
    suspend fun dejarReviewPaseo(
        @Path("id") id: Int,
        @Body body: ReviewCreateRequest
    ): Review


    @POST("walkers/nearby")
    suspend fun obtenerPaseadoresCercanos(
        @Body body: UbicacionRequest
    ): List<Paseador>

    @GET("walkers/{id}")
    suspend fun obtenerPaseadorPorId(@Path("id") id: Int): Paseador


    @POST("walks")
    suspend fun crearPaseo(@Body body: CrearPaseoRequest): Paseo


    @POST("walkers/availability")
    suspend fun cambiarDisponibilidadPaseador(
        @Body body: DisponibilidadRequest
    )

    @POST("walkers/location")
    suspend fun enviarUbicacionPaseador(
        @Body body: UbicacionRequest
    )


    @GET("walks/pending")
    suspend fun obtenerPaseosPendientesPaseador(): List<Paseo>

    @GET("walks/accepted")
    suspend fun obtenerPaseosAceptadosPaseador(): List<Paseo>


    @POST("walks/{id}/accept")
    suspend fun aceptarPaseo(@Path("id") id: Int)

    @POST("walks/{id}/reject")
    suspend fun rechazarPaseo(@Path("id") id: Int)

    @POST("walks/{id}/start")
    suspend fun iniciarPaseo(@Path("id") id: Int)

    @POST("walks/{id}/end")
    suspend fun finalizarPaseo(@Path("id") id: Int)


    @Multipart
    @POST("walks/{id}/photo")
    suspend fun subirFotoPaseo(
        @Path("id") id: Int,
        @Part photo: MultipartBody.Part
    ): FotoPaseo
}
