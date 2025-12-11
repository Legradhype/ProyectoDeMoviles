package com.example.proyectodemoviles.autenticacion.inicio_sesion

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyectodemoviles.navegacion.Rutas
import com.example.proyectodemoviles.presentacion.auth.InicioSesionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicioSesion(
    navController: NavController,
    viewModel: InicioSesionViewModel
) {
    val estado by viewModel.estado.collectAsState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var verPassword by remember { mutableStateOf(false) }

    // ************ NAVEGACIÓN AL DETECTAR LOGIN EXITOSO ************
    if (estado is InicioSesionViewModel.EstadoLogin.Exito) {
        val usuario = (estado as InicioSesionViewModel.EstadoLogin.Exito).usuario

        LaunchedEffect(usuario) {
            when (usuario.role) {
                "owner" -> navController.navigate(Rutas.INICIO_DUENO) { popUpTo(0) }
                "walker" -> navController.navigate(Rutas.INICIO_PASEADOR) { popUpTo(0) }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Paseo de Mascotas") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Iniciar Sesión", style = MaterialTheme.typography.headlineSmall)

            Spacer(modifier = Modifier.height(20.dp))

            // EMAIL
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(modifier = Modifier.height(15.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = if (verPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { verPassword = !verPassword }) {
                        Icon(
                            imageVector = if (verPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                            contentDescription = null
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(25.dp))

            // BOTÓN LOGIN DUEÑO
            Button(
                onClick = { viewModel.loginDueno(email, password) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ingresar como Dueño")
            }

            Spacer(modifier = Modifier.height(10.dp))

            // BOTÓN LOGIN PASEADOR
            OutlinedButton(
                onClick = { viewModel.loginPaseador(email, password) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ingresar como Paseador")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // CARGANDO
            if (estado is InicioSesionViewModel.EstadoLogin.Cargando) {
                CircularProgressIndicator()
            }

            // ERROR
            if (estado is InicioSesionViewModel.EstadoLogin.Error) {
                Text(
                    text = (estado as InicioSesionViewModel.EstadoLogin.Error).mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // IR A REGISTRO
            TextButton(onClick = { navController.navigate(Rutas.REGISTRO) }) {
                Text("¿No tienes cuenta? Registrarse")
            }
        }
    }
}
