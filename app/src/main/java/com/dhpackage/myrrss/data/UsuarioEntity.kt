package com.dhpackage.myrrss.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(
    @PrimaryKey
    val id: String,
    val username: String,
    val email: String,
    val password: String,
    val tipoUsuario: String,
    val sexo: String,
    val nacionalidad: String,
    val fotoPerfil: String?,
    val online: Boolean
)