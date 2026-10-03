package com.dhpackage.myrrss.data

class LoginManager(
    private val databaseManager: UsuarioDatabaseManager
) {

    suspend fun buscarUsuario(
        id: String
    ): Usuario? {
        return databaseManager.buscarPorId(id)
    }
}