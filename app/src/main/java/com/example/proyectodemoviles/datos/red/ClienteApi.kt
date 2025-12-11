package com.example.proyectodemoviles.datos.red

import android.content.Context
import com.example.proyectodemoviles.datos.almacenamiento.GestorToken
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.converter.gson.GsonConverterFactory

object ClienteApi {

    private const val BASE_URL = "https://apimascotas.jmacboy.com/api/"
    private var instancia: ServicioApi? = null

    fun crear(context: Context): ServicioApi {

        if (instancia != null) return instancia!!

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val auth = InterceptorAutorizacion(GestorToken(context))

        val cliente = OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor(auth)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create()) // IMPORTANTE: PRIMERO
            .addConverterFactory(GsonConverterFactory.create())
            .client(cliente)
            .build()

        instancia = retrofit.create(ServicioApi::class.java)
        return instancia!!
    }
}
