package com.example.examen_guillermo.modelo

data class ExamenUIState(
    val reservas: List<Reserva> =listOf(),
    var cantidad: Int = 0,
)