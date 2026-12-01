package com.example.myapplication.view

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.data.ProductoAdmin
import com.example.myapplication.ui.theme.OurPeach40
import com.example.myapplication.ui.theme.OurSourBackground
import com.example.myapplication.ui.theme.OurSourCard
import com.example.myapplication.ui.theme.OurSourText
import com.example.myapplication.viewmodel.AdminProductosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminProductosScreen(
    onVolverClick: () -> Unit,
    viewModel: AdminProductosViewModel = viewModel()
) {
    val fondo = OurSourBackground
    val texto = OurSourText

    var mostrarModal by remember { mutableStateOf(false) }
    var productoEditando by remember { mutableStateOf<ProductoAdmin?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de Productos", color = texto) },
                navigationIcon = {
                    TextButton(onClick = onVolverClick) {
                        Text("← Volver", color = OurPeach40, fontSize = 16.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = fondo)
            )
        },
        containerColor = fondo,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    productoEditando = null
                    mostrarModal = true
                },
                containerColor = OurPeach40,
                contentColor = Color.White
            ) {
                Text("+ Añadir Producto", fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        if (viewModel.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = OurPeach40)
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                items(viewModel.listaProductos) { prod ->
                    Surface(
                        color = OurSourCard,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {

                            if (prod.imagenesUrl.isNotEmpty()) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .background(Color.Gray, RoundedCornerShape(8.dp))
                                ) {
                                    AsyncImage(
                                        model = prod.imagenesUrl.first(),
                                        contentDescription = "Foto de ${prod.nombre}",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                    if (prod.imagenesUrl.size > 1) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(topStart = 8.dp))
                                                .padding(horizontal = 4.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "+${prod.imagenesUrl.size - 1}",
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(prod.nombre, color = texto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(prod.descripcion, color = Color.Gray, fontSize = 12.sp)
                                Text("$${prod.precio} | Stock: ${prod.stock}", color = OurPeach40, fontSize = 12.sp)
                            }

                            TextButton(onClick = {
                                productoEditando = prod
                                mostrarModal = true
                            }) {
                                Text("✏️", fontSize = 18.sp)
                            }

                            TextButton(onClick = { viewModel.eliminarProducto(prod.id) }) {
                                Text("🗑️", fontSize = 18.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    // MODAL PARA CREAR / EDITAR PRODUCTO
    if (mostrarModal) {
        var nombre by remember { mutableStateOf(productoEditando?.nombre ?: "") }
        var descripcion by remember { mutableStateOf(productoEditando?.descripcion ?: "") }
        var precioStr by remember { mutableStateOf(productoEditando?.precio?.toString() ?: "") }
        var stockStr by remember { mutableStateOf(productoEditando?.stock?.toString() ?: "") } // 👈 Stock

        val imagenesSeleccionadas = remember { mutableStateListOf<Uri>() }

        val galeriaLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 5)
        ) { uris ->
            if (uris.isNotEmpty()) {
                imagenesSeleccionadas.clear()
                imagenesSeleccionadas.addAll(uris)
            }
        }

        ModalBottomSheet(
            onDismissRequest = { mostrarModal = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
                Text(
                    text = if (productoEditando == null) "Nuevo Producto" else "Editar Producto",
                    fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black
                )
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { galeriaLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFDEADE))
                ) {
                    Text(
                        text = if (imagenesSeleccionadas.isNotEmpty())
                            "✅ ${imagenesSeleccionadas.size} fotos seleccionadas"
                        else "📸 Subir Imágenes",
                        color = OurPeach40, fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))

                // 👇 Fila de Precio y Stock
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = precioStr, onValueChange = { precioStr = it }, label = { Text("Precio (CLP)") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = stockStr, onValueChange = { stockStr = it }, label = { Text("Stock") }, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        val precio = precioStr.toIntOrNull() ?: 0
                        val stock = stockStr.toIntOrNull() ?: 0
                        val urlsString = imagenesSeleccionadas.map { it.toString() } // 👈 Convertimos URIs a List<String>

                        if (nombre.isNotBlank() && precio > 0) {
                            if (productoEditando != null) {
                                val actualizado = productoEditando!!.copy(
                                    nombre = nombre,
                                    descripcion = descripcion,
                                    precio = precio,
                                    stock = stock,
                                    imagenesUrl = urlsString // 👈 Usamos la lista
                                )
                                viewModel.editarProducto(actualizado)
                            } else {
                                // 👇 Llamamos con el stock y la lista
                                viewModel.crearProducto(nombre, descripcion, precio, stock, urlsString)
                            }
                            mostrarModal = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OurPeach40),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text(
                        text = if (productoEditando == null) "Guardar Producto" else "Actualizar Producto",
                        color = Color.White, fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}