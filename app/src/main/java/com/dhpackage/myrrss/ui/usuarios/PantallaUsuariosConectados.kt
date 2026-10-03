package com.dhpackage.myrrss.ui.usuarios

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.listaUsuarios
import com.dhpackage.myrrss.ui.chat.PantallaChatUsuario

@Composable
fun PantallaUsuariosConectados(
    usuarioActual: Usuario
) {

    var usuarioSeleccionado by remember {
        mutableStateOf<Usuario?>(null)
    }

    if (usuarioSeleccionado != null) {

        PantallaChatUsuario(
            usuarioActual = usuarioActual,
            usuarioChat = usuarioSeleccionado!!,
            volver = {
                usuarioSeleccionado = null
            }
        )

        return
    }

    val usuariosOnline = listaUsuarios.filter {
        it.online && it.id != usuarioActual.id
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Usuarios conectados",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(
            modifier = Modifier.padding(8.dp)
        )

        if (usuariosOnline.isEmpty()) {

            Text(
                text = "No hay otros usuarios conectados."
            )

        } else {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(
                    items = usuariosOnline,
                    key = {
                        it.id
                    }
                ) { usuario ->

                    UsuarioConectadoCard(
                        usuario = usuario,
                        abrirChat = {
                            usuarioSeleccionado = usuario
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun UsuarioConectadoCard(
    usuario: Usuario,
    abrirChat: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                abrirChat()
            }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Usuario"
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {

            Text(
                text = usuario.username,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Hola soy ${usuario.username}"
            )

            Text(
                text = "Nacionalidad: ${usuario.nacionalidad}"
            )

            Text(
                text = "● Conectado"
            )
        }
    }
}