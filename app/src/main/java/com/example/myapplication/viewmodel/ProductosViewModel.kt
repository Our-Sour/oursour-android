package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myapplication.data.ProductoRepository

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Int,
    val imagenUrl: String? = null,
    val descripcion: String = ""
)

class ProductosViewModel : ViewModel() {
    private val repository = ProductoRepository()
    val productos = repository.listaProductos
}