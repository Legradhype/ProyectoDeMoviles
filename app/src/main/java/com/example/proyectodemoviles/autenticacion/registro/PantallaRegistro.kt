package com.example.proyectodemoviles.autenticacion.registro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyectodemoviles.navegacion.Rutas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(
    navController: NavController,
    viewModel: RegistroViewModel
) {
    val estado by viewModel.estado.collectAsState()

    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var mostrarPass by remember { mutableStateOf(false) }

    // CUANDO EL REGISTRO ES EXITOSO
    if (estado is EstadoRegistro.Exito) {
        LaunchedEffect(Unit) {
            navController.navigate(Rutas.LOGIN) {
                popUpTo(Rutas.REGISTRO) { inclusive = true }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Crear Cuenta") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre completo") }
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Correo") }
            )

            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Contraseña") },
                visualTransformation =
                    if (mostrarPass) VisualTransformation.None
                    else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { mostrarPass = !mostrarPass }) {
                        Icon(
                            imageVector = if (mostrarPass) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null
                        )
                    }
                }
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { viewModel.registrar(nombre, email, pass) }
            ) {
                if (estado is EstadoRegistro.Cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Registrarse")
                }
            }

            if (estado is EstadoRegistro.Error) {
                Text(
                    text = (estado as EstadoRegistro.Error).mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }

            TextButton(onClick = { navController.navigate(Rutas.LOGIN) }) {
                Text("Ya tengo una cuenta")
            }
        }
    }
}
