package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.network.IngredienteDto
import com.example.myapplication.network.ProductoDto
import com.example.myapplication.network.RecetaDto
import com.example.myapplication.network.RetrofitClient
import kotlinx.coroutines.launch

class CatalogoViewModel : ViewModel() {

    var productos by mutableStateOf<List<ProductoDto>>(emptyList())
        private set

    var ingredientes by mutableStateOf<List<IngredienteDto>>(emptyList())
        private set

    var recetas by mutableStateOf<List<RecetaDto>>(emptyList())
        private set

    var ingredientesSeleccionados by mutableStateOf<Set<Int>>(emptySet())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMensaje by mutableStateOf<String?>(null)
        private set

    init {
        cargarCatalogoCompleto()
    }

    fun cargarCatalogoCompleto() {
        viewModelScope.launch {
            isLoading = true
            errorMensaje = null
            try {
                val resProductos = RetrofitClient.api.obtenerProductos()
                val resIngredientes = RetrofitClient.api.obtenerIngredientes()
                val resRecetas = RetrofitClient.api.obtenerRecetas()

                if (resProductos.isSuccessful) {
                    productos = resProductos.body().orEmpty()
                }
                if (resIngredientes.isSuccessful) {
                    ingredientes = resIngredientes.body().orEmpty()
                }
                if (resRecetas.isSuccessful) {
                    recetas = resRecetas.body().orEmpty()
                }
            } catch (e: Exception) {
                errorMensaje = "No se pudo cargar el catálogo desde el servidor."
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleIngrediente(ingredienteId: Int) {
        val actual = ingredientesSeleccionados.toMutableSet()
        if (actual.contains(ingredienteId)) {
            actual.remove(ingredienteId)
        } else {
            actual.add(ingredienteId)
        }
        ingredientesSeleccionados = actual
        filtrarRecetas()
    }

    private fun filtrarRecetas() {
        viewModelScope.launch {
            try {
                val filtro = if (ingredientesSeleccionados.isEmpty()) {
                    null
                } else {
                    ingredientesSeleccionados.joinToString(",")
                }
                val response = RetrofitClient.api.obtenerRecetas(filtro)
                if (response.isSuccessful) {
                    recetas = response.body().orEmpty()
                }
            } catch (e: Exception) {
                errorMensaje = "Error al filtrar recetas."
            }
        }
    }
}