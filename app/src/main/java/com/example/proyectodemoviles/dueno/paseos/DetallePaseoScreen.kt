package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.proyectodemoviles.datos.modelos.Paseo
import com.example.proyectodemoviles.dueno.paseos.EstadoDetallePaseo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePaseoScreen(
    navController: NavController,
    viewModel: DetallePaseoViewModel,
    paseoId: Int
) {
    LaunchedEffect(Unit) {
        viewModel.cargarDetalle(paseoId)
    }

    val estado by viewModel.estado.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Detalle del Paseo") })
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            when (estado) {

                EstadoDetallePaseo.Cargando -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is EstadoDetallePaseo.Error -> {
                    Text(
                        text = (estado as EstadoDetallePaseo.Error).mensaje,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoDetallePaseo.Exito -> {
                    val paseo = (estado as EstadoDetallePaseo.Exito).paseo
                    ContenidoDetallePaseo(navController, paseo)
                }
            }
        }
    }
}

@Composable
fun ContenidoDetallePaseo(
    navController: NavController,
    paseo: Paseo
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // FOTO DE MASCOTA
        AsyncImage(
            model = paseo.pet.photoUrl ?: "",
            contentDescription = paseo.pet.name,
            modifier = Modifier.size(120.dp)
        )

        Text("Mascota: ${paseo.pet.name}", style = MaterialTheme.typography.titleMedium)
        Text("Fecha: ${paseo.scheduled_at}")
        Text("Duración: ${paseo.duration_minutes} minutos")
        Text("Notas: ${paseo.notes ?: "Sin notas"}")

        Text(
            text = "Estado: ${paseo.status.uppercase()}",
            color = obtenerColorEstado(paseo.status),
            style = MaterialTheme.typography.titleMedium
        )

        Divider()

        // VER FOTOS DEL PASEO
        Button(
            onClick = { navController.navigate("fotos_paseo/${paseo.id}") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Filled.CameraAlt, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Ver fotos del paseo")
        }

        // DEJAR REVIEW (solo si ya terminó)
        Button(
            onClick = { navController.navigate("review_paseo/${paseo.id}") },
            modifier = Modifier.fillMaxWidth(),
            enabled = paseo.status == "finished"
        ) {
            Icon(Icons.Filled.Star, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Dejar calificación")
        }
    }
}



