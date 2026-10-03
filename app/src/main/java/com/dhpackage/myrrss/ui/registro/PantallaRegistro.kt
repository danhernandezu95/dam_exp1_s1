package com.dhpackage.myrrss.ui.registro

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.dhpackage.myrrss.data.FirebaseAuthManager
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.UsuarioDatabaseManager
import com.dhpackage.myrrss.data.listaUsuarios
import com.dhpackage.myrrss.data.nacionalidades
import kotlinx.coroutines.launch
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(
    volver: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val databaseManager = remember {
        UsuarioDatabaseManager(context)
    }

    val firebaseAuthManager = remember {
        FirebaseAuthManager()
    }

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }
    var repetirPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var repetirPasswordVisible by remember { mutableStateOf(false) }

    var tipoUsuario by remember { mutableStateOf("user") }
    var tipoUsuarioExpandido by remember { mutableStateOf(false) }

    var sexo by remember { mutableStateOf("") }

    var nacionalidad by remember {
        mutableStateOf(nacionalidades.first())
    }

    var nacionalidadExpandida by remember {
        mutableStateOf(false)
    }

    var aceptaTerminos by remember { mutableStateOf(false) }

    var mensaje by remember { mutableStateOf("") }
    var registrando by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Registrar usuario",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
                mensaje = ""
            },
            label = {
                Text("Username")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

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

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                mensaje = ""
            },
            label = {
                Text("Contraseña")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (passwordVisible) {
                            Icons.Default.VisibilityOff
                        } else {
                            Icons.Default.Visibility
                        },
                        contentDescription = "Mostrar contraseña"
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = repetirPassword,
            onValueChange = {
                repetirPassword = it
                mensaje = ""
            },
            label = {
                Text("Repetir contraseña")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (repetirPasswordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        repetirPasswordVisible = !repetirPasswordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (repetirPasswordVisible) {
                            Icons.Default.VisibilityOff
                        } else {
                            Icons.Default.Visibility
                        },
                        contentDescription = "Mostrar contraseña"
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = tipoUsuarioExpandido,
            onExpandedChange = {
                tipoUsuarioExpandido = !tipoUsuarioExpandido
            }
        ) {
            OutlinedTextField(
                value = tipoUsuario,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Tipo de usuario")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = tipoUsuarioExpandido
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = tipoUsuarioExpandido,
                onDismissRequest = {
                    tipoUsuarioExpandido = false
                }
            ) {
                DropdownMenuItem(
                    text = {
                        Text("user")
                    },
                    onClick = {
                        tipoUsuario = "user"
                        tipoUsuarioExpandido = false
                    }
                )

                DropdownMenuItem(
                    text = {
                        Text("admin")
                    },
                    onClick = {
                        tipoUsuario = "admin"
                        tipoUsuarioExpandido = false
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Sexo",
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = sexo == "Masculino",
                onClick = {
                    sexo = "Masculino"
                }
            )

            Text("Masculino")

            RadioButton(
                selected = sexo == "Femenino",
                onClick = {
                    sexo = "Femenino"
                }
            )

            Text("Femenino")

            RadioButton(
                selected = sexo == "Otro",
                onClick = {
                    sexo = "Otro"
                }
            )

            Text("Otro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = nacionalidadExpandida,
            onExpandedChange = {
                nacionalidadExpandida = !nacionalidadExpandida
            }
        ) {
            OutlinedTextField(
                value = nacionalidad,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Nacionalidad")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = nacionalidadExpandida
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = nacionalidadExpandida,
                onDismissRequest = {
                    nacionalidadExpandida = false
                }
            ) {
                nacionalidades.forEach { opcion ->
                    DropdownMenuItem(
                        text = {
                            Text(opcion)
                        },
                        onClick = {
                            nacionalidad = opcion
                            nacionalidadExpandida = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = aceptaTerminos,
                onCheckedChange = {
                    aceptaTerminos = it
                }
            )

            Text("Acepto los términos y condiciones")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                mensaje = ""

                if (username.isBlank()) {
                    mensaje = "El username es obligatorio"
                    return@Button
                }

                if (username.length < 4) {
                    mensaje = "El username debe tener al menos 4 caracteres"
                    return@Button
                }

                if (username.length > 20) {
                    mensaje = "El username no puede superar los 20 caracteres"
                    return@Button
                }

                if (username.contains(" ")) {
                    mensaje = "El username no puede contener espacios"
                    return@Button
                }

                if (!username.matches(Regex("[a-zA-Z0-9_]+"))) {
                    mensaje = "El username solo puede contener letras, números y _"
                    return@Button
                }

                if (
                    listaUsuarios.any {
                        it.username.equals(
                            username,
                            ignoreCase = true
                        )
                    }
                ) {
                    mensaje = "El username ya está registrado"
                    return@Button
                }

                if (email.isBlank()) {
                    mensaje = "El correo electrónico es obligatorio"
                    return@Button
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                    mensaje = "Ingresa un correo electrónico válido"
                    return@Button
                }

                if (password.isBlank()) {
                    mensaje = "La contraseña es obligatoria"
                    return@Button
                }

                if (password.length < 8) {
                    mensaje = "La contraseña debe tener al menos 8 caracteres"
                    return@Button
                }

                if (!password.any { it.isUpperCase() }) {
                    mensaje = "La contraseña debe contener una letra mayúscula"
                    return@Button
                }

                if (!password.any { it.isLowerCase() }) {
                    mensaje = "La contraseña debe contener una letra minúscula"
                    return@Button
                }

                if (!password.any { it.isDigit() }) {
                    mensaje = "La contraseña debe contener un número"
                    return@Button
                }

                if (password != repetirPassword) {
                    mensaje = "Las contraseñas no coinciden"
                    return@Button
                }

                if (sexo.isBlank()) {
                    mensaje = "Selecciona un sexo"
                    return@Button
                }

                if (!aceptaTerminos) {
                    mensaje = "Debes aceptar los términos y condiciones"
                    return@Button
                }

                coroutineScope.launch {

                    registrando = true

                    val resultadoFirebase =
                        firebaseAuthManager.registrarUsuario(
                            email = email.trim(),
                            password = password
                        )

                    if (resultadoFirebase.isSuccess) {

                        val uid =
                            resultadoFirebase.getOrNull()

                        if (uid != null) {

                            val nuevoUsuario = Usuario(
                                id = uid,
                                username = username.trim(),
                                email = email.trim(),
                                password = password,
                                tipoUsuario = tipoUsuario,
                                sexo = sexo,
                                nacionalidad = nacionalidad
                            )

                            listaUsuarios.add(nuevoUsuario)

                            databaseManager.guardarUsuario(
                                nuevoUsuario
                            )

                            mensaje = "Usuario registrado correctamente"

                            username = ""
                            email = ""
                            password = ""
                            repetirPassword = ""
                            sexo = ""
                            aceptaTerminos = false

                        } else {
                            mensaje = "Firebase no devolvió el identificador del usuario"
                        }

                    } else {

                        val error =
                            resultadoFirebase.exceptionOrNull()

                        mensaje = when {
                            error?.message?.contains(
                                "The email address is already in use",
                                ignoreCase = true
                            ) == true ->
                                "El correo electrónico ya está registrado"

                            error?.message?.contains(
                                "badly formatted",
                                ignoreCase = true
                            ) == true ->
                                "El correo electrónico no tiene un formato válido"

                            error?.message?.contains(
                                "password is invalid",
                                ignoreCase = true
                            ) == true ->
                                "La contraseña no cumple los requisitos de Firebase"

                            else ->
                                "No se pudo registrar el usuario: ${error?.message ?: "error desconocido"}"
                        }
                    }

                    registrando = false
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !registrando
        ) {
            Text(
                if (registrando) {
                    "Registrando..."
                } else {
                    "Registrarse"
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = volver,
            enabled = !registrando
        ) {
            Text("Volver")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}