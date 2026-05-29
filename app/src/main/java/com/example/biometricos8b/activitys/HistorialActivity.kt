package com.example.biometricos8b.activitys

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.biometricos8b.config.RetrofitClient
import com.example.biometricos8b.data.modelos.Tarea
import com.example.biometricos8b.data.modelos.Nota
import com.example.biometricos8b.utils.NetworkUtils
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialActivity(
    onNavigateBack: () -> Unit,
    onEditTarea: (String) -> Unit,
    onEditNota: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    var tareas by remember { mutableStateOf<List<Tarea>>(emptyList()) }
    var notas by remember { mutableStateOf<List<Nota>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    fun cargarDatos() {
        if (!NetworkUtils.isInternetAvailable(context)) {
            Toast.makeText(context, "No hay conexión a internet", Toast.LENGTH_SHORT).show()
            return
        }
        isLoading = true
        scope.launch {
            try {
                val resTareas = RetrofitClient.apiService.obtenerTareas()
                val resNotas = RetrofitClient.apiService.obtenerNotas()
                
                if (resTareas.isSuccessful) tareas = resTareas.body() ?: emptyList()
                if (resNotas.isSuccessful) notas = resNotas.body() ?: emptyList()
                
            } catch (e: Exception) {
                Toast.makeText(context, "Error de red: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        cargarDatos()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial de Actividad") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                },
                actions = {
                    IconButton(onClick = { cargarDatos() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refrescar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text("Tareas", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                    if (tareas.isEmpty()) {
                        item { Text("No hay tareas") }
                    } else {
                        items(tareas) { tarea ->
                            TareaItem(
                                tarea = tarea,
                                onEdit = { onEditTarea(tarea.id!!) },
                                onDelete = {
                                    scope.launch {
                                        try {
                                            val res = RetrofitClient.apiService.eliminarTarea(tarea.id!!)
                                            if (res.isSuccessful) {
                                                Toast.makeText(context, "Tarea eliminada", Toast.LENGTH_SHORT).show()
                                                cargarDatos()
                                            }
                                        } catch (e: Exception) {
                                            Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                },
                                onUpdateStatus = { nuevoEstado ->
                                    scope.launch {
                                        try {
                                            val actualizado = tarea.copy(estado = nuevoEstado)
                                            val res = RetrofitClient.apiService.actualizarTarea(tarea.id!!, actualizado)
                                            if (res.isSuccessful) cargarDatos()
                                        } catch (e: Exception) {
                                            Toast.makeText(context, "Error al actualizar", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                            )
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Notas", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                    if (notas.isEmpty()) {
                        item { Text("No hay notas") }
                    } else {
                        items(notas) { nota ->
                            NotaItem(
                                nota = nota,
                                onEdit = { onEditNota(nota.id!!) },
                                onDelete = {
                                    scope.launch {
                                        try {
                                            val res = RetrofitClient.apiService.eliminarNota(nota.id!!)
                                            if (res.isSuccessful) {
                                                Toast.makeText(context, "Nota eliminada", Toast.LENGTH_SHORT).show()
                                                cargarDatos()
                                            }
                                        } catch (e: Exception) {
                                            Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TareaItem(tarea: Tarea, onEdit: () -> Unit, onDelete: () -> Unit, onUpdateStatus: (String) -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = tarea.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = tarea.contenido, style = MaterialTheme.typography.bodyMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Estado: ", style = MaterialTheme.typography.labelLarge)
                Text(
                    text = tarea.estado,
                    color = if (tarea.estado == "Completada") Color(0xFF4CAF50) else Color(0xFFF44336),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = tarea.estado == "Completada",
                    onCheckedChange = { onUpdateStatus(if (it) "Completada" else "Pendiente") }
                )
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun NotaItem(nota: Nota, onEdit: () -> Unit, onDelete: () -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = nota.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = nota.contenido, style = MaterialTheme.typography.bodyMedium)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = MaterialTheme.colorScheme.secondary)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
