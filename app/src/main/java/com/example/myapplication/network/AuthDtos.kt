package com.example.myapplication.network

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegistroRequest(
    val email: String,
    val password: String,
    val rut: String = "",
    val direccion: String = ""
)

data class UsuarioDto(
    val id: Int,
    val username: String,
    val email: String,
    val rol: String, // "consumidor" o "admin"
    val rut: String,
    val direccion: String
)

data class AuthResponse(
    val access: String,
    val refresh: String,
    val usuario: UsuarioDto
)