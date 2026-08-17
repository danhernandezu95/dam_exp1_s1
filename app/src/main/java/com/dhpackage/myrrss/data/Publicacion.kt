package com.dhpackage.myrrss.data

import androidx.compose.runtime.mutableStateListOf

data class Publicacion(
    val usuario: String,
    val mesAnio: String,
    val texto: String,
    var likes: Int,
    val comentarios: MutableList<Comentario>
)

val listaPublicaciones = mutableStateListOf(

    Publicacion(
        usuario = "juan",
        mesAnio = "Agosto 2026",
        texto = "Hola, esta es mi primera publicación en la aplicación.",
        likes = 15,
        comentarios = mutableListOf(
            Comentario(
                usuario = "maria",
                texto = "¡Muy buena publicación!"
            ),
            Comentario(
                usuario = "pedro",
                texto = "Estoy de acuerdo."
            )
        )
    ),

    Publicacion(
        usuario = "maria",
        mesAnio = "Agosto 2026",
        texto = "Hoy aprendí a utilizar Jetpack Compose para crear aplicaciones Android.",
        likes = 23,
        comentarios = mutableListOf(
            Comentario(
                usuario = "juan",
                texto = "Compose es muy interesante."
            )
        )
    ),

    Publicacion(
        usuario = "pedro",
        mesAnio = "Julio 2026",
        texto = "Trabajando en mi nuevo proyecto de desarrollo de software.",
        likes = 8,
        comentarios = mutableListOf(
            Comentario(
                usuario = "ana",
                texto = "Mucho éxito con tu proyecto."
            ),
            Comentario(
                usuario = "juan",
                texto = "Espero que quede muy bien."
            )
        )
    ),

    Publicacion(
        usuario = "ana",
        mesAnio = "Julio 2026",
        texto = "¿Qué lenguaje de programación recomiendan para comenzar a desarrollar aplicaciones?",
        likes = 31,
        comentarios = mutableListOf(
            Comentario(
                usuario = "maria",
                texto = "Yo recomiendo Kotlin."
            ),
            Comentario(
                usuario = "pedro",
                texto = "También puedes comenzar con Python."
            )
        )
    ),

    Publicacion(
        usuario = "carlos",
        mesAnio = "Junio 2026",
        texto = "La programación requiere práctica constante. ¡A seguir aprendiendo!",
        likes = 42,
        comentarios = mutableListOf(
            Comentario(
                usuario = "ana",
                texto = "Totalmente de acuerdo."
            )
        )
    )
)