package com.example.myapplication.network

import com.google.gson.annotations.SerializedName

data class IngredienteDto(
    val id: Int,
    val nombre: String,
    val categoria: String = "",
    @SerializedName("imagen_url") val imagenUrl: String? = null
)

data class ProductoDto(
    val id: Int,
    val nombre: String,
    val descripcion: String = "",
    val precio: Int,
    val stock: Int = 0,
    @SerializedName("imagen_principal") val imagenPrincipal: String? = null,
    val activo: Boolean = true
)

data class RecetaDto(
    val id: Int,
    val titulo: String,
    val tipo: String = "Cóctel",
    val tiempo: String = "5 min",
    val dificultad: String = "Fácil",
    @SerializedName("imagen_portada_url") val imagenPortadaUrl: String? = null,
    @SerializedName("video_url") val videoUrl: String? = null,
    @SerializedName("color_fondo") val colorFondo: Long? = null,
    @SerializedName("ingredientes_texto") val ingredientesTexto: String = "",
    val pasos: List<String> = emptyList(),
    val ingredientes: List<Int> = emptyList(),
    @SerializedName("ingredientes_info") val ingredientesInfo: List<IngredienteDto> = emptyList(),
    @SerializedName("productos_sugeridos") val productosSugeridos: List<Int> = emptyList(),
    @SerializedName("productos_sugeridos_detalle") val productosSugeridosDetalle: List<ProductoDto> = emptyList()
)

