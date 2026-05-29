package com.example.biometricos8b.data.modelos

import com.google.gson.annotations.SerializedName

data class Tarea(
    @SerializedName("_id")
    val id: String? = null,
    
    val tipoRegistro: String = "tarea",
    
    // El backend espera "titulo" para validar, aunque en el GET devuelva ambos.
    val titulo: String,
    
    // El backend espera "contenido" para validar.
    val contenido: String,
    
    val estado: String = "Pendiente",
    val fechaHora: String? = null,
    val categoria: String? = null,
    val prioridad: String? = null
)
