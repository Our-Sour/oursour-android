package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.OurPeach40
import com.example.myapplication.ui.theme.OurSourBackground
import com.example.myapplication.ui.theme.OurSourCard
import com.example.myapplication.ui.theme.OurSourText
import com.example.myapplication.viewmodel.PerfilViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(
    onCerrarSesionClick: () -> Unit,
    onNavigateToFavoritos: () -> Unit, // 👈 NUEVO PARÁMETRO
    viewModel: PerfilViewModel = viewModel()
) {
    val fondo = OurSourBackground
    val texto = OurSourText

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil", fontWeight = FontWeight.Bold, color = texto) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondo)
            )
        },
        containerColor = fondo
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            // CABECERA DEL USUARIO
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(80.dp).background(OurPeach40, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = "Avatar", tint = Color.White, modifier = Modifier.size(50.dp))
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(viewModel.usuarioActual.nombre, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = texto)
                Text(viewModel.usuarioActual.correo, fontSize = 14.sp, color = Color.Gray)
                Text("RUT: ${viewModel.usuarioActual.rut}", fontSize = 14.sp, color = Color.Gray)
                Text("📍 ${viewModel.usuarioActual.direccion}", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 👇 BOTÓN PARA IR A FAVORITOS
            Button(
                onClick = onNavigateToFavoritos,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OurSourCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, OurPeach40),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Favoritos", tint = OurPeach40)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Mis Recetas Favoritas", color = OurPeach40, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 👇 HISTORIAL DE PEDIDOS
            Text("Historial de Pedidos", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = texto)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(viewModel.historialPedidos) { pedido ->
                    Surface(
                        color = OurSourCard,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Pedido ${pedido.id}", color = texto, fontWeight = FontWeight.Bold)
                                Text(pedido.fecha, color = Color.Gray, fontSize = 12.sp)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("$${pedido.total}", color = OurPeach40, fontWeight = FontWeight.Bold)
                                Text(
                                    pedido.estado,
                                    color = if (pedido.estado == "Entregado") Color(0xFF2E7D32) else Color(0xFF1565C0),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // BOTÓN DE CERRAR SESIÓN
            Button(
                onClick = onCerrarSesionClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3A332E)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Salir", tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cerrar Sesión", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}