package com.dhpackage.myrrss.ui.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuSuperior(
    pantallaActual: String,
    cambiarPantalla: (String) -> Unit,
    cerrarSesion: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primaryContainer
            )
            .padding(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = {
                cambiarPantalla("publicaciones")
            }
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Publicaciones"
            )
        }

        IconButton(
            onClick = {
                cambiarPantalla("usuarios")
            }
        ) {
            Icon(
                imageVector = Icons.Default.Message,
                contentDescription = "Usuarios conectados"
            )
        }

        IconButton(
            onClick = {
                cerrarSesion()
            }
        ) {
            Icon(
                imageVector = Icons.Default.Logout,
                contentDescription = "Cerrar sesión"
            )
        }
    }
}