package com.example.biometricos8b.api

import com.example.biometricos8b.data.modelos.Tarea
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @POST("api/crear-tarea")
    suspend fun crearTarea(@Body tarea: Tarea): Response<Any>


    @GET("api/tareas")
    suspend fun obtenerTareas(): Response<List<Tarea>>


    @GET("api/tareas/{id}")
    suspend fun obtenerTareaPorId(@Path("id") id: String): Response<Tarea>


    @PUT("api/actualizar-tarea/{id}")
    suspend fun actualizarTarea(@Path("id") id: String, @Body tarea: Tarea): Response<Any>


    @DELETE("api/eliminar-tarea/{id}")
    suspend fun eliminarTarea(@Path("id") id: String): Response<Any>
}