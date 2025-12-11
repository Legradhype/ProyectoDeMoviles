package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.proyectodemoviles.datos.modelos.FotoPaseo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FotosPaseoScreen(
    navController: NavController,
    viewModel: FotosPaseoViewModel,
    paseoId: Int
) {
    val estado by viewModel.estado.collectAsState()

    LaunchedEffect(paseoId) {
        viewModel.cargarFotos(paseoId)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Fotos del Paseo") }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (estado) {

                EstadoFotosPaseo.Cargando -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }

                is EstadoFotosPaseo.Error -> {
                    Text(
                        text = (estado as EstadoFotosPaseo.Error).mensaje,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoFotosPaseo.Exito -> {
                    val fotos = (estado as EstadoFotosPaseo.Exito).fotos
                    if (fotos.isEmpty()) {
                        Text(
                            text = "No hay fotos para este paseo.",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        GridFotos(fotos)
                    }
                }
            }
        }
    }
}

@Composable
fun GridFotos(fotos: List<FotoPaseo>) {

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 120.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(fotos) { foto ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                AsyncImage(
                    model = foto.url,
                    contentDescription = "Foto del paseo",
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
