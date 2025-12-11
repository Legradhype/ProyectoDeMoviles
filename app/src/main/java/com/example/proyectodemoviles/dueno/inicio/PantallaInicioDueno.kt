package com.example.proyectodemoviles.dueno.inicio


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyectodemoviles.navegacion.Rutas
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicioDueno(
    navController: NavController,
    nombreUsuario: String = "Usuario"
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Inicio - Dueño") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .padding(padding),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Bienvenido, $nombreUsuario",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(30.dp))

            // ========= Botón Mis Mascotas =========
            Button(
                onClick = {
                    navController.navigate("lista_mascotas")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mis Mascotas")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ========= Botón Paseos =========
            Button(
                onClick = {
                    navController.navigate("lista_paseos")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Paseos")
            }

            Spacer(modifier = Modifier.height(40.dp))

            // ========= Cerrar sesión =========
            OutlinedButton(
                onClick = {
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(0)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}
