package com.example.proyectodemoviles.dueno.paseos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewPaseoScreen(
    navController: NavController,
    viewModel: ReviewPaseoViewModel,
    paseoId: Int
) {
    val estado by viewModel.estado.collectAsState()

    var rating by remember { mutableStateOf(5) }
    var comentario by remember { mutableStateOf("") }

    // Volver atrás cuando el review se envió con éxito
    if (estado is EstadoReview.Exito) {
        LaunchedEffect(Unit) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Dejar Review") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Calificación (1 a 5):")

            RatingSelector(
                rating = rating,
                onRatingSelected = { rating = it }
            )

            OutlinedTextField(
                value = comentario,
                onValueChange = { comentario = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Comentario") },
                minLines = 3
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    viewModel.enviarReview(
                        id = paseoId,
                        rating = rating,
                        comentario = comentario
                    )
                },
                enabled = estado !is EstadoReview.Enviando
            ) {
                if (estado is EstadoReview.Enviando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Enviar Review")
                }
            }

            if (estado is EstadoReview.Error) {
                Text(
                    text = (estado as EstadoReview.Error).mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }

}
@Composable
fun RatingSelector(
    rating: Int,
    onRatingSelected: (Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        (1..5).forEach { num ->
            FilledTonalButton(
                onClick = { onRatingSelected(num) },
                colors = if (rating == num)
                    ButtonDefaults.filledTonalButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                else
                    ButtonDefaults.filledTonalButtonColors()
            ) {
                Text(num.toString())
            }
        }
    }
}

