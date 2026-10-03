package com.dhpackage.myrrss.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore by preferencesDataStore(
    name = "session_preferences"
)

class SessionDataStore(
    private val context: Context
) {

    companion object {
        private val SESION_ACTIVA =
            booleanPreferencesKey("sesion_activa")

        private val USUARIO_ID =
            stringPreferencesKey("usuario_id")
    }

    val sesionActiva: Flow<Boolean> =
        context.sessionDataStore.data.map { preferences ->
            preferences[SESION_ACTIVA] ?: false
        }

    val usuarioId: Flow<String?> =
        context.sessionDataStore.data.map { preferences ->
            preferences[USUARIO_ID]
        }

    suspend fun guardarSesion(usuarioId: String) {
        context.sessionDataStore.edit { preferences ->
            preferences[SESION_ACTIVA] = true
            preferences[USUARIO_ID] = usuarioId
        }
    }

    suspend fun cerrarSesion() {
        context.sessionDataStore.edit { preferences ->
            preferences[SESION_ACTIVA] = false
            preferences.remove(USUARIO_ID)
        }
    }
}