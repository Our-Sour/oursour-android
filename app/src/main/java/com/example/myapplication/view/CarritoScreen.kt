package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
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
import com.example.myapplication.viewmodel.CarritoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarritoScreen(
    onVolverClick: () -> Unit, // 👈 Agregamos esto para poder volver
    viewModel: CarritoViewModel = viewModel(),
    onPedidoConfirmado: () -> Unit, // 👈 Agrega esto

) {
    val fondo = OurSourBackground
    val texto = OurSourText

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Carro", fontWeight = FontWeight.Bold, color = texto) },
                navigationIcon = {
                    TextButton(onClick = onVolverClick) {
                        Text("← Volver", color = OurPeach40, fontSize = 16.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondo)
            )
        },
        containerColor = fondo
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            // Si el carrito está vacío
            if (viewModel.itemsCarrito.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Tu carro está vacío", color = texto, fontSize = 18.sp)
                }
            } else {
                // Lista de productos
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(viewModel.itemsCarrito) { item ->
                        Surface(
                            color = OurSourCard, // 👈 Fondo crema en lugar de gris oscuro
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.nombre, color = texto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text("$${item.precio} c/u", color = Color.Gray, fontSize = 13.sp)
                                }

                                // 👇 Controles de cantidad (+ y -)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { viewModel.disminuirCantidad(item.id) },
                                        modifier = Modifier.size(28.dp).background(fondo, RoundedCornerShape(8.dp))
                                    ) {
                                        Icon(Icons.Default.Remove, contentDescription = "Menos", tint = OurPeach40, modifier = Modifier.size(16.dp))
                                    }

                                    Text(
                                        text = "${item.cantidad}",
                                        color = texto,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 12.dp)
                                    )

                                    IconButton(
                                        onClick = { viewModel.aumentarCantidad(item.id) },
                                        modifier = Modifier.size(28.dp).background(fondo, RoundedCornerShape(8.dp))
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = "Más", tint = OurPeach40, modifier = Modifier.size(16.dp))
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text("$${item.precio * item.cantidad}", color = OurPeach40, fontWeight = FontWeight.Bold, fontSize = 16.sp)

                                // Botón para eliminar
                                IconButton(onClick = { viewModel.eliminarProducto(item.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red)
                                }
                            }
                        }
                    }
                }

                // Panel de Totales
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f), modifier = Modifier.padding(vertical = 16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Subtotal", color = Color.Gray, fontSize = 14.sp)
                    Text("$${viewModel.calcularSubtotal()}", color = texto, fontSize = 14.sp)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Envío", color = Color.Gray, fontSize = 14.sp)
                    Text("$${viewModel.calcularEnvio()}", color = texto, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Total", color = texto, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("$${viewModel.calcularTotal()}", color = OurPeach40, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botón de Confirmar Pedido
                Button(
                    onClick = {
                        //viewModel.vaciarCarrito() // 👈 Vacía el carro
                        onPedidoConfirmado()      // 👈 Te lleva a la pantalla de éxito
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OurPeach40),
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text("Confirmar Pedido", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}