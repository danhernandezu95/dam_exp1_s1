package com.dhpackage.myrrss.data

data class PaisApiResponse(
    val name: NameApi?,
    val capital: List<String>?,
    val region: String?,
    val population: Long?
)

data class NameApi(
    val common: String?,
    val official: String?
)