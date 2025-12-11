package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaseadoresCercanosScreen(
    navController: NavController,
    viewModel: PaseadoresViewModel
) {

    val estado by viewModel.estado.collectAsState()

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Paseadores Cercanos") }) }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            when (estado) {

                EstadoPaseadores.Cargando -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )

                is EstadoPaseadores.Error -> {
                    Text(
                        text = (estado as EstadoPaseadores.Error).mensaje,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is EstadoPaseadores.Exito -> {

                    val lista = (estado as EstadoPaseadores.Exito).lista

                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        items(lista.size) { i ->

                            val paseador = lista[i]

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        navController.navigate("detalle_paseador/${paseador.id}")
                                    }
                            ) {

                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {

                                    AsyncImage(
                                        model = paseador.photoUrl ?: "",
                                        contentDescription = paseador.name,
                                        modifier = Modifier.size(56.dp)
                                    )

                                    Column {
                                        Text(paseador.name, style = MaterialTheme.typography.titleMedium)
                                        Text("Precio/hora: ${paseador.extras?.price_hour ?: "N/A"}")
                                        Text("Rating: ${paseador.extras?.rating_summary ?: "N/A"}")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
