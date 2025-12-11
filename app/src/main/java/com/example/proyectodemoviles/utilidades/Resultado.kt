package com.example.proyectodemoviles.utilidades

sealed class Resultado<out T> {

    data class Exito<out T>(val data: T) : Resultado<T>()
    data class Error(val mensaje: String) : Resultado<Nothing>()
}
