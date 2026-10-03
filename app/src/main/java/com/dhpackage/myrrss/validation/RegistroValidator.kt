package com.dhpackage.myrrss.validation

data class ResultadoValidacion(
    val esValido: Boolean,
    val mensaje: String = ""
)

object RegistroValidator {

    fun validarUsername(username: String): ResultadoValidacion {

        return if (
            username.isNotBlank() &&
            username.length >= 4 &&
            username.length <= 20 &&
            !username.contains(" ") &&
            username.matches(Regex("[a-zA-Z0-9_]+"))
        ) {
            ResultadoValidacion(true)
        } else {
            ResultadoValidacion(
                false,
                "El username no es válido"
            )
        }
    }
}