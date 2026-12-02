package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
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
fun VerRecetaScreen(
    tituloReceta: String,
    onVolverClick: () -> Unit,
    catalogoViewModel: CatalogoViewModel = viewModel()
) {
    val fondoApp = OurSourBackground
    val fondoDinamico = OurSourCard
    val textoPrincipal = OurSourText

    val receta = catalogoViewModel.recetas.find {
        it.titulo.equals(tituloReceta, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = receta?.titulo ?: tituloReceta,
                        fontWeight = FontWeight.Bold,
                        color = textoPrincipal
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = OurPeach40
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondoApp)
            )
        },
        containerColor = fondoApp
    ) { padding ->
        when {
            catalogoViewModel.isLoading && receta == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = OurPeach40)
                }
            }

            receta == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No se encontró la receta \"$tituloReceta\".",
                        color = textoPrincipal
                    )
                }
            }

            else -> {
                val listaIngredientes = receta.ingredientesTexto
                    .lines()
                    .map { it.trim().removePrefix("-").trim() }
                    .filter { it.isNotEmpty() }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // VIDEO / PORTADA
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(fondoDinamico),
                        contentAlignment = Alignment.Center
                    ) {
                        if (!receta.imagenPortadaUrl.isNullOrBlank()) {
                            AsyncImage(
                                model = receta.imagenPortadaUrl,
                                contentDescription = receta.titulo,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Icon(
                            Icons.Default.PlayArrow,
                            contentDescription = "Video",
                            tint = OurPeach40,
                            modifier = Modifier.size(64.dp)
                        )
                        Text(
                            text = "Video de preparación",
                            color = textoPrincipal.copy(alpha = 0.6f),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // INGREDIENTES
                    Text(
                        text = "Ingredientes",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = OurPeach40
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = fondoDinamico,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            listaIngredientes.forEach { ingrediente ->
                                Text(
                                    text = "• $ingrediente",
                                    color = textoPrincipal,
                                    fontSize = 15.sp,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // PREPARACIÓN
                    Text(
                        text = "Preparación",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = OurPeach40
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Column {
                        receta.pasos.forEachIndexed { index, paso ->
                            Text(
                                text = "${index + 1}. $paso",
                                color = textoPrincipal,
                                fontSize = 15.sp,
                                lineHeight = 22.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // PRODUCTOS OUR SOUR ASOCIADOS (RF04)
                    Text(
                        text = "Productos Our Sour",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = OurPeach40
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (receta.productosSugeridosDetalle.isEmpty()) {
                        Text(
                            text = "No hay productos asociados a esta receta.",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            receta.productosSugeridosDetalle.forEach { producto ->
                                Surface(
                                    color = fondoDinamico,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(64.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(Color.White),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            AsyncImage(
                                                model = producto.imagenPrincipal ?: R.drawable.logooursour,
                                                contentDescription = producto.nombre,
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
                                                fontWeight = FontWeight.Bold,
                                                color = textoPrincipal,
                                                fontSize = 16.sp
                                            )
                                            Text(
                                                text = "$${producto.precio}",
                                                color = OurPeach40,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        IconButton(onClick = { /* Añadir producto al carrito (RF04) */ }) {
                                            Icon(
                                                Icons.Default.ShoppingCart,
                                                contentDescription = "Añadir al carro",
                                                tint = OurPeach40
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}