package com.example.myapplication.view

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.myapplication.ui.theme.OurSourText
import com.example.myapplication.viewmodel.AdminRecetasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminCrearRecetaScreen(
    onVolverClick: () -> Unit,
    viewModel: AdminRecetasViewModel = viewModel()
) {
    val fondo = OurSourBackground
    val texto = OurSourText

    var titulo by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("Cóctel") }
    var tiempo by remember { mutableStateOf("5 min") }
    var dificultad by remember { mutableStateOf("Fácil") }
    var ingredientesTexto by remember { mutableStateOf("") }
    var pasosTexto by remember { mutableStateOf("") }
    var productoSugerido by remember { mutableStateOf("Our Sour Limón") }
    var videoUri by remember { mutableStateOf<Uri?>(null) }
    var videoStatus by remember { mutableStateOf("Sin video") }

    val camaraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri = result.data?.data
            if (uri != null) {
                videoUri = uri
                videoStatus = "Video grabado correctamente"
            }
        }
    }

    val galeriaLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            videoUri = uri
            videoStatus = "Video de galería seleccionado"
        }
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = OurPeach40,
        unfocusedBorderColor = Color.Gray,
        focusedTextColor = texto,
        unfocusedTextColor = texto
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nueva Receta", color = texto, fontWeight = FontWeight.Bold) },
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
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Video de preparación (Opcional)", color = OurPeach40, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .background(Color(0xFFFDF8F4), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = videoStatus,
                    color = if (videoUri != null) Color(0xFF2E7D32) else Color.Gray,
                    fontWeight = if (videoUri != null) FontWeight.Bold else FontWeight.Normal
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
                        camaraLauncher.launch(intent)
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = OurPeach40),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Grabar", color = Color.White) }

                OutlinedButton(
                    onClick = { galeriaLauncher.launch("video/*") },
                    modifier = Modifier.weight(1f),
                    border = BorderStroke(1.dp, OurPeach40),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Galería", color = OurPeach40) }
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título (Ej: Pisco Sour Clásico)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = fieldColors
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Selector rápido de Tipo (Cóctel / Mocktail)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Cóctel", "Mocktail").forEach { opcion ->
                    val seleccionado = tipo == opcion
                    Button(
                        onClick = { tipo = opcion },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (seleccionado) OurPeach40 else Color(0xFFFDEADE),
                            contentColor = if (seleccionado) Color.White else OurPeach40
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(opcion, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = tiempo,
                    onValueChange = { tiempo = it },
                    label = { Text("Tiempo") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    colors = fieldColors
                )
                OutlinedTextField(
                    value = dificultad,
                    onValueChange = { dificultad = it },
                    label = { Text("Dificultad") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    colors = fieldColors
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = ingredientesTexto,
                onValueChange = { ingredientesTexto = it },
                label = { Text("Ingredientes (uno por línea)") },
                placeholder = { Text("60 ml Pisco\n30 ml Jugo de Limón\n20 ml Jarabe de Goma") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                colors = fieldColors
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = pasosTexto,
                onValueChange = { pasosTexto = it },
                label = { Text("Preparación / Pasos (uno por línea)") },
                placeholder = { Text("Enfría la coctelera.\nAgrega los ingredientes.\nAgita y sirve.") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                colors = fieldColors
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = productoSugerido,
                onValueChange = { productoSugerido = it },
                label = { Text("Producto Our Sour sugerido") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = fieldColors
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    if (titulo.isNotBlank()) {
                        val listaIngredientes = ingredientesTexto
                            .lines()
                            .map { it.trim() }
                            .filter { it.isNotBlank() }

                        val listaPasos = pasosTexto
                            .lines()
                            .map { it.trim() }
                            .filter { it.isNotBlank() }

                        viewModel.crearReceta(
                            titulo = titulo.trim(),
                            tiempo = tiempo.trim(),
                            dificultad = dificultad.trim(),
                            videoUrl = videoUri?.toString(),
                            tipo = tipo,
                            ingredientes = listaIngredientes,
                            pasos = listaPasos,
                            productoSugerido = productoSugerido.trim()
                        )
                        onVolverClick()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OurPeach40),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Guardar Receta", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}