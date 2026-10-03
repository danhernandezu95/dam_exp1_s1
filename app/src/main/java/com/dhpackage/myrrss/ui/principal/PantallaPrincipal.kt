package com.dhpackage.myrrss.ui.principal

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.ui.menu.MenuSuperior
import com.dhpackage.myrrss.ui.publicaciones.PantallaPublicaciones
import com.dhpackage.myrrss.ui.usuarios.PantallaUsuariosConectados

@Composable
fun PantallaPrincipal(
    usuarioActual: Usuario,
    cerrarSesion: () -> Unit
) {
    var pantalla by remember {
        mutableStateOf("publicaciones")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        MenuSuperior(
            pantallaActual = pantalla,
            cambiarPantalla = {
                pantalla = it
            },
            cerrarSesion = cerrarSesion
        )

        when (pantalla) {
            "publicaciones" -> {
                PantallaPublicaciones(
                    usuarioActual = usuarioActual,
                    volver = cerrarSesion
                )
            }

            "usuarios" -> {
                PantallaUsuariosConectados(
                    usuarioActual = usuarioActual
                )
            }
        }
    }
}