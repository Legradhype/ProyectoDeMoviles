package com.example.proyectodemoviles.dueno.mascotas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyectodemoviles.datos.modelos.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarMascotaScreen(
    navController: NavController,
    mascota: Mascota,
    viewModel: MascotasViewModel
) {
    var nombre by remember { mutableStateOf(mascota.name ?: "") }
    var tipo by remember { mutableStateOf(mascota.species ?: "") }
    var notas by remember { mutableStateOf(mascota.notes ?: "") }

    val estadoAccion by viewModel.accion.collectAsState()

    LaunchedEffect(estadoAccion) {
        if (estadoAccion is ResultadoAccionMascota.Exito) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Editar Mascota") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(15.dp))

            OutlinedTextField(
                value = tipo,
                onValueChange = { tipo = it },
                label = { Text("Especie (perro, gato, etc.)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(15.dp))

            OutlinedTextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    if (nombre.isNotBlank() && tipo.isNotBlank()) {
                        viewModel.editarMascota(
                            mascota.id,
                            nombre,
                            tipo,
                            notas
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Cambios")
            }

            if (estadoAccion is ResultadoAccionMascota.Error) {
                Text(
                    text = (estadoAccion as ResultadoAccionMascota.Error).mensaje,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}
