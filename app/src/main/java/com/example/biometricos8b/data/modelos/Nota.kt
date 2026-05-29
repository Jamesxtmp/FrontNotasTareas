package com.example.biometricos8b.data.modelos

import com.google.gson.annotations.SerializedName

data class Nota(
    @SerializedName("_id")
    val id: String? = null,
    
    val tipoRegistro: String = "nota",
    
    // Usamos los nombres estandar que el backend valida en el POST
    val titulo: String,
    val contenido: String,
    
    val estado: String = "Pendiente",
    val fechaHora: String? = null,
    val categoria: String? = null,
    val prioridad: String? = null
)
