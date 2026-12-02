package com.example.myapplication.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.network.LoginRequest
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.SessionManager
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    var mail by mutableStateOf("")
        private set
    var pass by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set
    var errorMensaje by mutableStateOf<String?>(null)
        private set

    fun cambiarMail(nuevoMail: String) {
        mail = nuevoMail
        errorMensaje = null
    }

    fun cambiarPass(nuevoPass: String) {
        pass = nuevoPass
        errorMensaje = null
    }

    fun iniciarSesion(context: Context, onSuccess: (rol: String) -> Unit) {
        val correoLimpio = mail.trim()
        if (correoLimpio.isBlank() || pass.isBlank()) {
            errorMensaje = "Debes ingresar correo y contraseña."
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMensaje = null
            try {
                val response = RetrofitClient.api.login(
                    LoginRequest(email = correoLimpio, password = pass)
                )
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    SessionManager.guardarSesion(context, body)
                    onSuccess(body.usuario.rol)
                } else {
                    errorMensaje = if (response.code() == 401) {
                        "Correo o contraseña incorrectos."
                    } else {
                        "Error del servidor (${response.code()})."
                    }
                }
            } catch (e: Exception) {
                errorMensaje = "No se pudo conectar con el servidor. Verifica que Django esté encendido."
            } finally {
                isLoading = false
            }
        }
    }
}


/*
package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Usuario

class LoginViewModel : ViewModel() {

    // Los dos usuarios permitidos
    private val usuarioAdmin = Usuario(mail = "admin", pass = "123")
    private val usuarioConsumidor = Usuario(mail = "user", pass = "123")

    var mail by mutableStateOf("")
        private set

    var pass by mutableStateOf("")
        private set

    fun cambiarMail(nuevoMail: String) {
        mail = nuevoMail
    }

    fun cambiarPass(nuevaPass: String) {
        pass = nuevaPass
    }

    // 👇 Esta función es la que el MainActivity está esperando
    fun obtenerRol(): String? {
        if (mail == usuarioAdmin.mail && pass == usuarioAdmin.pass) {
            return "admin"
        }
        if (mail == usuarioConsumidor.mail && pass == usuarioConsumidor.pass) {
            return "consumidor"
        }
        return null // Si no coincide, no entra
    }
}

 */