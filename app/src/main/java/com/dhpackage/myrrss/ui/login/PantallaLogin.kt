package com.dhpackage.myrrss.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dhpackage.myrrss.data.FirebaseAuthManager
import com.dhpackage.myrrss.data.SessionDataStore
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.UsuarioDatabaseManager
import kotlinx.coroutines.launch

@Composable
fun PantallaLogin(
    volver: () -> Unit,
    irARecuperar: () -> Unit,
    iniciarSesionCorrecto: (Usuario) -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val databaseManager = remember {
        UsuarioDatabaseManager(context)
    }

    val sessionDataStore = remember {
        SessionDataStore(context)
    }

    val firebaseAuthManager = remember {
        FirebaseAuthManager()
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var mensaje by remember {
        mutableStateOf("")
    }

    var iniciandoSesion by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Iniciar sesión",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                mensaje = ""
            },
            label = {
                Text("Correo electrónico")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                mensaje = ""
            },
            label = {
                Text("Contraseña")
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = {

                if (email.isBlank()) {
                    mensaje = "Ingresa tu correo electrónico"
                    return@Button
                }

                if (password.isBlank()) {
                    mensaje = "Ingresa tu contraseña"
                    return@Button
                }

                coroutineScope.launch {

                    iniciandoSesion = true
                    mensaje = ""

                    val resultado =
                        firebaseAuthManager.iniciarSesion(
                            email = email.trim(),
                            password = password
                        )

                    if (resultado.isSuccess) {

                        val uid =
                            resultado.getOrNull()

                        if (uid != null) {

                            val usuario =
                                databaseManager.buscarPorId(uid)

                            if (usuario != null) {

                                usuario.iniciarSesion()

                                databaseManager.actualizarUsuario(
                                    usuario
                                )

                                sessionDataStore.guardarSesion(
                                    usuario.id
                                )

                                mensaje = ""

                                iniciarSesionCorrecto(
                                    usuario
                                )

                            } else {

                                firebaseAuthManager.cerrarSesion()

                                mensaje =
                                    "La cuenta de Firebase existe, pero no se encontró el perfil del usuario"
                            }

                        } else {

                            mensaje =
                                "Firebase no devolvió el identificador del usuario"
                        }

                    } else {

                        val error =
                            resultado.exceptionOrNull()

                        mensaje = when {

                            error?.message?.contains(
                                "no user record",
                                ignoreCase = true
                            ) == true ->
                                "El correo electrónico no está registrado"

                            error?.message?.contains(
                                "password is invalid",
                                ignoreCase = true
                            ) == true ->
                                "Contraseña incorrecta"

                            error?.message?.contains(
                                "invalid credential",
                                ignoreCase = true
                            ) == true ->
                                "Correo o contraseña incorrectos"

                            error?.message?.contains(
                                "badly formatted",
                                ignoreCase = true
                            ) == true ->
                                "El correo electrónico no tiene un formato válido"

                            else ->
                                "No se pudo iniciar sesión"
                        }
                    }

                    iniciandoSesion = false
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !iniciandoSesion
        ) {
            Text(
                if (iniciandoSesion) {
                    "Iniciando sesión..."
                } else {
                    "Iniciar sesión"
                }
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        TextButton(
            onClick = irARecuperar,
            enabled = !iniciandoSesion
        ) {
            Text("¿Olvidaste tu contraseña?")
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        TextButton(
            onClick = volver,
            enabled = !iniciandoSesion
        ) {
            Text("Volver")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                fontSize = 16.sp
            )
        }
    }
}