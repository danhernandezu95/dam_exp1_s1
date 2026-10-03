package com.dhpackage.myrrss.data

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PaisApi {

    @GET("v3.1/name/{pais}")
    suspend fun obtenerPais(
        @Path("pais") pais: String
    ): Response<ResponseBody>
}