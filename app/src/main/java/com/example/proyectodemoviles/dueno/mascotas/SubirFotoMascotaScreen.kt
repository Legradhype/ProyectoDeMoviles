package com.example.proyectodemoviles.dueno.mascotas

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubirFotoMascotaScreen(
    navController: NavController,
    mascotaId: Int,
    viewModel: MascotasViewModel
) {
    var imagenUri by remember { mutableStateOf<Uri?>(null) }

    // Selector de imágenes
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        imagenUri = uri
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Subir Foto") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (imagenUri == null) {
                Text("No seleccionaste ninguna imagen")
            } else {
                AsyncImage(
                    model = imagenUri,
                    contentDescription = "Vista previa",
                    modifier = Modifier.size(250.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Elegir imagen")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (imagenUri != null) {
                        viewModel.subirFoto(mascotaId, imagenUri!!, navController.context)
                        navController.popBackStack() // regresar
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = imagenUri != null
            ) {
                Text("Subir foto")
            }
        }
    }
}
