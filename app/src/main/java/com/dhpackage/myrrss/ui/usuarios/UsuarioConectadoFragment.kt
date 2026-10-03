package com.dhpackage.myrrss.ui.usuarios

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.compose.ui.platform.ComposeView

class UsuarioConectadoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val username = arguments?.getString(ARG_USERNAME) ?: ""
        val nacionalidad = arguments?.getString(ARG_NACIONALIDAD) ?: ""
        val saludo = arguments?.getString(ARG_SALUDO) ?: ""
        val online = arguments?.getBoolean(ARG_ONLINE) ?: false

        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Usuario"
                            )

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = username,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = saludo,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Text(
                                    text = "Nacionalidad: $nacionalidad",
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Text(
                                    text = if (online) {
                                        "● Conectado"
                                    } else {
                                        "● Desconectado"
                                    },
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    companion object {

        private const val ARG_USERNAME = "username"
        private const val ARG_NACIONALIDAD = "nacionalidad"
        private const val ARG_SALUDO = "saludo"
        private const val ARG_ONLINE = "online"

        fun newInstance(usuario: com.dhpackage.myrrss.data.Usuario): UsuarioConectadoFragment {

            return UsuarioConectadoFragment().apply {

                arguments = Bundle().apply {

                    putString(
                        ARG_USERNAME,
                        usuario.username
                    )

                    putString(
                        ARG_NACIONALIDAD,
                        usuario.nacionalidad
                    )

                    putString(
                        ARG_SALUDO,
                        "Hola soy ${usuario.username}"
                    )

                    putBoolean(
                        ARG_ONLINE,
                        usuario.online
                    )
                }
            }
        }
    }
}