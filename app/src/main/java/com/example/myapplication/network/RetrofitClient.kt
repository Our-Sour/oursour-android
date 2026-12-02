package com.example.myapplication.network
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // 10.0.2.2 apunta al 127.0.0.1 de tu PC desde el Emulador de Android.
    // Si usas celular físico por Wi-Fi, cámbialo por la IP local de tu PC (ej. "http://192.168.1.50:8000/api/")
    private const val BASE_URL = "http://10.0.2.2:8000/api/"

    val api: OurSourApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OurSourApiService::class.java)
    }
}