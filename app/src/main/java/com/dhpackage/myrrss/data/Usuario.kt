package com.dhpackage.myrrss.data

import androidx.compose.runtime.mutableStateListOf

data class Usuario(
    val username: String,
    val password: String,
    val tipoUsuario: String,
    val sexo: String
)

val listaUsuarios = mutableStateListOf<Usuario>()