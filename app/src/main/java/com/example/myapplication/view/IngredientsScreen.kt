package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.example.myapplication.viewmodel.IngredientsViewModel

@Composable
fun IngredientsScreen(
    onVerRecetasClick: () -> Unit,
    viewModel: IngredientsViewModel = viewModel()
) {
    var textoBusqueda by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OurSourBackground) // 👈 Fondo unificado
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
            .navigationBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // 1. Título
        Text(
            text = "Ingredientes",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = OurSourText // 👈 Texto oscuro
        )

        Spacer(modifier = Modifier.height(6.dp))

        // 2. Subtítulo
        Text(
            text = "Selecciona o busca ingredientes\nque tengas en casa",
            fontSize = 14.sp,
            color = Color.Gray,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 3. Buscador
        OutlinedTextField(
            value = textoBusqueda,
            onValueChange = { textoBusqueda = it },
            placeholder = { Text("Buscar o filtrar ingrediente", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OurPeach40,
                unfocusedBorderColor = Color.LightGray.copy(alpha = 0.6f),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 4. Lista de ingredientes
        val listaFiltrada = viewModel.listaIngredientes.filter {
            it.nombre.contains(textoBusqueda, ignoreCase = true)
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            itemsIndexed(listaFiltrada) { index, ingrediente ->
                // 👇 Cada ingrediente ahora es una tarjeta blanca para resaltar sobre el fondo
                Surface(
                    color = OurSourCard,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            val indiceReal = viewModel.listaIngredientes.indexOf(ingrediente)
                            viewModel.toggleIngrediente(indiceReal)
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = ingrediente.emoji, fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = ingrediente.nombre,
                            modifier = Modifier.weight(1f),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = OurSourText // 👈 Texto oscuro
                        )
                        Checkbox(
                            checked = ingrediente.seleccionado,
                            onCheckedChange = {
                                // (Dejamos esto vacío por ahora, solo estilo)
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

        // 5. Botón flotante de "Ver recetas"
        Button(
            onClick = onVerRecetasClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(bottom = 8.dp), // Un pequeño margen para que no quede pegado al borde
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OurPeach40)
        ) {
            Text("Ver recetas →", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}