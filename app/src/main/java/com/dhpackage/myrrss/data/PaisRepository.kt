package com.dhpackage.myrrss.data

import android.content.ContentValues
import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

class PaisRepository(
    private val context: Context
) {

    companion object {
        private const val TAG = "PaisRepository"
    }

    data class DatosPais(
        val nombre: String,
        val capital: String,
        val region: String,
        val poblacion: Long,
        val datoInteresante: String
    )

    private val datosPaises = mapOf(

        "chile" to DatosPais(
            nombre = "Chile",
            capital = "Santiago",
            region = "América del Sur",
            poblacion = 19678363L,
            datoInteresante =
                "Chile posee uno de los territorios más largos y estrechos del mundo."
        ),

        "argentina" to DatosPais(
            nombre = "Argentina",
            capital = "Buenos Aires",
            region = "América del Sur",
            poblacion = 45810000L,
            datoInteresante =
                "Argentina alberga parte de la cordillera de los Andes y las cataratas del Iguazú."
        ),

        "peru" to DatosPais(
            nombre = "Perú",
            capital = "Lima",
            region = "América del Sur",
            poblacion = 34352720L,
            datoInteresante =
                "Perú es conocido por Machu Picchu, una de las construcciones arqueológicas más famosas del mundo."
        ),

        "colombia" to DatosPais(
            nombre = "Colombia",
            capital = "Bogotá",
            region = "América del Sur",
            poblacion = 53400000L,
            datoInteresante =
                "Colombia es uno de los países con mayor biodiversidad del planeta."
        ),

        "mexico" to DatosPais(
            nombre = "México",
            capital = "Ciudad de México",
            region = "América del Norte",
            poblacion = 131946900L,
            datoInteresante =
                "México es reconocido por su gran diversidad cultural y por su patrimonio arqueológico."
        )
    )

    suspend fun obtenerPais(
        nacionalidad: String
    ): Result<Pais> = withContext(Dispatchers.IO) {

        try {

            val nombrePais = convertirNacionalidadAPais(
                nacionalidad
            )

            val datos = datosPaises[
                nombrePais
                    .lowercase(Locale.ROOT)
                    .trim()
            ]

            if (datos == null) {

                return@withContext Result.failure(
                    Exception(
                        "No existe información para la nacionalidad: $nacionalidad"
                    )
                )
            }

            Log.d(
                TAG,
                "País encontrado: ${datos.nombre}"
            )

            Log.d(
                TAG,
                "Capital: ${datos.capital}"
            )

            Log.d(
                TAG,
                "Región: ${datos.region}"
            )

            Log.d(
                TAG,
                "Población: ${datos.poblacion}"
            )

            val pais = Pais(
                nombre = datos.nombre,
                capital = datos.capital,
                region = datos.region,
                poblacion = datos.poblacion,
                datoInteresante = datos.datoInteresante
            )

            guardarEnContentProvider(pais)

            Result.success(pais)

        } catch (e: Exception) {

            Log.e(
                TAG,
                "Error al obtener información del país",
                e
            )

            Result.failure(
                Exception(
                    "Error al obtener información del país: ${
                        e.message ?: "error desconocido"
                    }"
                )
            )
        }
    }

    private fun convertirNacionalidadAPais(
        nacionalidad: String
    ): String {

        return when (
            nacionalidad
                .trim()
                .lowercase(Locale.ROOT)
        ) {

            "chilena",
            "chileno",
            "chile" -> "Chile"

            "argentina",
            "argentino" -> "Argentina"

            "peruana",
            "peruano",
            "perú",
            "peru" -> "Peru"

            "colombiana",
            "colombiano",
            "colombia" -> "Colombia"

            "mexicana",
            "mexicano",
            "méxico",
            "mexico" -> "Mexico"

            else -> nacionalidad.trim()
        }
    }

    private fun guardarEnContentProvider(
        pais: Pais
    ) {

        try {

            val values = ContentValues().apply {

                put(
                    "nombre",
                    pais.nombre
                )

                put(
                    "capital",
                    pais.capital
                )

                put(
                    "region",
                    pais.region
                )

                put(
                    "poblacion",
                    pais.poblacion
                )

                put(
                    "dato_interesante",
                    pais.datoInteresante
                )
            }

            context.contentResolver.insert(
                PaisContentProvider.CONTENT_URI,
                values
            )

            Log.d(
                TAG,
                "Información guardada en ContentProvider: ${pais.nombre}"
            )

        } catch (e: Exception) {

            Log.e(
                TAG,
                "Error al guardar en ContentProvider",
                e
            )
        }
    }
}