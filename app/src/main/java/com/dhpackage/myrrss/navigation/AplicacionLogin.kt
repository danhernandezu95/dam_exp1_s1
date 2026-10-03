package com.dhpackage.myrrss.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.dhpackage.myrrss.data.SessionDataStore
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.UsuarioDatabaseManager
import com.dhpackage.myrrss.ui.inicio.PantallaInicio
import com.dhpackage.myrrss.ui.login.PantallaLogin
import com.dhpackage.myrrss.ui.principal.PantallaPrincipal
import com.dhpackage.myrrss.ui.recuperar.PantallaRecuperar
import com.dhpackage.myrrss.ui.registro.PantallaRegistro
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun AplicacionLogin() {

    val context = LocalContext.current

    val databaseManager = remember {
        UsuarioDatabaseManager(context)
    }

    val sessionDataStore = remember {
        SessionDataStore(context)
    }

    val coroutineScope = rememberCoroutineScope()

    var pantallaActual by remember {
        mutableStateOf("cargando")
    }

    var usuarioActual by remember {
        mutableStateOf<Usuario?>(null)
    }

    LaunchedEffect(Unit) {

        databaseManager.inicializarUsuarios()

        val sesionActiva =
            sessionDataStore.sesionActiva.first()

        val usuarioId =
            sessionDataStore.usuarioId.first()

        if (sesionActiva && usuarioId != null) {

            val usuarioGuardado =
                databaseManager.buscarPorId(usuarioId)

            if (usuarioGuardado != null) {

                usuarioGuardado.iniciarSesion()

                databaseManager.actualizarUsuario(
                    usuarioGuardado
                )

                usuarioActual = usuarioGuardado
                pantallaActual = "publicaciones"

            } else {

                sessionDataStore.cerrarSesion()
                pantallaActual = "inicio"
            }

        } else {

            pantallaActual = "inicio"
        }
    }

    when (pantallaActual) {

        "cargando" -> {
        }

        "inicio" -> {

            PantallaInicio(
                irALogin = {
                    pantallaActual = "login"
                },
                irARegistro = {
                    pantallaActual = "registro"
                }
            )
        }

        "registro" -> {

            PantallaRegistro(
                volver = {
                    pantallaActual = "inicio"
                }
            )
        }

        "login" -> {

            PantallaLogin(
                volver = {
                    pantallaActual = "inicio"
                },
                irARecuperar = {
                    pantallaActual = "recuperar"
                },
                iniciarSesionCorrecto = { usuario ->

                    usuario.iniciarSesion()

                    usuarioActual = usuario

                    pantallaActual = "publicaciones"
                }
            )
        }

        "recuperar" -> {

            PantallaRecuperar(
                volver = {
                    pantallaActual = "login"
                }
            )
        }

        "publicaciones" -> {

            usuarioActual?.let { usuario ->

                PantallaPrincipal(
                    usuarioActual = usuario,
                    cerrarSesion = {

                        usuario.cerrarSesion()

                        coroutineScope.launch {

                            databaseManager.actualizarUsuario(
                                usuario
                            )

                            sessionDataStore.cerrarSesion()
                        }

                        usuarioActual = null
                        pantallaActual = "inicio"
                    }
                )
            }
        }
    }
}