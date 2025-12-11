import com.example.proyectodemoviles.datos.modelos.LoginResponse


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectodemoviles.datos.repositorios.AuthRepositorio
import com.example.proyectodemoviles.utilidades.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EstadoLogin {
    object Idle : EstadoLogin()
    object Cargando : EstadoLogin()
    data class Exito(val usuario: LoginResponse) : EstadoLogin()
    data class Error(val mensaje: String) : EstadoLogin()
}

class LoginViewModel(
    private val repo: AuthRepositorio
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoLogin>(EstadoLogin.Idle)
    val estado: StateFlow<EstadoLogin> = _estado

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _estado.value = EstadoLogin.Error("Debe completar todos los campos")
            return
        }

        _estado.value = EstadoLogin.Cargando

        viewModelScope.launch {
            when (val r = repo.loginDueno(email, password)) {
                is Resultado.Exito -> {
                    _estado.value = EstadoLogin.Exito(r.data)
                }
                is Resultado.Error -> {
                    _estado.value = EstadoLogin.Error(r.mensaje)
                }
            }
        }
    }
}
