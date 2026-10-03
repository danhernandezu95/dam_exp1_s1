package com.dhpackage.myrrss.data

fun Usuario.toEntity(): UsuarioEntity {
    return UsuarioEntity(
        id = id,
        username = username,
        email = email,
        password = password,
        tipoUsuario = tipoUsuario,
        sexo = sexo,
        nacionalidad = nacionalidad,
        fotoPerfil = fotoPerfil,
        online = online
    )
}

fun UsuarioEntity.toUsuario(): Usuario {
    return Usuario(
        id = id,
        username = username,
        email = email,
        password = password,
        tipoUsuario = tipoUsuario,
        sexo = sexo,
        nacionalidad = nacionalidad,
        fotoPerfil = fotoPerfil
    ).apply {
        this.online = online
    }
}