package com.dhpackage.myrrss.validation

import org.junit.Assert.assertTrue
import org.junit.Test

class RegistroValidatorTest {

    @Test
    fun usernameValido_debeSerAceptado() {
        val resultado = RegistroValidator.validarUsername("Daniel123")

        assertTrue(resultado.esValido)
    }

    @Test
    fun usernameDemasiadoCorto_debeSerRechazado() {
        val resultado = RegistroValidator.validarUsername("Dan")

        assertTrue(!resultado.esValido)
    }

    @Test
    fun usernameConEspacios_debeSerRechazado() {
        val resultado = RegistroValidator.validarUsername("Daniel 123")

        assertTrue(!resultado.esValido)
    }

    @Test
    fun usernameConCaracteresEspeciales_debeSerRechazado() {
        val resultado = RegistroValidator.validarUsername("Daniel@123")

        assertTrue(!resultado.esValido)
    }

    @Test
    fun usernameDe20Caracteres_debeSerAceptado() {
        val resultado = RegistroValidator.validarUsername("Daniel12345678901234")

        assertTrue(resultado.esValido)
    }
}