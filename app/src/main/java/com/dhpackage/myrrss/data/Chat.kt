package com.dhpackage.myrrss.data

import androidx.compose.runtime.mutableStateListOf

data class MensajeChat(
    val remitenteId: String,
    val texto: String
)

data class Chat(
    val usuario1Id: String,
    val usuario2Id: String,
    val mensajes: MutableList<MensajeChat> = mutableListOf()
)

val listaChats = mutableStateListOf<Chat>()

fun obtenerChat(
    usuarioActualId: String,
    usuario2Id: String
): Chat {

    val chatExistente = listaChats.find {

        (it.usuario1Id == usuarioActualId &&
                it.usuario2Id == usuario2Id) ||

                (it.usuario1Id == usuario2Id &&
                        it.usuario2Id == usuarioActualId)
    }

    if (chatExistente != null) {
        return chatExistente
    }

    val nuevoChat = Chat(
        usuario1Id = usuarioActualId,
        usuario2Id = usuario2Id
    )

    listaChats.add(nuevoChat)

    return nuevoChat
}