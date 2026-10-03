package com.dhpackage.myrrss.ui.recuperar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dhpackage.myrrss.data.listaUsuarios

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
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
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
                    it.username.equals(
                        username,
                        ignoreCase = true
                    )
                }

                if (usuarioEncontrado != null) {
                    mensaje = "Tu contraseña es: ${usuarioEncontrado.password}"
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
