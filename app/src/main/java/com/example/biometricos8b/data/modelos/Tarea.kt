package com.example.biometricos8b.data.modelos

import com.google.gson.annotations.SerializedName

data class Tarea(
    @SerializedName("_id")
    val id: String? = null,

    @SerializedName("tituloTarea")
    val titulo: String,

    @SerializedName("descripcionTarea")
    val descripcion: String,

    @SerializedName("categoriaTarea")
    val categoria: String,

    @SerializedName("prioridadTarea")
    val prioridad: String,


    val timestamp: Long = System.currentTimeMillis()
)
