package com.dhpackage.myrrss.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class LoginManagerTest {

    @Test
    fun buscarUsuario_debeDevolverUsuarioEncontrado() = runTest {

        val databaseManager =
            mock<UsuarioDatabaseManager>()

        val usuario = Usuario(
            id = "usuario-test-1",
            username = "Daniel",
            email = "daniel@test.com",
            password = "Daniel123",
            tipoUsuario = "user",
            sexo = "Masculino",
            nacionalidad = "Chilena"
        )

        whenever(
            databaseManager.buscarPorId("usuario-test-1")
        ).thenReturn(usuario)

        val loginManager =
            LoginManager(databaseManager)

        val resultado =
            loginManager.buscarUsuario(
                "usuario-test-1"
            )

        assertNotNull(resultado)

        assertEquals(
            "Daniel",
            resultado?.username
        )
    }
}