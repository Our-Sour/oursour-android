package com.example.myapplication.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface OurSourApiService {
    // Autenticación (OS-41)
    @POST("auth/login/")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/registro/")
    suspend fun registro(@Body request: RegistroRequest): Response<AuthResponse>

    // Catálogo y Recetas (OS-42)
    @GET("productos/")
    suspend fun obtenerProductos(): Response<List<ProductoDto>>

    @GET("ingredientes/")
    suspend fun obtenerIngredientes(): Response<List<IngredienteDto>>

    @GET("recetas/")
    suspend fun obtenerRecetas(
        @Query("ingredientes") ingredientesIds: String? = null
    ): Response<List<RecetaDto>>
}