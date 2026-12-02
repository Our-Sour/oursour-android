package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.myapplication.viewmodel.CatalogoViewModel

@Composable
fun IngredientsScreen(
    onVerRecetasClick: () -> Unit,
    catalogoViewModel: CatalogoViewModel = viewModel()
) {
    var textoBusqueda by remember { mutableStateOf("") }

    val listaFiltrada = catalogoViewModel.ingredientes.filter {
        it.nombre.contains(textoBusqueda, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OurSourBackground)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
            .navigationBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Ingredientes",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = OurSourText
            )

            if (catalogoViewModel.ingredientesSeleccionados.isNotEmpty()) {
                TextButton(onClick = { catalogoViewModel.cargarCatalogoCompleto() }) {
                    Text(
                        text = "Limpiar",
                        color = OurPeach40,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Selecciona o busca ingredientes\nque tengas en casa",
            fontSize = 14.sp,
            color = Color.Gray,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = textoBusqueda,
            onValueChange = { textoBusqueda = it },
            placeholder = { Text("Buscar o filtrar ingrediente", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OurPeach40,
                unfocusedBorderColor = Color.LightGray.copy(alpha = 0.6f),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {
            catalogoViewModel.isLoading && catalogoViewModel.ingredientes.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = OurPeach40)
                }
            }

            catalogoViewModel.errorMensaje != null && catalogoViewModel.ingredientes.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = catalogoViewModel.errorMensaje ?: "Error al cargar ingredientes",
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

            else -> {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(
                        items = listaFiltrada,
                        key = { it.id }
                    ) { ingrediente ->
                        val estaSeleccionado =
                            catalogoViewModel.ingredientesSeleccionados.contains(ingrediente.id)

                        Surface(
                            color = OurSourCard,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable {
                                    catalogoViewModel.toggleIngrediente(ingrediente.id)
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ingrediente.nombre,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = OurSourText
                                    )
                                    if (ingrediente.categoria.isNotBlank()) {
                                        Text(
                                            text = ingrediente.categoria,
                                            fontSize = 12.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                                Checkbox(
                                    checked = estaSeleccionado,
                                    onCheckedChange = {
                                        catalogoViewModel.toggleIngrediente(ingrediente.id)
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = OurPeach40,
                                        uncheckedColor = Color.Gray
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = onVerRecetasClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(bottom = 8.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OurPeach40)
        ) {
            Text(
                text = "Ver recetas (${catalogoViewModel.recetas.size})",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}