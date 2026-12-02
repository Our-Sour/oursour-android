package com.example.myapplication.network

import android.content.Context

object SessionManager {
    private const val PREFS_NAME = "oursour_session"

    var accessToken: String? = null
    var refreshToken: String? = null
    var usuarioActual: UsuarioDto? = null

    fun guardarSesion(context: Context, auth: AuthResponse) {
        accessToken = auth.access
        refreshToken = auth.refresh
        usuarioActual = auth.usuario

        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString("access", auth.access)
            .putString("refresh", auth.refresh)
            .putString("rol", auth.usuario.rol)
            .putString("email", auth.usuario.email)
            .apply()
    }

    fun cerrarSesion(context: Context) {
        accessToken = null
        refreshToken = null
        usuarioActual = null
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply()
    }
}