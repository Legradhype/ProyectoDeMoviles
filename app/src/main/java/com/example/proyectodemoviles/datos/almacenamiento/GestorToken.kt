package com.example.proyectodemoviles.datos.almacenamiento

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

val Context.dataStore by preferencesDataStore("auth_prefs")

class GestorToken(private val context: Context) {

    private val TOKEN_KEY = stringPreferencesKey("token")

    fun guardarToken(token: String) {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[TOKEN_KEY] = token
            }
        }
    }

    fun obtenerToken(): String? {
        return runBlocking {
            context.dataStore.data.first()[TOKEN_KEY]
        }
    }

    fun borrarToken() {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs.remove(TOKEN_KEY)
            }
        }
    }
}
