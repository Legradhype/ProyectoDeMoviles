package com.example.proyectodemoviles.utilidades

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore("APP_PREFERENCES")
