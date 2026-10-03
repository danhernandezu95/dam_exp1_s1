package com.dhpackage.myrrss.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "preferencias_usuario"
)

class PreferenciasUsuario(
    private val context: Context
) {

    companion object {
        private val USUARIO_ID =
            stringPreferencesKey("usuario_id")
    }

    val usuarioId: Flow<String?> =
        context.dataStore.data.map { preferencias ->
            preferencias[USUARIO_ID]
        }

    suspend fun guardarUsuario(
        usuarioId: String
    ) {
        context.dataStore.edit { preferencias ->
            preferencias[USUARIO_ID] = usuarioId
        }
    }

    suspend fun cerrarSesion() {
        context.dataStore.edit { preferencias ->
            preferencias.remove(USUARIO_ID)
        }
    }
}