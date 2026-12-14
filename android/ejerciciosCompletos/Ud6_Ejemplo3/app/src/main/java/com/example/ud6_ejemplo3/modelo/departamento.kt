package com.example.ud6_ejemplo3.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Departamento(
    @SerialName("id")
    var id: String,

    @SerialName("nombre")
    var nombre: String
)
