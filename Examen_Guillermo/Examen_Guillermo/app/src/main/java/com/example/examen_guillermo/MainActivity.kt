package com.example.examen_guillermo

import android.R.attr.label
import android.os.Bundle
import android.util.Size
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen_guillermo.modelo.Hotel
import com.example.examen_guillermo.modelo.Reserva
import com.example.examen_guillermo.modelo.apartamento
import com.example.examen_guillermo.ui.ExamenViewModel
import com.example.examen_guillermo.ui.theme.Examen_GuillermoTheme
import kotlin.collections.forEach
import kotlin.text.toInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen_GuillermoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Examen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Examen(
    modifier: Modifier = Modifier,
    examenViewModel: ExamenViewModel = viewModel()
) {
    val uiState by examenViewModel.examenUIState.collectAsState()

    var nombreCliente: String by remember { mutableStateOf("") }
    var cantidad: Int = 5
    var total: Int = 0
    val listaProductos = listOf("Hotel", "Apartamento")
    var (eleccProducto, onOpcionProducto) = remember { mutableStateOf(listaProductos[0]) }
    var queso by remember { mutableStateOf(false) }


    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Reservas DAM",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(5.dp)

        )
        Text(
            text = "Gestion de reservas de alojamiento",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 5.dp)
        )
        HorizontalDivider(
            modifier = Modifier.padding(bottom = 5.dp),
            thickness = 2.dp,
            color = DividerDefaults.color
        )
        Text(
            text = "Mis reservas (${uiState.reservas.size})",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 5.dp)
        )
        uiState.reservas.forEach { reserva ->
            Text(text = "${reserva.dondeQuedarse.alojamiento}")
            total = (cantidad * reserva.dondeQuedarse.precio).toInt()
        }
        HorizontalDivider(
            modifier = Modifier.padding(bottom = 5.dp),
            thickness = 2.dp,
            color = DividerDefaults.color
        )
        Card(
            modifier = Modifier.padding(top = 10.dp, start = 10.dp, end = 10.dp),

        ) {
            Row(
                Modifier
                    .selectableGroup()
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                listaProductos.forEach { opcion ->

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                        Row(
                            modifier = Modifier.selectable(
                                selected = (opcion == eleccProducto),
                                onClick = {
                                    eleccProducto = opcion
                                    onOpcionProducto(opcion)
                                }
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (opcion == eleccProducto),
                                onClick = {
                                    eleccProducto = opcion
                                    onOpcionProducto(opcion)
                                })
                            Text(text = opcion)
                        }
                    }

                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            OutlinedTextField(
                value = nombreCliente,
                onValueChange = { nombreCliente = it },
                label = { Text("Nombre Cliente") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            )
        }
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(

                onClick = {
                        examenViewModel.restarNumero1()
                },
                modifier = Modifier.weight(0.3f)
            ) {
                Text(
                    text = "-",
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = " cantidad = ${uiState.cantidad}",
                modifier = Modifier
                    .weight(0.3f)
                    .padding(20.dp)

            )
            Button(
                onClick = {
                    examenViewModel.sumarNumero1()
                },
                modifier = Modifier.weight(0.3f)
            ) {
                Text(
                    text = "+",
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            when (eleccProducto) {
                "Hotel" -> {
                    Column(
                        modifier = modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "balcon",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Checkbox(
                                checked = queso,
                                onCheckedChange = { queso = it }
                            )
                            total = uiState.cantidad*25
                        }

                    }
                }

                "Apartamento" -> {
                    Column(
                        modifier = modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "balcon",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Checkbox(
                                checked = queso,
                                onCheckedChange = { queso = it }
                            )
                            total = uiState.cantidad*50
                        }
                    }
                }

                else -> {
                }
            }
        }
        Text(
            text = "Precio $total ",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 100.dp)
        )
        Button(
            onClick = {
                val producto =
                    if (eleccProducto == "Hotel") {
                        Hotel(balcon = queso)
                    } else {
                        apartamento(balcon = queso)
                    }
                examenViewModel.insertarProducto(
                    Reserva(
                        producto,
                        cantidad,
                        nombreCliente,
                        total
                    )
                )
            }
        ) {
            Text(
                text = "Añadir",
                fontWeight = FontWeight.Bold
            )
        }
    }

}

@Composable
fun SingleChoiceSegmentedButton(modifier: Modifier = Modifier){
    var selectedIndex by remember { mutableStateOf(0) }
    val options = listOf<String>("Hotel","Apartamentos")
    SingleChoiceSegmentedButtonRow {
        options.forEach { index ->

            SegmentedButton(shape = SegmentedButtonDefaults.itemShape(
                    index = index.toInt(),
                    count = options.size
                ), onClick = { selectedIndex = index.toInt() },
                selected = index == selectedIndex.toString(),
                label = { Text("label") })
        }
    }
}