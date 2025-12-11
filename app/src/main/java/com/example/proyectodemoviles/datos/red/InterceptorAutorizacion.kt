package com.example.proyectodemoviles.datos.red

import com.example.proyectodemoviles.datos.almacenamiento.GestorToken
import okhttp3.Interceptor
import okhttp3.Response

class InterceptorAutorizacion(
    private val gestorToken: GestorToken
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val token = gestorToken.obtenerToken()

        val requestBuilder = chain.request().newBuilder()

        if (!token.isNullOrBlank()) {
            requestBuilder.addHeader(
                "Authorization",
                "Bearer $token"
            )
        }

        return chain.proceed(requestBuilder.build())
    }
}
