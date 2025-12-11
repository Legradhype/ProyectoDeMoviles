package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.proyectodemoviles.datos.modelos.Paseo

// -----------------------------
// ESTADO DEL VIEWMODEL
// -----------------------------
sealed class EstadoPaseos {
    object Cargando : EstadoPaseos()
    data class Error(val mensaje: String) : EstadoPaseos()
    data class Exito(
        val paseos: List<Paseo>
    ) : EstadoPaseos()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaPaseosScreen(
    navController: NavController,
    viewModel: PaseosViewModel
) {
    val estado by viewModel.estado.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mis Paseos") }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (estado) {

                EstadoPaseos.Cargando -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoPaseos.Error -> {
                    Text(
                        text = (estado as EstadoPaseos.Error).mensaje,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoPaseos.Exito -> {

                    val lista = (estado as EstadoPaseos.Exito).paseos

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(22.dp)
                    ) {

                        items(lista) { paseo ->

                            PaseoCard(
                                paseo = paseo,
                                onClick = {
                                    navController.navigate("detalle_paseo/${paseo.id}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PaseoCard(
    paseo: Paseo,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = paseo.pet.photoUrl ?: "",
                    contentDescription = paseo.pet.name,
                    modifier = Modifier.size(64.dp)
                )

                Column {
                    Text("Mascota: ${paseo.pet.name}")
                    Text("Fecha: ${paseo.scheduled_at}")
                    Text("Duración: ${paseo.duration_minutes} min")
                    Text(
                        text = "Estado: ${paseo.status}",
                        color = obtenerColorEstado(paseo.status),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Icon(Icons.Default.Pets, contentDescription = null)
        }
    }
}

@Composable
fun obtenerColorEstado(estado: String): androidx.compose.ui.graphics.Color {
    return when (estado.lowercase()) {
        "pending" -> MaterialTheme.colorScheme.primary
        "accepted" -> MaterialTheme.colorScheme.secondary
        "in_progress" -> MaterialTheme.colorScheme.tertiary
        "finished" -> MaterialTheme.colorScheme.onSurface
        "rejected" -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline
    }
}
