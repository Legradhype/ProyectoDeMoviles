package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyectodemoviles.datos.modelos.CrearPaseoRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePaseadorScreen(
    navController: NavController,
    viewModel: DetallePaseadorViewModel,
    paseadorId: Int
) {

    val estado by viewModel.detalle.collectAsState()
    val crear by viewModel.crearPaseo.collectAsState()

    var fecha by remember { mutableStateOf("") }
    var duracion by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }
    var mascota by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.cargar(paseadorId)
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Paseador") }) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            when (estado) {

                EstadoDetallePaseador.Cargando ->
                    CircularProgressIndicator()

                is EstadoDetallePaseador.Error ->
                    Text((estado as EstadoDetallePaseador.Error).mensaje)

                is EstadoDetallePaseador.Exito -> {

                    val p = (estado as EstadoDetallePaseador.Exito).paseador

                    // FOTO
                    AsyncImage(
                        model = p.photoUrl ?: "",
                        contentDescription = p.name,
                        modifier = Modifier.size(120.dp)
                    )

                    // DATOS DEL PASEADOR
                    Text(p.name, style = MaterialTheme.typography.titleLarge)
                    Text("Precio por hora: ${p.extras.price_hour}")
                    Text("Rating: ${p.extras.rating_summary ?: "N/A"}")

                    Divider()

                    // FORMULARIO
                    OutlinedTextField(
                        value = mascota,
                        onValueChange = { mascota = it },
                        label = { Text("ID Mascota") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = direccion,
                        onValueChange = { direccion = it },
                        label = { Text("ID Dirección") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = fecha,
                        onValueChange = { fecha = it },
                        label = { Text("Fecha (YYYY-MM-DD HH:mm)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = duracion,
                        onValueChange = { duracion = it },
                        label = { Text("Duración (min)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = notas,
                        onValueChange = { notas = it },
                        label = { Text("Notas") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    // BOTÓN CREAR PASEO
                    Button(
                        onClick = {

                            val petId = mascota.toIntOrNull() ?: 0
                            val dirId = direccion.toIntOrNull() ?: 0
                            val duracionInt = duracion.toIntOrNull() ?: 0

                            viewModel.crearPaseo(
                                CrearPaseoRequest(
                                    walker_id = paseadorId,
                                    pet_id = petId,
                                    scheduled_at = fecha,
                                    duration_minutes = duracionInt,
                                    user_address_id = dirId,
                                    notes = notas
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        if (crear is EstadoCrearPaseo.Cargando)
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        else
                            Text("Solicitar Paseo")
                    }

                    if (crear is EstadoCrearPaseo.Error)
                        Text(
                            text = (crear as EstadoCrearPaseo.Error).mensaje,
                            color = MaterialTheme.colorScheme.error
                        )

                    if (crear is EstadoCrearPaseo.Exito)
                        Text("Paseo creado exitosamente!")
                }
            }
        }
    }
}
