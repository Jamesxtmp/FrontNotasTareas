package com.example.biometricos8b.activitys

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.biometricos8b.componentes.DashboardCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeAcyivity (onNavigateToRegistrarTarea: () -> Unit){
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
                .padding(16.dp),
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
                    onNavigateToRegistrarTarea()
                })
        }

    }
}