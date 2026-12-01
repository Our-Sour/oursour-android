package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel

data class UsuarioPerfil(
    val nombre: String,
    val correo: String,
    val rut: String, // 👈 Agregamos RUT
    val direccion: String, // 👈 Agregamos Dirección
    val rol: String
)

// 👇 Modelo para el historial de pedidos del cliente
data class PedidoCliente(
    val id: String,
    val fecha: String,
    val total: Int,
    val estado: String
)

class PerfilViewModel : ViewModel() {
    // Simulamos los datos del usuario logueado
    val usuarioActual = UsuarioPerfil(
        nombre = "Arnoldo Ramos",
        correo = "arnoldo@oursour.cl",
        rut = "12.345.678-9",
        direccion = "Av. Providencia 1234, Depto 501",
        rol = "Consumidor"
    )

    // 👇 Simulamos el historial de pedidos del cliente
    val historialPedidos = listOf(
        PedidoCliente("#1001", "Hoy, 14:30", 15980, "En preparación"),
        PedidoCliente("#0998", "12/Nov/2026", 8990, "Entregado")
    )
}