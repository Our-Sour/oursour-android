package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.ui.theme.OurPeach40
import com.example.myapplication.ui.theme.OurSourBackground
import com.example.myapplication.ui.theme.OurSourCard
import com.example.myapplication.ui.theme.OurSourText
import com.example.myapplication.viewmodel.CatalogoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductosScreen(
    catalogoViewModel: CatalogoViewModel = viewModel()
) {
    val fondo = OurSourBackground
    val texto = OurSourText

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Catálogo Our Sour",
                        color = texto,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondo)
            )
        },
        containerColor = fondo
    ) { padding ->
        when {
            catalogoViewModel.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = OurPeach40)
                }
            }

            catalogoViewModel.errorMensaje != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = catalogoViewModel.errorMensaje ?: "Error de conexión",
                        color = texto
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { catalogoViewModel.cargarCatalogoCompleto() },
                        colors = ButtonDefaults.buttonColors(containerColor = OurPeach40)
                    ) {
                        Text("Reintentar", color = Color.White)
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(
                        items = catalogoViewModel.productos,
                        key = { it.id }
                    ) { producto ->
                        Surface(
                            color = OurSourCard,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Color(0xFFEDE4DC)),
                            shadowElevation = 2.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFFDEADE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncImage(
                                        model = producto.imagenPrincipal ?: R.drawable.logooursour,
                                        contentDescription = "Imagen de ${producto.nombre}",
                                        placeholder = painterResource(id = R.drawable.logooursour),
                                        error = painterResource(id = R.drawable.logooursour),
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = producto.nombre,
                                        color = texto,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                    if (producto.descripcion.isNotBlank()) {
                                        Text(
                                            text = producto.descripcion,
                                            color = Color.Gray,
                                            fontSize = 12.sp,
                                            maxLines = 1
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "$${producto.precio}",
                                        color = OurPeach40,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                }

                                IconButton(onClick = { /* Agregar al carro */ }) {
                                    Icon(
                                        Icons.Default.ShoppingCart,
                                        contentDescription = "Agregar al carro",
                                        tint = OurPeach40
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}