package com.dhpackage.myrrss.ui.publicaciones

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dhpackage.myrrss.data.Comentario
import com.dhpackage.myrrss.data.Publicacion
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.listaPublicaciones
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PantallaPublicaciones(
    usuarioActual: Usuario,
    volver: () -> Unit
) {
    var mensajeGrande by remember {
        mutableStateOf("")
    }

    var mostrarNotificacion by remember {
        mutableStateOf(false)
    }

    var textoNuevaPublicacion by remember {
        mutableStateOf("")
    }

    var mensajePublicacion by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(16.dp)
    ) {
        Text(
            text = "Publicaciones",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Usuario: ${usuarioActual.username}",
            fontSize = 16.sp
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        MensajesVisuales(
            mensajeSeleccionado = {
                mensajeGrande = it
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {
                mensajeGrande = "¡Prueba de notificación!"
                mostrarNotificacion = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "🔔 Probar notificación",
                fontSize = 17.sp
            )
        }

        if (mensajeGrande.isNotEmpty()) {
            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        RoundedCornerShape(16.dp)
                    )
                    .background(
                        MaterialTheme.colorScheme.primaryContainer
                    )
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = mensajeGrande,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "Crear publicación",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = textoNuevaPublicacion,
            onValueChange = {
                textoNuevaPublicacion = it
                mensajePublicacion = ""
            },
            label = {
                Text("¿Qué quieres publicar?")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Button(
            onClick = {
                if (textoNuevaPublicacion.isBlank()) {
                    mensajePublicacion = "Escribe algo antes de publicar"
                } else {
                    val fechaActual =
                        SimpleDateFormat(
                            "MMMM yyyy",
                            Locale("es", "CL")
                        ).format(Date())

                    listaPublicaciones.add(
                        Publicacion(
                            usuario = usuarioActual.username,
                            mesAnio = fechaActual,
                            texto = textoNuevaPublicacion,
                            likes = 0,
                            comentarios = mutableListOf()
                        )
                    )

                    textoNuevaPublicacion = ""
                    mensajePublicacion =
                        "Publicación agregada correctamente"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Publicar",
                fontSize = 17.sp
            )
        }

        if (mensajePublicacion.isNotEmpty()) {
            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = mensajePublicacion,
                fontSize = 16.sp
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "Publicaciones recientes",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        listaPublicaciones.forEachIndexed { indice, publicacion ->
            TarjetaPublicacion(
                publicacion = publicacion,
                indice = indice,
                usuarioActual = usuarioActual.username
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )
        }

        TextButton(
            onClick = volver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar sesión")
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }

    if (mostrarNotificacion) {
        AlertDialog(
            onDismissRequest = {
                mostrarNotificacion = false
            },
            title = {
                Text(
                    text = "🔔 Notificación",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Esta es una prueba de alerta visual y vibración.",
                    fontSize = 20.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarNotificacion = false
                    }
                ) {
                    Text("Aceptar")
                }
            }
        )

        VibrarDispositivo()
    }
}

@Composable
fun MensajesVisuales(
    mensajeSeleccionado: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Mensajes rápidos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        val frases = listOf(
            "Hola 👋",
            "Gracias 🙏",
            "Estoy ocupado",
            "Estoy disponible",
            "Necesito ayuda 🆘",
            "¿Puedes ayudarme?",
            "Sí 👍",
            "No 👎"
        )

        frases.chunked(2).forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                fila.forEach { frase ->
                    Button(
                        onClick = {
                            mensajeSeleccionado(frase)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .padding(4.dp)
                    ) {
                        Text(
                            text = frase,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun VibrarDispositivo() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        val vibrator = if (
            android.os.Build.VERSION.SDK_INT >=
            android.os.Build.VERSION_CODES.S
        ) {
            val vibratorManager =
                context.getSystemService(
                    Context.VIBRATOR_MANAGER_SERVICE
                ) as VibratorManager

            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(
                Context.VIBRATOR_SERVICE
            ) as Vibrator
        }

        if (
            android.os.Build.VERSION.SDK_INT >=
            android.os.Build.VERSION_CODES.O
        ) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    500,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(500)
        }
    }
}

@Composable
fun TarjetaPublicacion(
    publicacion: Publicacion,
    indice: Int,
    usuarioActual: String
) {
    var textoComentario by remember {
        mutableStateOf("")
    }

    var cantidadLikes by remember {
        mutableStateOf(publicacion.likes)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)
    ) {
        Text(
            text = "Usuario: ${publicacion.usuario}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = publicacion.mesAnio,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = publicacion.texto,
            fontSize = 16.sp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    cantidadLikes++
                    listaPublicaciones[indice].likes = cantidadLikes
                }
            ) {
                Text("Me gusta")
            }

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Text(
                text = "$cantidadLikes me gusta"
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Comentarios",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        publicacion.comentarios.forEach { comentario ->
            Text(
                text =
                    "${comentario.usuario}: ${comentario.texto}",
                modifier = Modifier.padding(
                    vertical = 4.dp
                )
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = textoComentario,
                onValueChange = {
                    textoComentario = it
                },
                label = {
                    Text("Escribe un comentario")
                },
                modifier = Modifier.weight(1f)
            )

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Button(
                onClick = {
                    if (textoComentario.isNotBlank()) {
                        publicacion.comentarios.add(
                            Comentario(
                                usuario = usuarioActual,
                                texto = textoComentario
                            )
                        )

                        textoComentario = ""
                    }
                }
            ) {
                Text("Agregar")
            }
        }
    }
}
