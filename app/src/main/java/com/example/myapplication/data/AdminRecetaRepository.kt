package com.example.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import kotlinx.coroutines.delay

data class RecetaAdmin(
    val id: Int,
    val titulo: String,
    val tiempo: String,
    val dificultad: String,
    val videoUrl: String? = null,
    val tipo: String = "Cóctel",
    val ingredientes: List<String> = emptyList(),
    val pasos: List<String> = emptyList(),
    val productoSugerido: String = "Our Sour Limón"
)

class AdminRecetaRepository {
    private val _recetas = mutableStateListOf(
        RecetaAdmin(
            id = 1,
            titulo = "Pisco Sour Clásico",
            tiempo = "5 min",
            dificultad = "Fácil",
            videoUrl = "https://youtu.be/ejemplo1",
            tipo = "Cóctel",
            ingredientes = listOf("60 ml Pisco", "30 ml Jugo de Limón", "20 ml Jarabe de Goma", "Hielo"),
            pasos = listOf("Enfría la coctelera.", "Agrega los ingredientes.", "Agita y sirve."),
            productoSugerido = "Our Sour Limón"
        ),
        RecetaAdmin(
            id = 2,
            titulo = "Mojito Cubano",
            tiempo = "7 min",
            dificultad = "Media",
            videoUrl = "https://youtu.be/ejemplo2",
            tipo = "Cóctel",
            ingredientes = listOf("2 oz Ron Blanco", "Menta fresca", "Lima", "Soda", "Jarabe de goma"),
            pasos = listOf("Macera la menta.", "Agrega ron y hielo.", "Completa con soda."),
            productoSugerido = "Our Sour Limón"
        ),
        RecetaAdmin(
            id = 3,
            titulo = "Maracuyá Sunrise",
            tiempo = "4 min",
            dificultad = "Fácil",
            videoUrl = null,
            tipo = "Mocktail",
            ingredientes = listOf("Maracuyá", "Jugo de naranja", "Soda", "Hielo"),
            pasos = listOf("Agrega hielo al vaso.", "Sirve maracuyá y naranja.", "Completa con soda."),
            productoSugerido = "Our Sour Maqui"
        )
    )

    // Simula GET /api/recetas/
    suspend fun obtenerRecetas(): List<RecetaAdmin> {
        delay(800)
        return _recetas
    }

    // Simula POST /api/recetas/
    suspend fun agregarReceta(
        titulo: String,
        tiempo: String,
        dificultad: String,
        videoUrl: String?,
        tipo: String = "Cóctel",
        ingredientes: List<String> = emptyList(),
        pasos: List<String> = emptyList(),
        productoSugerido: String = "Our Sour Limón"
    ) {
        delay(500)
        val nuevoId = if (_recetas.isEmpty()) 1 else _recetas.maxOf { it.id } + 1
        _recetas.add(
            RecetaAdmin(
                id = nuevoId,
                titulo = titulo,
                tiempo = tiempo,
                dificultad = dificultad,
                videoUrl = videoUrl,
                tipo = tipo,
                ingredientes = ingredientes,
                pasos = pasos,
                productoSugerido = productoSugerido
            )
        )
    }

    // Simula DELETE /api/recetas/{id}/
    suspend fun eliminarReceta(id: Int) {
        delay(500)
        _recetas.removeAll { it.id == id }
    }
}