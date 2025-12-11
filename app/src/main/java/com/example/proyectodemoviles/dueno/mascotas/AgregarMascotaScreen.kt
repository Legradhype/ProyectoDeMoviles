package com.example.proyectodemoviles.dueno.mascotas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarMascotaScreen(
    navController: NavController,
    viewModel: MascotasViewModel
) {
    var nombre by remember { mutableStateOf("") }
    var especie by remember { mutableStateOf("") }    // CAMBIO: antes era tipo
    var notas by remember { mutableStateOf("") }

    val accion by viewModel.accion.collectAsState()

    LaunchedEffect(accion) {
        if (accion is ResultadoAccionMascota.Exito) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Agregar Mascota") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre de la mascota") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = especie,
                onValueChange = { especie = it },
                label = { Text("Especie (perro, gato, etc.)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (nombre.isNotBlank() && especie.isNotBlank()) {
                        viewModel.agregarMascota(nombre, especie, notas)
                    }
                }
            ) {
                Text("Guardar Mascota")
            }

            if (accion is ResultadoAccionMascota.Error) {
                Text(
                    text = (accion as ResultadoAccionMascota.Error).mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
