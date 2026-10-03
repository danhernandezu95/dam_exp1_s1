package com.dhpackage.myrrss.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.UUID

data class Usuario(
    val id: String = UUID.randomUUID().toString(),
    val username: String,
    val email: String,
    val password: String,
    val tipoUsuario: String,
    val sexo: String,
    val nacionalidad: String,
    var fotoPerfil: String? = null
) {
    var online by mutableStateOf(false)

    fun iniciarSesion() {
        online = true
    }

    fun cerrarSesion() {
        online = false
    }
}

fun Usuario.saludoUsuario(): String {
    return "Hola soy $username"
}

val nacionalidades = listOf(
    "Chilena",
    "Argentina",
    "Peruana",
    "Colombiana",
    "Mexicana"
)

val listaUsuarios = mutableStateListOf(
    Usuario(
        id = "usuario-prueba-1",
        username = "Carlos",
        email = "",
        password = "Carlos123",
        tipoUsuario = "user",
        sexo = "Masculino",
        nacionalidad = "Chilena"
    ).apply {
        online = true
    },

    Usuario(
        id = "usuario-prueba-2",
        username = "Maria",
        email = "",
        password = "Maria123",
        tipoUsuario = "user",
        sexo = "Femenino",
        nacionalidad = "Argentina"
    ).apply {
        online = true
    },

    Usuario(
        id = "usuario-prueba-3",
        username = "Pedro",
        email = "",
        password = "Pedro123",
        tipoUsuario = "user",
        sexo = "Masculino",
        nacionalidad = "Peruana"
    ).apply {
        online = true
    }
)