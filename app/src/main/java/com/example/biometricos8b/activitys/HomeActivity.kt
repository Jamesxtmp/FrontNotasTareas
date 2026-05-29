package com.example.biometricos8b.activitys

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.biometricos8b.componentes.DashboardCard
import com.example.biometricos8b.componentes.SimpleChart
import com.example.biometricos8b.config.RetrofitClient
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeActivity(
    onNavigateToRegistrarTarea: () -> Unit,
    onNavigateToRegistrarNota: () -> Unit,
    onNavigateToHistorial: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var tCount by remember { mutableStateOf(0) }
    var nCount by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val resT = RetrofitClient.apiService.obtenerTareas()
                val resN = RetrofitClient.apiService.obtenerNotas()
                if (resT.isSuccessful) tCount = resT.body()?.size ?: 0
                if (resN.isSuccessful) nCount = resN.body()?.size ?: 0
            } catch (e: Exception) {
                // Silently fail
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Bitácora", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "¿Qué deseas hacer hoy?",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 24.dp, top = 8.dp)
            )

            DashboardCard(
                title = "Registrar Tarea",
                description = "Planifica y gestiona tus actividades pendientes.",
                icon = Icons.Default.CheckCircle,
                onClick = {
                    onNavigateToRegistrarTarea()
                })

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "Registrar una Nota",
                description = "Guarda recordatorios rápidos o ideas importantes.",
                icon = Icons.Default.Edit,
                onClick = {
                    onNavigateToRegistrarNota()
                })

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "Ver Historial",
                description = "Consulta y gestiona todos tus registros previos.",
                icon = Icons.Default.History,
                onClick = {
                    onNavigateToHistorial()
                })

            Spacer(modifier = Modifier.height(32.dp))

            SimpleChart(tareasCount = tCount, notasCount = nCount)
        }
    }
}
