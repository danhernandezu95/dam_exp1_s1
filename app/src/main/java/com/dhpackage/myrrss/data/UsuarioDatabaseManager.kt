package com.dhpackage.myrrss.data

import android.content.Context
import kotlinx.coroutines.flow.first

class UsuarioDatabaseManager(
    context: Context
) {

    private val repository = UsuarioRepository(
        DatabaseProvider
            .getDatabase(context)
            .usuarioDao()
    )

    suspend fun inicializarUsuarios() {
        val usuariosRoom = repository.obtenerTodos().first()

        if (usuariosRoom.isEmpty()) {
            listaUsuarios.forEach { usuario ->
                repository.insertar(usuario)
            }
        }
    }

    suspend fun guardarUsuario(usuario: Usuario) {
        repository.insertar(usuario)
    }

    suspend fun actualizarUsuario(usuario: Usuario) {
        repository.actualizar(usuario)
    }

    suspend fun eliminarUsuario(usuario: Usuario) {
        repository.eliminar(usuario)
    }

    suspend fun buscarPorUsername(username: String): Usuario? {
        return repository.obtenerPorUsername(username)
    }

    suspend fun buscarPorId(id: String): Usuario? {
        return repository.obtenerPorId(id)
    }
}