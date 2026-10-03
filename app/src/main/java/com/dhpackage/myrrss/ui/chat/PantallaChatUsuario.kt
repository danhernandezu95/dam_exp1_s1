package com.dhpackage.myrrss.ui.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.dhpackage.myrrss.data.MensajeChat
import com.dhpackage.myrrss.data.Pais
import com.dhpackage.myrrss.data.PaisRepository
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.obtenerChat

@Composable
fun PantallaChatUsuario(
    usuarioActual: Usuario,
    usuarioChat: Usuario,
    volver: () -> Unit
) {
    val context = LocalContext.current

    val chat = remember {
        obtenerChat(
            usuarioActualId = usuarioActual.id,
            usuario2Id = usuarioChat.id
        )
    }

    var textoMensaje by remember {
        mutableStateOf("")
    }

    var pais by remember {
        mutableStateOf<Pais?>(null)
    }

    var mensajeErrorPais by remember {
        mutableStateOf("")
    }

    var cargandoPais by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(usuarioChat.id) {
        cargandoPais = true
        mensajeErrorPais = ""
        pais = null

        try {
            val repository = PaisRepository(context)

            val resultado = repository.obtenerPais(
                usuarioChat.nacionalidad
            )

            resultado
                .onSuccess {
                    pais = it
                }
                .onFailure {
                    mensajeErrorPais =
                        it.message
                            ?: "Error desconocido al consultar la API."
                }

        } catch (e: Exception) {
            mensajeErrorPais =
                e.message
                    ?: "Error al utilizar la API."
        } finally {
            cargandoPais = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = volver
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver"
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = usuarioChat.username
                )

                Text(
                    text = if (usuarioChat.online) {
                        "Conectado"
                    } else {
                        "Desconectado"
                    }
                )
            }
        }

        if (cargandoPais) {

            Text(
                text = "Consultando información del país..."
            )

        } else if (pais != null) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "🌎 ${pais!!.nombre}"
                    )

                    Text(
                        text = "Capital: ${pais!!.capital}"
                    )

                    Text(
                        text = "Región: ${pais!!.region}"
                    )

                    Text(
                        text = "Población: ${
                            String.format(
                                "%,d",
                                pais!!.poblacion
                            )
                        }"
                    )

                    Text(
                        text = "Dato interesante:"
                    )

                    Text(
                        text = pais!!.datoInteresante
                    )
                }
            }

        } else {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Error al consultar el país"
                    )

                    Text(
                        text = mensajeErrorPais
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),

            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = chat.mensajes
            ) { mensaje ->

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        if (
                            mensaje.remitenteId ==
                            usuarioActual.id
                        ) {
                            Arrangement.End
                        } else {
                            Arrangement.Start
                        }
                ) {

                    Text(
                        text = mensaje.texto,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = textoMensaje,

                onValueChange = {
                    textoMensaje = it
                },

                modifier = Modifier.weight(1f),

                placeholder = {
                    Text(
                        text = "Escribe un mensaje"
                    )
                }
            )

            Button(
                onClick = {

                    if (textoMensaje.trim().isNotEmpty()) {

                        chat.mensajes.add(
                            MensajeChat(
                                remitenteId = usuarioActual.id,
                                texto = textoMensaje.trim()
                            )
                        )

                        textoMensaje = ""
                    }
                },

                modifier = Modifier.padding(start = 8.dp)
            ) {

                Text(
                    text = "Enviar"
                )
            }
        }
    }
}