package com.example.proyectodemoviles.dueno.mascotas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.proyectodemoviles.datos.modelos.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaMascotasScreen(
    navController: NavController,
    viewModel: MascotasViewModel
) {
    val estado by viewModel.estado.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Mis Mascotas") })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("agregar_mascota") }
            ) {
                Icon(Icons.Filled.Pets, contentDescription = "Agregar Mascota")
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (estado) {

                is EstadoMascotas.Cargando -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is EstadoMascotas.Error -> {
                    Text(
                        text = (estado as EstadoMascotas.Error).mensaje,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoMascotas.Exito -> {
                    val lista = (estado as EstadoMascotas.Exito).lista

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(lista) { mascota ->
                            MascotaCard(
                                mascota = mascota,
                                navController = navController,
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MascotaCard(
    mascota: Mascota,
    navController: NavController,
    viewModel: MascotasViewModel
) {
    val nombre = mascota.name
    val especie = mascota.species
    val notas = mascota.notes ?: "Sin notas"
    val foto = mascota.photoUrl

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                AsyncImage(
                    model = foto,
                    contentDescription = nombre,
                    modifier = Modifier.size(64.dp)
                )

                Column {
                    Text(nombre, style = MaterialTheme.typography.titleMedium)
                    Text(especie, style = MaterialTheme.typography.bodyMedium)
                    Text(notas, style = MaterialTheme.typography.bodySmall)
                }
            }

            Row {

                IconButton(
                    onClick = { navController.navigate("editar_mascota/${mascota.id}") }
                ) {
                    Icon(Icons.Filled.Edit, contentDescription = "Editar mascota")
                }

                IconButton(
                    onClick = { viewModel.eliminarMascota(mascota.id) }
                ) {
                    Icon(Icons.Filled.Delete, contentDescription = "Eliminar mascota")
                }

                IconButton(
                    onClick = { navController.navigate("subir_foto_mascota/${mascota.id}") }
                ) {
                    Icon(Icons.Filled.CameraAlt, contentDescription = "Subir foto mascota")
                }
            }
        }
    }
}
