package com.dhpackage.myrrss.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UsuarioRepository(
    private val usuarioDao: UsuarioDao
) {

    suspend fun insertar(usuario: Usuario) {
        usuarioDao.insertar(usuario.toEntity())
    }

    suspend fun actualizar(usuario: Usuario) {
        usuarioDao.actualizar(usuario.toEntity())
    }

    suspend fun eliminar(usuario: Usuario) {
        usuarioDao.eliminar(usuario.toEntity())
    }

    suspend fun obtenerPorId(id: String): Usuario? {
        return usuarioDao.obtenerPorId(id)?.toUsuario()
    }

    suspend fun obtenerPorUsername(username: String): Usuario? {
        return usuarioDao.obtenerPorUsername(username)?.toUsuario()
    }

    fun obtenerTodos(): Flow<List<Usuario>> {
        return usuarioDao.obtenerTodos().map { lista ->
            lista.map { it.toUsuario() }
        }
    }

    suspend fun eliminarTodos() {
        usuarioDao.eliminarTodos()
    }
}