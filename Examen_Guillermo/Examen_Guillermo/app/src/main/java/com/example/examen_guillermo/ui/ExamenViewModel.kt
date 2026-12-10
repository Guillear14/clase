package com.example.examen_guillermo.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.examen_guillermo.modelo.ExamenUIState
import com.example.examen_guillermo.modelo.Reserva
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ExamenViewModel : ViewModel() {

    private val _examenUIState = MutableStateFlow(ExamenUIState())
    val examenUIState: StateFlow<ExamenUIState> = _examenUIState.asStateFlow()

    var respuestaNumero1 by mutableStateOf(0)
        private set

    fun sumarNumero1() {
        // Modifica el estado creando una copia nueva con el numero1 cambiado.
        _examenUIState.update { estadoActual ->
            respuestaNumero1 = estadoActual.cantidad+1
            if (respuestaNumero1>10){
                respuestaNumero1 = 10
            }
            estadoActual.copy(
                cantidad = respuestaNumero1
            )
        }
    }
    fun restarNumero1() {
        // Modifica el estado creando una copia nueva con el numero1 cambiado.
        _examenUIState.update { estadoActual ->
            respuestaNumero1 = estadoActual.cantidad-1
            if (respuestaNumero1<0){
                respuestaNumero1 = 0
            }
            estadoActual.copy(
                cantidad = respuestaNumero1
            )
        }
    }

    fun insertarProducto(pedido: Reserva) {
        _examenUIState.update { estadoActual ->
            estadoActual.copy(
                reservas = estadoActual.reservas + pedido
            )
        }
    }
}