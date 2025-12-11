package com.example.proyectodemoviles.navegacion

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.proyectodemoviles.autenticacion.inicio_sesion.PantallaInicioSesion
import com.example.proyectodemoviles.autenticacion.registro.PantallaRegistro
import com.example.proyectodemoviles.autenticacion.registro.RegistroViewModel
import com.example.proyectodemoviles.presentacion.auth.InicioSesionViewModel
import com.example.proyectodemoviles.utilidades.ViewModelFactory
import com.example.proyectodemoviles.datos.Proveedores
import com.example.proyectodemoviles.dueno.inicio.PantallaInicioDueno
import com.example.proyectodemoviles.dueno.mascotas.*
import com.example.proyectodemoviles.dueno.paseos.*
import com.example.proyectodemoviles.dueno.paseos.DetallePaseadorScreen
import com.example.proyectodemoviles.dueno.paseos.DetallePaseadorViewModel
import com.example.proyectodemoviles.dueno.paseos.FotosPaseoScreen
import com.example.proyectodemoviles.dueno.paseos.FotosPaseoViewModel
import com.example.proyectodemoviles.dueno.paseos.PaseadoresCercanosScreen
import com.example.proyectodemoviles.dueno.paseos.PaseadoresViewModel
import com.example.proyectodemoviles.dueno.paseos.ReviewPaseoScreen
import com.example.proyectodemoviles.dueno.paseos.ReviewPaseoViewModel

@Composable
fun AppNavegacion() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.LOGIN
    ) {

        composable(Rutas.LOGIN) {
            val context = LocalContext.current
            val repo = Proveedores.provideAuthRepositorio(context)

            val vm: InicioSesionViewModel = viewModel(
                factory = ViewModelFactory { InicioSesionViewModel(repo) }
            )

            PantallaInicioSesion(navController, vm)
        }

        composable(Rutas.REGISTRO) {
            val context = LocalContext.current
            val repo = Proveedores.provideAuthRepositorio(context)

            val vm: RegistroViewModel = viewModel(
                factory = ViewModelFactory { RegistroViewModel(repo) }
            )

            PantallaRegistro(navController, vm)
        }

        composable(Rutas.INICIO_PASEADOR) {
            Text("Pantalla Inicio Paseador")
        }

        composable(Rutas.INICIO_DUENO) {
            PantallaInicioDueno(navController)
        }


        composable(Rutas.LISTA_MASCOTAS) {
            val context = LocalContext.current
            val repo = Proveedores.provideMascotaRepositorio(context)

            val vm: MascotasViewModel = viewModel(
                factory = ViewModelFactory { MascotasViewModel(repo) }
            )

            ListaMascotasScreen(navController, vm)
        }

        composable(Rutas.AGREGAR_MASCOTA) {
            val context = LocalContext.current
            val repo = Proveedores.provideMascotaRepositorio(context)

            val vm: MascotasViewModel = viewModel(
                factory = ViewModelFactory { MascotasViewModel(repo) }
            )

            AgregarMascotaScreen(navController, vm)
        }

        composable("editar_mascota/{id}") { backStackEntry ->

            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()

            val context = LocalContext.current
            val repo = Proveedores.provideMascotaRepositorio(context)
            val vm: MascotasViewModel = viewModel(
                factory = ViewModelFactory { MascotasViewModel(repo) }
            )

            val estado = vm.estado.collectAsState()

            // Asegurar que la lista se cargue al abrir esta pantalla
            LaunchedEffect(Unit) {
                vm.cargarMascotas()
            }

            when (val st = estado.value) {

                is EstadoMascotas.Cargando -> {
                    CircularProgressIndicator()
                }

                is EstadoMascotas.Error -> {
                    Text("Error cargando mascota")
                }

                is EstadoMascotas.Exito -> {

                    val mascota = st.lista.find { it.id == id }

                    if (mascota != null) {
                        EditarMascotaScreen(
                            navController = navController,
                            mascota = mascota,
                            viewModel = vm
                        )
                    } else {
                        Text("Mascota no encontrada")
                    }
                }
            }
        }



        composable("subir_foto_mascota/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")?.toInt() ?: 0
            val context = LocalContext.current
            val repo = Proveedores.provideMascotaRepositorio(context)

            val vm: MascotasViewModel = viewModel(
                factory = ViewModelFactory { MascotasViewModel(repo) }
            )

            SubirFotoMascotaScreen(navController, id, vm)
        }

        composable(Rutas.LISTA_PASEOS_DUENO) {
            val context = LocalContext.current
            val repo = Proveedores.providePaseoRepositorio(context)

            val vm: PaseosViewModel = viewModel(
                factory = ViewModelFactory { PaseosViewModel(repo) }
            )

            ListaPaseosScreen(navController, vm)
        }

        composable("detalle_paseo/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            val context = LocalContext.current
            val repo = Proveedores.providePaseoRepositorio(context)

            val vm: DetallePaseoViewModel = viewModel(
                factory = ViewModelFactory { DetallePaseoViewModel(repo) }
            )

            DetallePaseoScreen(navController, vm, id)
        }

        composable("fotos_paseo/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            val context = LocalContext.current
            val repo = Proveedores.providePaseoRepositorio(context)

            val vm: FotosPaseoViewModel = viewModel(
                factory = ViewModelFactory { FotosPaseoViewModel(repo) }
            )

            FotosPaseoScreen(navController, vm, id)
        }

        composable("review_paseo/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            val context = LocalContext.current
            val repo = Proveedores.providePaseoRepositorio(context)

            val vm: ReviewPaseoViewModel = viewModel(
                factory = ViewModelFactory { ReviewPaseoViewModel(repo) }
            )

            ReviewPaseoScreen(navController, vm, id)
        }

        composable("paseadores_cercanos") {
            val context = LocalContext.current

            val vm: PaseadoresViewModel = viewModel(
                factory = ViewModelFactory {
                    PaseadoresViewModel(Proveedores.providePaseadorRepositorio(context))
                }
            )

            PaseadoresCercanosScreen(navController, vm)
        }

        composable("detalle_paseador/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            val context = LocalContext.current

            val vm: DetallePaseadorViewModel = viewModel(
                factory = ViewModelFactory {
                    DetallePaseadorViewModel(Proveedores.providePaseadorRepositorio(context))
                }
            )

            DetallePaseadorScreen(navController, vm, id)
        }
    }
}
