package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.network.RecetaDto
import com.example.myapplication.ui.theme.OurPeach40
import com.example.myapplication.ui.theme.OurSourBackground
import com.example.myapplication.ui.theme.OurSourText
import com.example.myapplication.viewmodel.CatalogoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    catalogoViewModel: CatalogoViewModel = viewModel(),
    onNavigateToCarrito: () -> Unit = {},
    onVerRecetaClick: (String) -> Unit = {},
    onNavigateToPerfil: () -> Unit = {},
    onNavigateToProductos: () -> Unit = {}
) {
    val recetas = catalogoViewModel.recetas
    val pagerState = rememberPagerState(pageCount = { recetas.size })

    LaunchedEffect(catalogoViewModel.ingredientesSeleccionados, recetas.size) {
        if (recetas.isNotEmpty() && pagerState.currentPage != 0) {
            pagerState.scrollToPage(0)
        }
    }

    var mostrarModal by remember { mutableStateOf(false) }
    var recetaSeleccionada by remember { mutableStateOf<RecetaDto?>(null) }

    val coloresRespaldo = listOf(
        Color(0xFFFDEADE),
        Color(0xFFEFEAE4),
        Color(0xFFF7ECE1)
    )

    when {
        catalogoViewModel.isLoading && recetas.isEmpty() -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OurSourBackground),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = OurPeach40)
            }
        }

        catalogoViewModel.errorMensaje != null && recetas.isEmpty() -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OurSourBackground)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = catalogoViewModel.errorMensaje ?: "Error al cargar recetas",
                    color = OurSourText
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

        recetas.isEmpty() -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OurSourBackground)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No hay recetas con los ingredientes seleccionados.",
                    color = OurSourText,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { catalogoViewModel.cargarCatalogoCompleto() },
                    border = BorderStroke(1.dp, OurPeach40)
                ) {
                    Text("Ver todas las recetas", color = OurPeach40)
                }
            }
        }

        else -> {
            VerticalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) { page ->
                val receta = recetas[page]
                val colorTarjeta = if (receta.colorFondo != null && receta.colorFondo != 0L) {
                    Color(receta.colorFondo)
                } else {
                    coloresRespaldo[page % coloresRespaldo.size]
                }

                val resumenIngredientes = receta.ingredientesTexto
                    .lines()
                    .map { it.trim().removePrefix("-").trim() }
                    .filter { it.isNotEmpty() }
                    .joinToString(" • ")

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colorTarjeta)
                ) {
                    // BARRA SUPERIOR
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                            .align(Alignment.TopCenter),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Our Sour",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3A332E)
                        )

                        IconButton(
                            onClick = onNavigateToCarrito,
                            modifier = Modifier
                                .size(52.dp)
                                .background(Color.White.copy(alpha = 0.6f), CircleShape)
                        ) {
                            Icon(
                                Icons.Default.ShoppingCart,
                                contentDescription = "Carro",
                                tint = OurPeach40,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }

                    // IMAGEN DE PORTADA SI EXISTE EN BD
                    if (!receta.imagenPortadaUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = receta.imagenPortadaUrl,
                            contentDescription = receta.titulo,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(320.dp)
                                .padding(horizontal = 24.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .align(Alignment.Center)
                        )
                    }

                    // ETIQUETA SUPERIOR (CÓCTEL / MOCKTAIL)
                    Surface(
                        color = Color.White.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(top = 68.dp, start = 20.dp)
                    ) {
                        Text(
                            text = receta.tipo.uppercase(),
                            color = OurPeach40,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    // BOTÓN FAVORITO
                    IconButton(
                        onClick = { /* Guardar en favoritos */ },
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 16.dp)
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.9f), CircleShape)
                    ) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = OurPeach40
                        )
                    }

                    // PANEL INFERIOR DE LA RECETA
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Text(
                                text = receta.titulo,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3A332E)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = resumenIngredientes,
                                fontSize = 14.sp,
                                color = Color.Gray,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = { onVerRecetaClick(receta.titulo) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp),
                                    shape = RoundedCornerShape(30.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = OurPeach40)
                                ) {
                                    Text("Ver Receta", color = Color.White, fontWeight = FontWeight.Bold)
                                }

                                OutlinedButton(
                                    onClick = {
                                        recetaSeleccionada = receta
                                        mostrarModal = true
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp),
                                    shape = RoundedCornerShape(30.dp),
                                    border = BorderStroke(1.dp, OurPeach40)
                                ) {
                                    Text("Añadir", color = OurPeach40, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (mostrarModal && recetaSeleccionada != null) {
        var cantidadProducto by remember { mutableStateOf(1) }
        val productoAsociado = recetaSeleccionada?.productosSugeridosDetalle?.firstOrNull()
            ?: catalogoViewModel.productos.firstOrNull()
        val nombreProducto = productoAsociado?.nombre ?: "Our Sour Limón"
        val precioUnitario = productoAsociado?.precio ?: 5990

        ModalBottomSheet(
            onDismissRequest = { mostrarModal = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Producto Our Sour",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3A332E)
                    )
                    IconButton(onClick = { mostrarModal = false }) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = Color.Gray)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFFDEADE)),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = productoAsociado?.imagenPrincipal ?: R.drawable.logooursour,
                            contentDescription = nombreProducto,
                            placeholder = painterResource(id = R.drawable.logooursour),
                            error = painterResource(id = R.drawable.logooursour),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = nombreProducto,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3A332E)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$${precioUnitario * cantidadProducto}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = OurPeach40
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(
                            onClick = { if (cantidadProducto > 1) cantidadProducto-- },
                            modifier = Modifier.size(32.dp),
                            contentPadding = PaddingValues(0.dp),
                            border = BorderStroke(1.dp, Color.LightGray),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("-", color = Color.Black, fontSize = 16.sp) }

                        Text(
                            text = "$cantidadProducto",
                            modifier = Modifier.padding(horizontal = 12.dp),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        OutlinedButton(
                            onClick = { cantidadProducto++ },
                            modifier = Modifier.size(32.dp),
                            contentPadding = PaddingValues(0.dp),
                            border = BorderStroke(1.dp, Color.LightGray),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("+", color = Color.Black, fontSize = 16.sp) }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { mostrarModal = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OurPeach40),
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text(
                        text = "Añadir $cantidadProducto al carro",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}