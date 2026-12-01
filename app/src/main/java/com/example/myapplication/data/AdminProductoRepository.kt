package com.example.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import kotlinx.coroutines.delay

data class ProductoAdmin(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val stock: Int,
    val fechaCreacion: String,
    val imagenesUrl: List<String> = emptyList() // 👈 Lista de fotos
)

class AdminProductoRepository {
    private val _productos = mutableStateListOf(
        ProductoAdmin(1, "Our Sour Limón", "Mix cítrico para cócteles", 5990, 50, "01/11/2026"),
        ProductoAdmin(2, "Our Sour Merkén", "Toque ahumado y picante", 5990, 30, "02/11/2026"),
        ProductoAdmin(3, "Our Sour Maqui", "Mix frutal premium", 5990, 40, "03/11/2026")
    )
    val productos: List<ProductoAdmin> get() = _productos

    suspend fun obtenerProductos(): List<ProductoAdmin> {
        delay(800)
        return _productos
    }

    // 👇 CAMBIO: Ahora recibe stock y la lista de URLs
    suspend fun agregarProducto(nombre: String, descripcion: String, precio: Int, stock: Int, imagenesUrl: List<String>) {
        delay(500)
        val nuevoId = if (_productos.isEmpty()) 1 else _productos.maxOf { it.id } + 1
        _productos.add(
            ProductoAdmin(
                id = nuevoId,
                nombre = nombre,
                descripcion = descripcion,
                precio = precio,
                stock = stock, // 👈 Usamos el stock real
                fechaCreacion = "07/11/2026",
                imagenesUrl = imagenesUrl // 👈 Usamos la lista
            )
        )
    }

    suspend fun actualizarProducto(producto: ProductoAdmin) {
        delay(500)
        val index = _productos.indexOfFirst { it.id == producto.id }
        if (index != -1) {
            _productos[index] = producto
        }
    }

    suspend fun eliminarProducto(id: Int) {
        delay(500)
        _productos.removeAll { it.id == id }
    }
}