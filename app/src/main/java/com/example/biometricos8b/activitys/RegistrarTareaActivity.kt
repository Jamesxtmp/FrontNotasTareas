package com.example.biometricos8b.activitys

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  RegistraTareaActivity(){

    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Trabajo") }
    var prioridad by remember { mutableStateOf("Media") }

    var expandirCategoria by remember { mutableStateOf(false) }
    var expandirPrioridad by remember { mutableStateOf(false) }

    val opcionesCategoria = listOf("Trabajo", "Estudio", "Hogar", "Personal")
    val opcionesPrioridad = listOf("Alta", "Media", "Baja")

    val esFormularioValido = titulo.isNotBlank()


    Text("Registrar Tarea")
}