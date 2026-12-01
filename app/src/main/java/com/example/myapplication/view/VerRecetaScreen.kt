package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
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
import com.example.myapplication.viewmodel.VerRecetaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerRecetaScreen(
    tituloReceta: String,
    onVolverClick: () -> Unit,
    viewModel: VerRecetaViewModel = viewModel()
) {
    // 👇 USAMOS LAS VARIABLES GLOBALES
    val fondoApp = OurSourBackground
    val fondoDinamico = OurSourCard // Color de las cajas (crema clarito)
    val textoPrincipal = OurSourText // Texto oscuro

    val receta = viewModel.obtenerReceta(tituloReceta)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(receta.titulo, fontWeight = FontWeight.Bold, color = textoPrincipal) },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = OurPeach40)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondoApp)
            )
        },
        containerColor = fondoApp // Fondo blanco general
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // VIDEO (Usando fondoTarjeta para que resalte)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(fondoDinamico, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Video", tint = OurPeach40, modifier = Modifier.size(64.dp))
                Text(
                    "Video de preparación",
                    color = textoPrincipal.copy(alpha = 0.5f),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // INGREDIENTES
            Text("Ingredientes", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = OurPeach40)
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                color = fondoDinamico,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    receta.ingredientes.forEach { ingrediente ->
                        Text(
                            "• $ingrediente",
                            color = textoPrincipal,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // PREPARACIÓN
            Text("Preparación", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = OurPeach40)
            Spacer(modifier = Modifier.height(8.dp))
            Column {
                receta.pasos.forEachIndexed { index, paso ->
                    Text(
                        "${index + 1}. $paso",
                        color = textoPrincipal,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // PRODUCTO SUGERIDO
            Text("Productos Our Sour", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = OurPeach40)
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                color = fondoDinamico,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color.White, RoundedCornerShape(12.dp)), // Fondo blanco para el emoji
                        contentAlignment = Alignment.Center
                    ) {
                        Text("", fontSize = 40.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Our Sour Limón", fontWeight = FontWeight.Bold, color = textoPrincipal, fontSize = 16.sp)
                        Text("$4.990", color = OurPeach40, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}