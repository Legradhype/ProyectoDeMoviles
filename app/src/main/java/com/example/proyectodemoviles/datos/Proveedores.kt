package com.example.proyectodemoviles.datos

import android.content.Context
import com.example.proyectodemoviles.datos.repositorios.AuthRepositorio
import com.example.proyectodemoviles.datos.repositorios.MascotaRepositorio
import com.example.proyectodemoviles.datos.repositorios.PaseoRepositorio

import com.example.proyectodemoviles.datos.repositorios.PaseadorRepositorio

object Proveedores {

    fun provideAuthRepositorio(context: Context): AuthRepositorio {
        return AuthRepositorio(context)
    }

    fun provideMascotaRepositorio(context: Context): MascotaRepositorio {
        return MascotaRepositorio(context)
    }

    fun providePaseoRepositorio(context: Context): PaseoRepositorio {
        return PaseoRepositorio(context)
    }

    fun providePaseadorRepositorio(context: Context): PaseadorRepositorio {
        return PaseadorRepositorio(context)
    }
}
