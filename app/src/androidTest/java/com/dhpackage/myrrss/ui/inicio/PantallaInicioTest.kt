package com.dhpackage.myrrss.ui.inicio

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class PantallaInicioTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun pantallaInicio_debeMostrarBotonIniciarSesion() {

        composeTestRule.setContent {

            PantallaInicio(
                irALogin = {},
                irARegistro = {}
            )
        }

        composeTestRule
            .onNodeWithText("Iniciar sesión")
            .assertIsDisplayed()
    }

    @Test
    fun pantallaInicio_debeMostrarBotonRegistrarUsuario() {

        composeTestRule.setContent {

            PantallaInicio(
                irALogin = {},
                irARegistro = {}
            )
        }

        composeTestRule
            .onNodeWithText("Registrar usuario")
            .assertIsDisplayed()
    }
}