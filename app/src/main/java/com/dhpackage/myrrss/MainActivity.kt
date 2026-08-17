package com.dhpackage.myrrss

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dhpackage.myrrss.data.Publicacion
import com.dhpackage.myrrss.data.Comentario
import com.dhpackage.myrrss.data.Usuario
import com.dhpackage.myrrss.data.listaPublicaciones
import com.dhpackage.myrrss.data.listaUsuarios

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AplicacionLogin()
        }
    }
}

@Composable
fun AplicacionLogin() {

    var pantallaActual by remember {
        mutableStateOf("inicio")
    }

    var usuarioActual by remember {
        mutableStateOf("")
    }

    when (pantallaActual) {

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
                iniciarSesionCorrecto = { username ->
                    usuarioActual = username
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
            PantallaPublicaciones(
                usuarioActual = usuarioActual,
                volver = {
                    usuarioActual = ""
                    pantallaActual = "inicio"
                }
            )
        }
    }
}

@Composable
fun PantallaInicio(
    irALogin: () -> Unit,
    irARegistro: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Mi Aplicación",
            fontSize = 30.sp
        )

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        Button(
            onClick = irALogin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar sesión")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        OutlinedButton(
            onClick = irARegistro,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar usuario")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(
    volver: () -> Unit
) {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var tipoUsuario by remember {
        mutableStateOf("user")
    }

    var sexo by remember {
        mutableStateOf("")
    }

    var aceptaTerminos by remember {
        mutableStateOf(false)
    }

    var mensaje by remember {
        mutableStateOf("")
    }

    var menuAbierto by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Registro de usuario",
            fontSize = 28.sp
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = {
                Text("Username")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        ExposedDropdownMenuBox(
            expanded = menuAbierto,
            onExpandedChange = {
                menuAbierto = !menuAbierto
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
                        expanded = menuAbierto
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = menuAbierto,
                onDismissRequest = {
                    menuAbierto = false
                }
            ) {

                DropdownMenuItem(
                    text = {
                        Text("admin")
                    },
                    onClick = {
                        tipoUsuario = "admin"
                        menuAbierto = false
                    }
                )

                DropdownMenuItem(
                    text = {
                        Text("user")
                    },
                    onClick = {
                        tipoUsuario = "user"
                        menuAbierto = false
                    }
                )
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Sexo",
            fontSize = 18.sp
        )

        Row(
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

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Row(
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

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = {

                when {

                    username.isBlank() -> {
                        mensaje = "Ingrese un username"
                    }

                    password.isBlank() -> {
                        mensaje = "Ingrese una contraseña"
                    }

                    sexo.isBlank() -> {
                        mensaje = "Seleccione un sexo"
                    }

                    !aceptaTerminos -> {
                        mensaje = "Debe aceptar los términos y condiciones"
                    }

                    listaUsuarios.any {
                        it.username == username
                    } -> {
                        mensaje = "El usuario ya existe"
                    }

                    else -> {

                        listaUsuarios.add(
                            Usuario(
                                username = username,
                                password = password,
                                tipoUsuario = tipoUsuario,
                                sexo = sexo
                            )
                        )

                        mensaje = "Usuario registrado correctamente"

                        username = ""
                        password = ""
                        tipoUsuario = "user"
                        sexo = ""
                        aceptaTerminos = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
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

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        TextButton(
            onClick = volver
        ) {
            Text("Volver")
        }
    }
}

@Composable
fun PantallaLogin(
    volver: () -> Unit,
    irARecuperar: () -> Unit,
    iniciarSesionCorrecto: (String) -> Unit
) {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var mensaje by remember {
        mutableStateOf("")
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
            fontSize = 28.sp
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = {
                Text("Username")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = {

                val usuarioEncontrado = listaUsuarios.find {
                    it.username == username &&
                            it.password == password
                }

                if (usuarioEncontrado != null) {

                    iniciarSesionCorrecto(
                        usuarioEncontrado.username
                    )

                } else {

                    mensaje = "Username o contraseña incorrectos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Iniciar sesión")
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        TextButton(
            onClick = irARecuperar
        ) {
            Text("¿Olvidaste tu contraseña?")
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        TextButton(
            onClick = volver
        ) {
            Text("Volver")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }
    }
}

@Composable
fun PantallaRecuperar(
    volver: () -> Unit
) {

    var username by remember {
        mutableStateOf("")
    }

    var mensaje by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Recuperar contraseña",
            fontSize = 28.sp
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = {
                Text("Username")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(
            onClick = {

                val usuarioEncontrado = listaUsuarios.find {
                    it.username == username
                }

                if (usuarioEncontrado != null) {

                    mensaje =
                        "Tu contraseña es: ${usuarioEncontrado.password}"

                } else {

                    mensaje = "Usuario no encontrado"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Olvidé mi contraseña")
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        if (mensaje.isNotEmpty()) {

            Text(
                text = mensaje,
                fontSize = 18.sp
            )
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        TextButton(
            onClick = volver
        ) {
            Text("Volver al login")
        }
    }
}

@Composable
fun PantallaPublicaciones(
    usuarioActual: String,
    volver: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Publicaciones",
            fontSize = 28.sp
        )

        Text(
            text = "Usuario: $usuarioActual",
            fontSize = 16.sp
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            listaPublicaciones.forEachIndexed { indice, publicacion ->

                TarjetaPublicacion(
                    publicacion = publicacion,
                    indice = indice,
                    usuarioActual = usuarioActual
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )
            }

            TextButton(
                onClick = volver
            ) {
                Text("Cerrar sesión")
            }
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
    ) {

        Text(
            text = "Usuario: ${publicacion.usuario}",
            fontSize = 20.sp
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
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        publicacion.comentarios.forEach { comentario ->

            Text(
                text = "${comentario.usuario}: ${comentario.texto}",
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
